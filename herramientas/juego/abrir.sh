#!/bin/bash
# Abre el juego en la segunda pantalla sin quitar el foco del raton ni del teclado, y espera a que se cierre. Un cliente a la vez.
#   abrir.sh robot           atiende a jugar.sh
#   abrir.sh jugar [mundo]   para jugar a mano, directo a ese mundo
c="$(dirname "$(git rev-parse --path-format=absolute --git-common-dir)")/run/cliente.lock"
mkdir "$c" 2>/dev/null || { echo "ya hay un cliente abierto"; exit 1; }
trap 'rmdir "$c"' EXIT
export SDL_WINDOW_ACTIVATE_WHEN_SHOWN=0
rm -f run/ordenes.txt
if [ "$1" = robot ]; then ./gradlew runClient -Dspieler=true --console=plain > cliente.log 2>&1
else ./gradlew runClient --args="--mixin.config=silbertinte.mixins.json${2:+ --quickPlaySingleplayer $2}" --console=plain > cliente.log 2>&1; fi
grep -a "^BUILD\|error:\|Crash report" cliente.log | tail -5
