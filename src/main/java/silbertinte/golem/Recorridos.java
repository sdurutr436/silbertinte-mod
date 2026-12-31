package silbertinte.golem;

import java.util.Map;

// generado por herramientas/golem.py
final class Recorridos {
    static Map<String, Recorrido> cantera() {
        return Map.ofEntries(
            Map.entry("torso", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("vientre", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("rinon", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("espalda", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("puno_der", new Recorrido(new Orden(0.1F, 0.4F), 0F, 0F, -3F)),
            Map.entry("puno_izq", new Recorrido(new Orden(0.14F, 0.44F), 0F, 0F, -3F)),
            Map.entry("humero_der", new Recorrido(new Orden(0.16F, 0.53F), -13F, 0F, 0F)),
            Map.entry("humero_izq", new Recorrido(new Orden(0.2F, 0.57F), 13F, 0F, 0F)),
            Map.entry("hombro_der", new Recorrido(new Orden(0.38F, 0.64F), -7F, -7F, 0F)),
            Map.entry("hombro_izq", new Recorrido(new Orden(0.42F, 0.68F), 7F, -7F, 0F)),
            Map.entry("codo_der", new Recorrido(new Orden(0.3F, 0.6F), 1F, 0F, 0F)),
            Map.entry("codo_izq", new Recorrido(new Orden(0.34F, 0.64F), -1F, 0F, 0F)),
            Map.entry("canto_der", new Recorrido(new Orden(0.36F, 0.58F), 0F, 0F, 0F)),
            Map.entry("canto_izq", new Recorrido(new Orden(0.4F, 0.62F), 0F, 0F, 0F)),
            Map.entry("pie_der", new Recorrido(new Orden(0.34F, 0.62F), 0F, 0F, 0F)),
            Map.entry("pie_izq", new Recorrido(new Orden(0.38F, 0.66F), 0F, 0F, 0F)),
            Map.entry("muslo_der", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 3F)),
            Map.entry("muslo_izq", new Recorrido(new Orden(0.07F, 0.34F), 0F, 0F, 3F)),
            Map.entry("cola", new Recorrido(new Orden(0.3F, 0.55F), 0F, 0F, 0F)),
            Map.entry("tejo_der", new Recorrido(new Orden(0.4F, 0.76F), 0F, -11F, 0F)),
            Map.entry("tejo_izq", new Recorrido(new Orden(0.44F, 0.8F), 0F, -11F, 0F)),
            Map.entry("pecho_der", new Recorrido(new Orden(0.6F, 0.85F), 0F, 0F, 0F)),
            Map.entry("pecho_izq", new Recorrido(new Orden(0.64F, 0.89F), 0F, 0F, 0F)),
            Map.entry("cabeza", new Recorrido(new Orden(0.76F, 1F), 0F, 0F, 0F)),
            Map.entry("tapa", new Recorrido(new Orden(0.76F, 1F), 0F, 0F, 0F)));
    }

    static Map<String, Recorrido> penasco() {
        return Map.ofEntries(
            Map.entry("torso", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("vientre", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("cadera", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("espalda", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("flanco_der", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("flanco_izq", new Recorrido(new Orden(0.07F, 0.34F), 0F, 0F, 0F)),
            Map.entry("lomo_der", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("lomo_izq", new Recorrido(new Orden(0.07F, 0.34F), 0F, 0F, 0F)),
            Map.entry("nuca", new Recorrido(new Orden(0.03F, 0.3F), 0F, 0F, 0F)),
            Map.entry("puno_der", new Recorrido(new Orden(0.1F, 0.4F), 0F, 0F, -1F)),
            Map.entry("puno_izq", new Recorrido(new Orden(0.14F, 0.44F), 0F, 0F, -1F)),
            Map.entry("humero_der", new Recorrido(new Orden(0.31F, 0.61F), 0F, 0F, 0F)),
            Map.entry("humero_izq", new Recorrido(new Orden(0.35F, 0.65F), 0F, 0F, 0F)),
            Map.entry("hombro_der", new Recorrido(new Orden(0.32F, 0.76F), -15F, 0F, -5F)),
            Map.entry("hombro_izq", new Recorrido(new Orden(0.36F, 0.8F), 15F, 0F, -5F)),
            Map.entry("hombrera_der", new Recorrido(new Orden(0.53F, 0.76F), 0F, 1F, 0F)),
            Map.entry("hombrera_izq", new Recorrido(new Orden(0.57F, 0.8F), 0F, 1F, 0F)),
            Map.entry("espolon_der", new Recorrido(new Orden(0.03F, 0.4F), 0F, 10F, 30F)),
            Map.entry("espolon_izq", new Recorrido(new Orden(0.07F, 0.44F), 0F, 10F, 30F)),
            Map.entry("trasera_der", new Recorrido(new Orden(0.5F, 0.75F), 0F, 0F, 0F)),
            Map.entry("trasera_izq", new Recorrido(new Orden(0.54F, 0.79F), 0F, 0F, 0F)),
            Map.entry("cola", new Recorrido(new Orden(0.3F, 0.55F), 0F, 0F, 0F)),
            Map.entry("pie_der", new Recorrido(new Orden(0.46F, 0.78F), 0F, 0F, -2F)),
            Map.entry("pie_izq", new Recorrido(new Orden(0.5F, 0.82F), 0F, 0F, -2F)),
            Map.entry("muslo_der", new Recorrido(new Orden(0.26F, 0.71F), 0F, -3F, 2F)),
            Map.entry("muslo_izq", new Recorrido(new Orden(0.3F, 0.75F), 0F, -3F, 2F)),
            Map.entry("pecho_der", new Recorrido(new Orden(0.6F, 0.8F), 0F, 0F, 0F)),
            Map.entry("pecho_izq", new Recorrido(new Orden(0.64F, 0.84F), 0F, 0F, 0F)),
            Map.entry("cabeza", new Recorrido(new Orden(0.76F, 1F), 0F, 0F, 0F)),
            Map.entry("tapa", new Recorrido(new Orden(0.76F, 1F), 0F, 0F, 0F)));
    }

    private Recorridos() {}
}
