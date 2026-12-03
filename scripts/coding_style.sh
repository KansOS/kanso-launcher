#!/bin/sh
cd "$(dirname "$0")/.." || exit 1

if ! command -v ktlint >/dev/null 2>&1; then
    printf "ktlint n'est pas installé. L'installer maintenant ? [o/N] "
    read -r answer
    case "$answer" in
        [oOyY]*) ;;
        *) exit 1 ;;
    esac
    if command -v brew >/dev/null 2>&1; then
        brew install ktlint || exit 1
    elif [ "$(uname -s)" = "Linux" ]; then
        curl -sSLO https://github.com/pinterest/ktlint/releases/latest/download/ktlint || exit 1
        chmod a+x ktlint && sudo mv ktlint /usr/local/bin/ || exit 1
    else
        echo "Installe ktlint à la main : https://pinterest.github.io/ktlint/latest/install/cli/"
        exit 1
    fi
fi

output=$(ktlint -F "**/src/**/*.kt" "**/*.gradle.kts" 2>&1)
if [ -z "$output" ]; then
    printf '\033[32mCoding style [OK]\033[0m\n'
else
    echo "$output"
    exit 1
fi
