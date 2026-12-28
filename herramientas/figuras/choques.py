import numpy as np
from figuras.geometria import caras, matrices, rejilla


def choques(cuerpo):  # caras en el mismo plano: parpadearian
    M, todas, pares = matrices(cuerpo), cuerpo.cajas(), set()

    def dentro(P, p, c, aire):
        q = (P - M[p.nombre][1]) @ M[p.nombre][0]
        return np.all((q > np.array([c.x, c.y, c.z]) - c.g - aire) & (q < np.array([c.x + c.w, c.y + c.h, c.z + c.d]) + c.g + aire), 1)

    macizas = [(p, c) for p, c in todas if c.w and c.h and c.d]
    Rs, ts = np.array([M[p.nombre][0] for p, _ in macizas]), np.array([M[p.nombre][1] for p, _ in macizas])
    los = np.array([(c.x - c.g, c.y - c.g, c.z - c.g) for _, c in macizas])
    his = np.array([(c.x + c.w + c.g, c.y + c.h + c.g, c.z + c.d + c.g) for _, c in macizas])

    def tapados(P):
        q = np.einsum("bpi,bij->bpj", P[None] - ts[:, None], Rs)
        return np.all((q > los[:, None]) & (q < his[:, None]), 2).any(0)

    L = []
    for n, (p, c) in enumerate(todas):
        R, t = M[p.nombre]
        for f in caras(c):
            P, N = rejilla(f).reshape(-1, 3) @ R.T + t, R @ np.array(f.n, float)
            L.append((n, P, N, N @ P[0]))
    for a, (n, P, N, k) in enumerate(L):
        for m, _, N2, k2 in L[a + 1:]:
            if m == n or todas[m][0].momento != todas[n][0].momento or abs(k - k2) > .02 or N @ N2 < .9999: continue
            Q = P[dentro(P, *todas[m], .04)] + N * .1
            if len(Q) and not np.all(tapados(Q)):
                pares.add((n, m))
    return pares


def separar(cuerpo):  # engorda las que choquen
    for _ in range(12):
        pares = choques(cuerpo)
        if not pares: return cuerpo
        for m in {b for _, b in pares}:
            for p in cuerpo.piezas:
                if m < len(p.cajas):
                    c = p.cajas[m]
                    p.cajas[m] = c._replace(g=round(c.g + .03, 3)) if c.w and c.d else c._replace(x=c.x - (not c.w) * .03, z=c.z - (not c.d) * .03)
                    break
                m -= len(p.cajas)
    raise AssertionError(f"{cuerpo.nombre}: caras que se pisan {pares}")
