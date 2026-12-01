package com.meterscan.exchange;
import java.text.Normalizer;
import java.util.*;
import java.util.regex.*;
final class Rules {
 static String norm(String s){return Normalizer.normalize(s,Normalizer.Form.NFKC);}
 static Set<String> power(String raw,String prefix){Set<String> out=new LinkedHashSet<>(); for(String l:norm(raw).replaceAll("[－–—−]","-").split("\\R")){String s=l.trim().replaceFirst("^(?:用戶電號|電號)\\s*[:：]?\\s*","").replaceAll("\\s*-\\s*","-");if(s.matches("(?:\\d{2}-\\d{4}-\\d{2}|\\d{2}-\\d{2}-\\d{4}-\\d{2}|\\d{10})"))continue;if(s.matches("\\d{2}-\\d{4}-(?:\\d{3}|\\d{2}-\\d)")){if(prefix.matches("\\d{2}"))out.add(prefix+s.replace("-",""));continue;}if(s.matches("(?:\\d{11}|\\d{2}-\\d{2}-\\d{4}-(?:\\d{3}|\\d{2}-\\d)|\\d(?:[ \\t|]+\\d){10})")){out.add(s.replaceAll("\\D",""));continue;}Matcher m=Pattern.compile("(?<![\\d-])\\d{11}(?![\\d-])").matcher(s);while(m.find())out.add(m.group());}return out;}
 // Do not guess letters as digits; only whitespace and known grid separators may be discarded.
 static String tableDigits(String raw){String n=norm(raw).replaceAll("[\\s|]","");return n.matches("[0-9]{11}")?n:null;}
 static Set<String> powerTable(String raw){Set<String> a=new LinkedHashSet<>();String n=tableDigits(raw);if(n!=null)a.add(n);return a;}
 static String[] meter(String raw){String[] p=raw.trim().split(";",-1);if(p.length!=4)return null;for(int i=0;i<p.length;i++)p[i]=p[i].trim();Matcher m=Pattern.compile("^([A-Z]{2})-[A-Z0-9]+(?:-[A-Z0-9]+)*$").matcher(p[1]);return p[0].matches("(?i)[A-Z0-9]+")&&m.matches()&&p[2].matches("\\d{8}")?new String[]{m.group(1),p[2]}:null;}
 static String[] verification(String raw){String[] p=raw.trim().split(";",-1);return p.length==2&&p[0].trim().matches("(?i)[A-Z0-9]{12}")&&p[1].trim().matches("\\d{8}")?new String[]{p[0].trim().toUpperCase(Locale.ROOT),p[1].trim()}:null;}
 static String fan(String raw){String s=raw.trim().toUpperCase(Locale.ROOT);if(s.matches("[A-Z]{2}[A-Z0-9]{10}"))return s;Matcher m=Pattern.compile("(?:^|[;\\r\\n])\\s*SN\\s*:\\s*([A-Z]{2}[A-Z0-9]{10})\\s*(?=;|\\r|\\n|$)").matcher(s);Set<String> a=new HashSet<>();while(m.find())a.add(m.group(1));return a.size()==1?a.iterator().next():null;}
 static Set<String> expiry(String raw,boolean narrow){Set<String> a=new LinkedHashSet<>();String s=norm(raw).replaceAll("[ \\t]","");Pattern p=Pattern.compile((narrow?"":"(?:檢定合格有效期間|合格有效期間|有效期間)(?:至|為|:|：)?")+"(?:民國)?(\\d{2,3})年(\\d{1,2})月");for(String line:s.split("\\R")){if(line.contains("最長使用期限")&&!line.contains("有效期間"))continue;Matcher m=p.matcher(line);while(m.find()){int mo=Integer.parseInt(m.group(2));if(mo>=1&&mo<=12)a.add(m.group(1)+String.format(Locale.ROOT,"/%02d",mo));}}return a;}
 static Set<String> seals(String s){Set<String>a=new LinkedHashSet<>();for(String l:norm(s).split("\\R")){Matcher m=Pattern.compile("(?<![A-Za-z0-9])\\d{7}(?![A-Za-z0-9])").matcher(l);while(m.find())a.add(m.group());String t=l.trim().replaceAll("[ \\t]","");if(t.matches("\\d{7}"))a.add(t);}return a;}
 static final String[] TARIFFS={"normal","two","three"}, READING_CODES={"01","03","09","04"};
 static String readingKey(String code,boolean old){return (old?"oldReading":"newReading")+(code.equals("01")?"":code);}
 static Set<String> activeReadings(String tariff,boolean reactive){Set<String> a=new LinkedHashSet<>();a.add("01");if(tariff.equals("two")||tariff.equals("three"))a.add("03");if(tariff.equals("three"))a.add("09");if(reactive)a.add("04");return a;}
 static String readingError(String tariff,boolean reactive,Map<String,String> values){if(!Arrays.asList(TARIFFS).contains(tariff))return "計費方式錯誤";Set<String> active=activeReadings(tariff,reactive);for(String c:READING_CODES)for(boolean old:new boolean[]{true,false}){String v=values.getOrDefault(readingKey(c,old),"");if(active.contains(c)){if(v.length()>200||!v.matches("[0-9]+(?:[.][0-9]+)?"))return c+(old?" 舊表指數必填且須為數字":" 新表指數必填且須為數字");}else if(!v.isEmpty())return c+" 未啟用指數須空白";}return "";}
}
