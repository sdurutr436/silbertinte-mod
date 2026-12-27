def num(x):
    return f"{round(float(x), 3):g}F"


def metodos(todos):
    s = []
    for nombre, (cuerpo, sitios, medida) in todos.items():
        s += ["", f"    static LayerDefinition {nombre}() {{", "        MeshDefinition malla = new MeshDefinition();",
              "        PartDefinition raiz = malla.getRoot();"]
        i = 0
        for p in cuerpo.piezas:
            hijas = any(q.padre is p for q in cuerpo.piezas)
            s.append(f"        {f'PartDefinition {p.nombre} = ' if hijas else ''}{p.padre.nombre if p.padre else 'raiz'}"
                     f".addOrReplaceChild(\"{p.nombre}\", CubeListBuilder.create()")
            for c in p.cajas:
                (u, v), en = sitios[i], [a - b for a, b in zip((c.x, c.y, c.z), p.pivote)]
                i += 1
                # el render no descarta el dorso: con dos caras parpadearia
                extra = (", Set.of(Direction.NORTH)" if not c.d else ", Set.of(Direction.WEST)" if not c.w else
                         f", new CubeDeformation({num(c.g)})" if c.g else "")
                s.append(f"            .texOffs({u}, {v}).addBox({', '.join(num(a) for a in (*en, c.w, c.h, c.d))}{extra})")
            en = [a - b for a, b in zip(p.pivote, p.padre.pivote if p.padre else (0, 0, 0))]
            pose = f"offsetAndRotation({', '.join(num(a) for a in (*en, *p.giro))})" if any(p.giro) else f"offset({', '.join(num(a) for a in en)})"
            s.append(f"            , PartPose.{pose});")
        s += [f"        return LayerDefinition.create(malla, {medida[0]}, {medida[1]});", "    }"]
    return s
