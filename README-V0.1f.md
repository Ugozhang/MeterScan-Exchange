# V0.1f — 同網域 OCR 資源

將 index.html、scripts/vendor.sh、.github/workflows/pages.yml 放到現有 repo 根目錄（保留目錄結構）。Settings → Pages → Source 選 GitHub Actions。Actions → Build local OCR assets and deploy Pages → Run workflow。成功部署後再開啟原網址。不要只覆蓋 index.html，因為新版本需要 libs。

GitHub Actions 建置時從 npm/CDN 取得固定版本依賴及語言模型，放入發布成品 libs；手機執行時從 GitHub Pages 同網域讀取，不直接連 CDN。libs 不會自動提交回 repo。如要實體存入 repo，可在有網路的環境執行 bash scripts/vendor.sh 後自行提交 libs。未加入離線 Service Worker，不能保證離線啟動。

OpenCV 僅在第一次局部 OCR 沒有候選時嘗試自適應二值化，等待最多 3.5 秒（不含主執行緒阻塞）；不可用就維持 Canvas。OCR 模型初始化等待上限 45 秒。使用單張照片，仍須人工確認；封印鎖可留白。

後端、IndexedDB、欄位、上傳規則不變。不包含任何正式施工資料、憑證或照片。本機只能驗證語法，無網路可驗證依賴實際下載或瀏覽器 OCR。若 Actions 失敗，查看 vendor.sh 步驟紀錄；可先切回舊版 V0.1e 及原本 Pages branch 部署。
