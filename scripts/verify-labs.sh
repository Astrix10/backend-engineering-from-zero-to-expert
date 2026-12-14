#!/usr/bin/env bash
# Runs every independent Maven lab and reports all failures in one pass.
set -uo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT_DIR"

mapfile -d '' POMS < <(find . -type d -name .git -prune -o -type f -name pom.xml -print0 | sort -z)

if [[ ${#POMS[@]} -eq 0 ]]; then
  echo "No Maven projects (pom.xml) were found." >&2
  exit 2
fi

passed=()
failed=()

for pom in "${POMS[@]}"; do
  echo
  echo "============================================================"
  echo "Running: $pom"
  echo "============================================================"
  if mvn --batch-mode --no-transfer-progress -f "$pom" test; then
    passed+=("$pom")
    echo "PASS: $pom"
  else
    failed+=("$pom")
    echo "FAIL: $pom"
  fi
done

echo
echo "==================== Verification summary ===================="
echo "Projects discovered: ${#POMS[@]}"
echo "Passed: ${#passed[@]}"
echo "Failed: ${#failed[@]}"

if [[ ${#failed[@]} -gt 0 ]]; then
  printf ' - %s\n' "${failed[@]}"
  exit 1
fi

echo "All Maven lab projects passed."
