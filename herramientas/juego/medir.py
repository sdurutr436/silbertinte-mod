"""Tamano x y z de una plantilla."""
import gzip, re, struct, sys
d = gzip.decompress(open(f"src/main/resources/data/silbertinte/structure/{sys.argv[1]}.nbt", "rb").read())
i = d.index(b"\x00\x04size") + 6
print(*struct.unpack(">3i", d[i + 5:i + 17]))
