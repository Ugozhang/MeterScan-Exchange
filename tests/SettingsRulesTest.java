package com.meterscan.exchange;
class SettingsRulesTest {
 public static void main(String[] args){
  assert Rules.power("01-2345-678", "07").contains("07012345678");
  assert Rules.power("01-2345-67-8", "07").contains("07012345678");
  assert Rules.power("01－2345－67－8", "07").contains("07012345678");
  assert Rules.power("01-2345-67-8", "").isEmpty();
  assert Rules.power("01-2345-67-8", "7").isEmpty();
  assert Rules.power("01-2345-67", "07").isEmpty();
  assert Rules.power("01-2345-67-8", "00").contains("00012345678");
  assert Rules.power("08-01-2345-67-8", "07").contains("08012345678");
  assert Rules.power("08012345678", "07").contains("08012345678");
  assert Rules.tableDigits("0 1 2 3 4 5 6 7 8 9 0").equals("01234567890");
  assert Rules.tableDigits("0|1|2|3|4|5|6|7|8|9|0").equals("01234567890");
  assert Rules.tableDigits("０１２３４５６７８９０").equals("01234567890");
  assert Rules.tableDigits("O1234567890")==null;
  assert Rules.tableDigits("0123456789")==null;
  assert Rules.tableDigits("012345678901")==null;
  assert Rules.tableDigits("01234567890A")==null;
  assert Rules.tableDigits("012345-67890")==null;
  System.out.println("17 settings/table parser assertions passed");
 }
}
