# MeterScan Exchange V0.1a — PWA prototype

Based on supplied MeterScan V0.3-fix5 HTML. Independent IndexedDB (`MeterScanExchangeLocal`) and connection configuration. No meter-location integration. Original repository unchanged.

## Install
Upload `index.html` to the root of MeterScan-Exchange. Serve via an authorized HTTPS host or localhost; camera will not work on ordinary HTTP. Existing CDN dependencies are retained; Traditional Chinese OCR requires initial model download. GitHub Pages visibility is not necessarily the same as repository visibility: do not deploy private operational data to a public site. No real photos, credentials, or records are bundled.

## Backend
Create a new Google spreadsheet and separate Apps Script project; paste `backend/Code.gs`. Configure Script Properties `EXCHANGE_SPREADSHEET_ID` and `EXCHANGE_UPLOAD_KEY` (random secret at least 32 characters). Deploy Web App only if approved under organizational policy, with execute/access settings appropriate for authorized devices. Configure /exec URL and secret in app settings; test ping. First successful upload creates ExchangeRecords. Do not use existing MeterScan endpoint. UUID + payload hash prevent duplicate/conflicting retry writes. The secret is stored on device; not an enterprise identity/authentication solution. Avoid real operational records until approved.

## Scope and testing
- Existing electric number and FAN parsing, local persistence, batch review and export retained.
- New 19 business columns, plus UUID/operation metadata; FanID optional; explicit removal mode retained from source.
- QR parser assumes verification `12 alphanumeric;8-digit meter number`; confirm with actual raw sample. Dual scan uses browser BarcodeDetector if supported, then ZXing and jsQR masking fallback. QR pairing requires equal meter numbers. OCR expiry uses Traditional Chinese exact keyword and two consistent continuous frames; manual confirmation for single frame. OCR currently uses green-frame image rather than QR-relative crop. Seal OCR accepts seven-digit tokens, not upper row; spaced-digit isolated line supported. Operator checks all seals including zero. OCR is not field-validated; seal candidates can include other seven-digit text in frame.
- CSV leading zero preservation requires importing identifier/reading columns as text; spreadsheet backend formats text.
- Native Android, installable PWA manifest/service worker, VBA adapter, FAN system export and real device integration tests are not included. Existing PWA source was the only supplied code. Browser camera/model/CDN, Apps Script deployment and actual photo accuracy need field tests.

## Quick check
`node tests/parsers.cjs` tests pure parsing and validation extracted from index.html. No live services used.
