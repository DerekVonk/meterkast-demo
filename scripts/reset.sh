#!/usr/bin/env bash
# Start a demo run: a fresh branch created from the 'baseline' tag. 'main' is never touched,
# so docs/results.md (which only lives on main) is never lost or seen by the assistant.
# Usage: scripts/reset.sh run/<issue>-<who>-<model>     e.g. run/01-derek-qwen3.6-35b
set -euo pipefail
cd "$(dirname "$0")/.."
BRANCH="${1:?usage: scripts/reset.sh run/<issue>-<who>-<model>}"
git checkout -f -B "$BRANCH" baseline
git clean -fdx -e .idea
echo "On fresh branch $BRANCH from baseline. Run 'npm install' in frontend/ before building."
