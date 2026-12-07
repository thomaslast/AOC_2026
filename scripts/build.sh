#!/usr/bin/env bash
#
# Build (and optionally run) the project inside the same kind of Docker image the real codebase
# this project's style is modelled on uses, falling back to a plain local `mvn` if Docker isn't
# available.
#
# Usage:
#   scripts/build.sh                 # mvn -B verify inside Docker (or locally as a fallback)
#   scripts/build.sh <mvn args...>   # pass through arbitrary Maven goals/args
#
set -euo pipefail

cd "$(dirname "${BASH_SOURCE[0]}")/.."

IMAGE="maven:3.9-eclipse-temurin-11"
MVN_ARGS=("$@")
if [ ${#MVN_ARGS[@]} -eq 0 ]; then
    MVN_ARGS=(-B verify)
fi

if command -v docker >/dev/null 2>&1 && docker info >/dev/null 2>&1; then
    echo "==> Building with Docker image ${IMAGE}"
    docker run --rm \
        -v "$(pwd)":/workspace \
        -v "$HOME/.m2":/root/.m2 \
        -w /workspace \
        "${IMAGE}" \
        mvn "${MVN_ARGS[@]}"
else
    echo "==> Docker not available, falling back to local mvn" >&2
    if ! command -v mvn >/dev/null 2>&1; then
        echo "error: neither a usable Docker daemon nor a local 'mvn' were found on PATH" >&2
        exit 1
    fi
    mvn "${MVN_ARGS[@]}"
fi
