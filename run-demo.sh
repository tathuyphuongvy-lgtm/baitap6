#!/usr/bin/env sh
set -eu
cd "$(dirname "$0")/.."
if [ -f dist/thymeleaf-category-vy.jar ]; then
 exec java -jar dist/thymeleaf-category-vy.jar
else
 exec sh ./mvnw spring-boot:run
fi
