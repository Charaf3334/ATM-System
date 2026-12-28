#!/usr/bin/env bash

cd "$(dirname "$0")"
trap 'kill 0' EXIT
command -v inotifywait >/dev/null || { echo "Install inotify-tools first"; exit 1; }

while inotifywait -qq -r -e close_write,create,delete,move src/main; do
  ./mvnw -q compile
done &

./mvnw -q spring-boot:run