#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
work=$(mktemp -d); trap 'rm -rf "$work"' EXIT
npm install --prefix "$work" --ignore-scripts --no-audit --no-fund --save-exact tesseract.js@5.1.1 tesseract.js-core@5.1.1 jsqr@1.4.0 qrcode-generator@1.4.4 zxing-wasm@2.2.0 @techstark/opencv-js@4.10.0-release.1
n="$work/node_modules"
mkdir -p libs/{tesseract,core,lang,zxing,licenses}
cp "$n/tesseract.js/dist/"{tesseract.min.js,worker.min.js} libs/tesseract/
cp "$n/tesseract.js-core/"*.wasm* libs/core/
cp "$n/jsqr/dist/jsQR.js" libs/
cp "$n/qrcode-generator/qrcode.js" libs/
cp -r "$n/zxing-wasm/dist/"{es,reader} libs/zxing/
cp "$n/@techstark/opencv-js/dist/opencv.js" libs/
for lang in eng chi_tra; do
 curl --fail --location --retry 3 --connect-timeout 15 --max-time 180 "https://cdn.jsdelivr.net/npm/@tesseract.js-data/$lang@1.0.0/4.0.0_best_int/$lang.traineddata.gz" -o "libs/lang/$lang.traineddata.gz"
 gzip -t "libs/lang/$lang.traineddata.gz"
done
for package in tesseract.js tesseract.js-core jsqr qrcode-generator zxing-wasm @techstark/opencv-js; do
 name=${package//\//_}; for f in "$n/$package"/LICENSE* "$n/$package"/NOTICE*; do [ ! -f "$f" ] || cp "$f" "libs/licenses/$name-$(basename "$f")"; done
done
for f in libs/tesseract/worker.min.js libs/core/tesseract-core-lstm.wasm.js libs/zxing/es/reader/index.js libs/zxing/reader/zxing_reader.wasm libs/opencv.js; do test -s "$f"; done
