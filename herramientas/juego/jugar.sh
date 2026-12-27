#!/bin/bash
# Manda un lote de ordenes (stdin) al jugador y espera a que termine. $1 = segundos maximos.
R="${R:-$(dirname "$(git rev-parse --path-format=absolute --git-common-dir)")/run}"; rm -f "$R/salida.txt"
cat > "$R/ordenes.tmp"; mv "$R/ordenes.tmp" "$R/ordenes.txt"
for ((i=0; i<${1:-60}*4; i++)); do grep -q '^FIN' "$R/salida.txt" 2>/dev/null && break; sleep .25; done
cat "$R/salida.txt" 2>/dev/null || echo "sin respuesta"
