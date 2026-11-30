#!/usr/bin/env bash
# Create one GitHub issue per file in docs/issues (needs the gh CLI and a pushed repo).
set -euo pipefail
cd "$(dirname "$0")/.."
for f in docs/issues/*.md; do
  title=$(head -1 "$f" | sed 's/^# //')
  body=$(tail -n +3 "$f")
  gh issue create --title "$title" --body "$body"
done
