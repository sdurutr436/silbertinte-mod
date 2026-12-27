#!/bin/bash
# Levanta torres en el mundo superplano que haya abierto (con el robot), cada una en su parcela y con su bioma, y las fotografia.
#   torre.sh <suelo y> <torre>... | jugar.sh 56        (SOLO=1: solo colocarlas)
cd "$(dirname "$0")/../.."
y=$1; shift
d="run/saves/$(cat run/mundo.txt)/generated/silbertinte/structure"; mkdir -p "$d"
o=("chat no" "cmd gamerule max_block_modifications 2000000" "cmd gamerule spawn_mobs false" "cmd gamerule advance_time false" "cmd gamerule advance_weather false" "cmd time set 3000" "cmd reload" "esperar 30" "cmd gamemode spectator")
for t in "$@"; do
  case $t in  # parcela, bioma y suelo
    klein) x=0 b=flower_forest s=grass_block;; llano) x=64 b=plains s=grass_block;; ruine) x=128 b=swamp s=grass_block;; faro) x=192 b=beach s=sand;;
    klein_anexo) x=528 b=flower_forest s=grass_block;; molino) x=592 b=plains s=grass_block;; ruine_anexo) x=656 b=swamp s=grass_block;; faro_anexo) x=720 b=beach s=sand;;
    minarete_anexo) x=784 b=desert s=sand;; taiga_anexo) x=848 b=taiga s=grass_block;; observatorio_anexo) x=912 b=snowy_plains s=snow_block;; hoch_anexo) x=976 b=forest s=grass_block;;
    minarete) x=256 b=desert s=sand;; taiga) x=320 b=taiga s=grass_block;; observatorio) x=384 b=snowy_plains s=snow_block;; hoch) x=448 b=forest s=grass_block;;
  esac
  cp src/main/resources/data/silbertinte/structure/atelier_$t.nbt "$d/"
  read a h c <<< "$(python herramientas/juego/medir.py atelier_$t)"
  o+=("cmd tp @s $x $((y+20)) 40" "esperar 40" "cmd fill $((x-26)) $((y+1)) -26 $((x+26)) $((y+80)) 26 air" "cmd fill $((x-26)) $y -26 $((x+26)) $y 26 $s" "cmd kill @e[type=!player,distance=..60]")
  o+=("cmd fillbiome $((x-26)) $((y-2)) -26 $((x+26)) $((y+80)) 26 $b" "cmd place template silbertinte:atelier_$t $((x-a/2)) $y $((-c/2))" "esperar 30")
  [ -n "$SOLO" ] && continue
  m=$((y+h*45/100)); r=$((h*6/10+12))
  o+=("cmd tp @s $((x+r*7/10)) $((y+h*5/10+4)) $((r*7/10)) facing $x $m 0" "esperar 30" "foto ${t}_1")
  o+=("cmd tp @s $((x-r*7/10)) $((y+h*7/10+2)) $((-r*7/10)) facing $x $m 0" "esperar 30" "foto ${t}_2")
  o+=("cmd tp @s $((x+3)) $((y+3)) $((c/2+6)) facing $x $((y+h*3/10)) 0" "esperar 30" "foto ${t}_3")
done
printf '%s\n' "${o[@]}"
