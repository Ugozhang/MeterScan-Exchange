# 換表資料 Android V0.1c

覆蓋 android/ 與 .github/workflows/android-build.yml。保留既有 Google 後端 V0.1b-fix1、PWA 和 pages.yml。

- AMI launcher icon、App 名稱換表資料；package ID 不變。
- 三頁切換保留未儲存表單。辨識摘要與可收合診斷，右側11格顯示實際 OCR 裁切條。
- 設定 QR 相容 PWA 的 MeterScan-Exchange connection_config v1 JSON（endpoint、uploadKey），掃描後帶入欄位，按儲存才生效。勿公開 QR 或金鑰。
- Kotlin BOM 1.8.22，保留原有辨識與資料驗證。
- 尚未實際編譯或手機測試。更新前備份資料，debug 簽章可能不同。
