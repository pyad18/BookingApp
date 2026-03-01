#!/usr/bin/env bash
set -euo pipefail
MVNW_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
MAVEN_VERSION="3.9.8"
DIST_URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/${MAVEN_VERSION}/apache-maven-${MAVEN_VERSION}-bin.zip"
WRAPPER_DIR="${MVNW_DIR}/.mvn/wrapper"
MAVEN_DIR="${WRAPPER_DIR}/apache-maven-${MAVEN_VERSION}"
if [ ! -d "${MAVEN_DIR}" ]; then
  mkdir -p "${WRAPPER_DIR}"
  echo "Downloading Maven ${MAVEN_VERSION}..."
  curl -fsSL "${DIST_URL}" -o "${WRAPPER_DIR}/maven.zip"
  (cd "${WRAPPER_DIR}" && unzip -q maven.zip && rm -f maven.zip)
fi
exec "${MAVEN_DIR}/bin/mvn" "$@"
