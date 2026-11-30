#!/usr/bin/env bash
# One-time: create the git repo and the 'baseline' tag every demo run starts from.
set -euo pipefail
cd "$(dirname "$0")/.."
git init -b main
git add .
git commit -m "Baseline: meterkast demo app with known gaps"
git tag -a baseline -m "Clean starting point for AI-assisted demo runs"
echo "Done. Push with: git remote add origin <url> && git push -u origin main --tags"
