#!/usr/bin/env bash
# Reset the working copy to the baseline so the next demo run starts clean.
# Usage: scripts/reset.sh [run-branch-name]
set -euo pipefail
cd "$(dirname "$0")/.."
git checkout -f main
git reset --hard baseline
git clean -fdx -e .idea
if [ "${1:-}" != "" ]; then
  git checkout -b "$1"
  echo "On fresh branch $1 from baseline."
fi
