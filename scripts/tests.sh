#!/bin/sh
cd "$(dirname "$0")/.." || exit 1

GREEN='\033[32m'
RED='\033[31m'
BOLD='\033[1m'
RESET='\033[0m'
status=0

run_module() {
    title=$1
    module=$2
    task=${3:-test} # Android nomme sa tâche testDebugUnitTest
    results="$module/build/test-results/$task"

    printf "${BOLD}=== %s ===${RESET}\n" "$title"
    rm -rf "$results" # pas de vieux résultats si la compilation échoue
    output=$(./gradlew ":$module:$task" --rerun --console=plain 2>&1)

    if ! ls "$results"/*.xml >/dev/null 2>&1; then
        printf "${RED}Les tests n'ont pas pu être lancés (erreur de compilation ?)${RESET}\n"
        echo "$output" | grep -E '^e: |error:|What went wrong' -A 2 | head -20
        status=1
        echo
        return
    fi

    summary=$(awk -v green="$GREEN" -v red="$RED" -v reset="$RESET" '
        function attr(line, key) {
            if (match(line, key "=\"[^\"]*\"")) return substr(line, RSTART + length(key) + 2, RLENGTH - length(key) - 3)
            return ""
        }
        function unescape(s) {
            gsub(/&lt;/, "<", s); gsub(/&gt;/, ">", s); gsub(/&quot;/, "\"", s); gsub(/&#10;/, " ", s); gsub(/&amp;/, "\\&", s)
            return s
        }
        function flush() {
            if (current == "") return
            total++
            if (failed) printf "  %s✗ %s%s\n      %s\n", red, current, reset, message
            else { passed++; printf "  %s✓%s %s\n", green, reset, current }
            current = ""
        }
        /<testsuite / { flush(); n = attr($0, "name"); sub(/.*\./, "", n); print n }
        /<testcase / { flush(); current = attr($0, "name"); failed = 0 }
        /<failure |<error / { failed = 1; message = unescape(attr($0, "message")) }
        END { flush(); printf "RESULT %d %d\n", passed, total }
    ' "$results"/*.xml)

    echo "$summary" | grep -v '^RESULT'
    set -- $(echo "$summary" | grep '^RESULT')
    passed=$2
    total=$3
    if [ "$passed" -eq "$total" ]; then
        printf "${GREEN}${BOLD}%d / %d${RESET}\n\n" "$passed" "$total"
    else
        printf "${RED}${BOLD}%d / %d${RESET}\n\n" "$passed" "$total"
        status=1
    fi
}

run_module "Policy" policy
run_module "App" app testDebugUnitTest

exit $status
