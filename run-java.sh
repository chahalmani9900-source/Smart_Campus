#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
if [ ! -f "lib/mysql-connector-j-9.4.0.jar" ]; then
  echo "MySQL Connector/J not found. Put mysql-connector-j-9.4.0.jar inside the lib folder."
  exit 1
fi
rm -rf out
mkdir -p out
find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -cp "lib/*" -d out
java -cp "out:lib/*" com.smartcampus.main.Main
