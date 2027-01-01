#!/bin/sh
# Para jugar en Mac o Linux: ./jugar.sh
cd "$(dirname "$0")" || exit 1
javac -encoding UTF-8 -d salida star_wars/*.java && java -cp salida star_wars.Star_wars "$@"
