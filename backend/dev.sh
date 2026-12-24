#!/usr/bin/env bash

cd "$(dirname "$0")"
trap 'kill 0' EXIT

while inotifywait -qq -r -e close_write,create,delete,move src/main; do
  ./mvnw -q compile
done &

./mvnw spring-boot:run