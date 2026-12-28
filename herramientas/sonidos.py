"""Sonidos de los golems de barro, a partir de los de sonidos/. Necesita ffmpeg; en mono, para que se apaguen con la distancia."""
import subprocess
from base import *

DE = RAIZ / "herramientas/sonidos"
A = RES / f"assets/{ID}/sounds/golem"
MONO = "aresample=44100,aformat=channel_layouts=mono"
SONIDOS = {  # nombre: (originales, filtro)
    "barro_arrastre": (["roca.flac", "movido.mp3"], f"[0]{MONO},asetrate=26000,aresample=44100,volume=4dB[a];[1]{MONO},asetrate=30000,aresample=44100,volume=-7dB,adelay=260[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_tapa": (["stone01.ogg", "movido.mp3"], f"[0]{MONO},volume=8dB[a];[1]{MONO},asetrate=54000,aresample=44100,volume=-12dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_paso1": (["mud02.ogg", "stone01.ogg"], f"[0]{MONO},volume=18dB[a];[1]{MONO},volume=2dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_paso2": (["gravel.ogg"], f"[0]{MONO},atrim=0:0.32,afade=out:st=0.2:d=0.12,volume=11dB"),
    "barro_paso3": (["mud02.ogg", "gravel.ogg"], f"[0]{MONO},asetrate=38000,aresample=44100,volume=18dB[a];[1]{MONO},atrim=0:0.25,afade=out:st=0.12:d=0.13,volume=6dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_magia1": (["magical_1.ogg"], f"[0]{MONO},volume=7dB"),
    "barro_magia2": (["magical_4.ogg"], f"[0]{MONO},volume=10dB"),
    "barro_tinta": (["squishpop.mp3", "pop.ogg"], f"[0]{MONO},asetrate=36000,aresample=44100,volume=1dB[a];[1]{MONO},atrim=0.1,asetpts=PTS-STARTPTS,asetrate=32000,aresample=44100,volume=11dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_golpe": (["bfh1_hit_01.ogg", "bfh1_rock_breaking_03.ogg"], f"[0]{MONO},asetrate=36000,aresample=44100,volume=4dB[a];[1]{MONO},asetrate=38000,aresample=44100,volume=2dB,adelay=30[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_herido1": (["bfh1_rock_breaking_03.ogg", "bfh1_glass_hit_01.ogg"], f"[0]{MONO},volume=3dB[a];[1]{MONO},asetrate=24000,aresample=44100,volume=-4dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_herido2": (["bfh1_rock_breaking_02.ogg", "bfh1_glass_hit_02.ogg"], f"[0]{MONO},atrim=0:0.5,afade=out:st=0.3:d=0.2,volume=3dB[a];[1]{MONO},asetrate=24000,aresample=44100,volume=-4dB[b];[a][b]amix=2:duration=longest:normalize=0"),
    "barro_roto": (["bfh1_rock_breaking_01.ogg", "bfh1_glass_breaking_06.ogg", "bfh1_rock_falling_01.ogg"], f"[0]{MONO},volume=4dB[a];[1]{MONO},asetrate=26000,aresample=44100,volume=-3dB[b];[2]{MONO},volume=2dB,adelay=450[c];[a][b][c]amix=3:duration=longest:normalize=0")}
EVENTOS = {"arrastre": (["arrastre"], "Barro que se arrastra", "Clay grinds"),
           "tapa": (["tapa"], "Tapa que encaja", "Lid clatters"),
           "paso": (["paso1", "paso2", "paso3"], "Pasos de barro", "Clay footsteps"),
           "magia": (["magia1", "magia2"], "Tinta que despierta", "Ink awakens"),
           "tinta": (["tinta"], "Tinta que brota", "Ink pops"),
           "golpe": (["golpe"], "Puño de barro golpea", "Clay fist strikes"),
           "herido": (["herido1", "herido2"], "Barro que se agrieta", "Clay cracks"),
           "roto": (["roto"], "Vasija que se rompe", "Vessel breaks")}

A.mkdir(parents=True, exist_ok=True)
for nombre, (de, filtro) in SONIDOS.items():
    subprocess.run(["ffmpeg", "-y", "-v", "error", *(x for d in de for x in ("-i", str(DE / d))), "-filter_complex", filtro + ",alimiter=limit=.8:level=false",
                    "-map_metadata", "-1", "-c:a", "libvorbis", "-q:a", "4", "-fflags", "+bitexact", "-flags:a", "+bitexact", str(A / f"{nombre}.ogg")], check=True)
escribir(f"assets/{ID}/sounds.json", {f"golem.barro.{k}": {"subtitle": f"subtitles.{ID}.golem.barro.{k}", "sounds": [f"{ID}:golem/barro_{s}" for s in ss]} for k, (ss, _, _) in EVENTOS.items()})
fragmento("sonidos", *({f"subtitles.{ID}.golem.barro.{k}": v[i] for k, v in EVENTOS.items()} for i in (1, 2)))
(A / "creditos.txt").write_text((DE / "creditos.txt").read_text(encoding="utf-8"), encoding="utf-8", newline="\n")  # la licencia pide que viajen en el jar
