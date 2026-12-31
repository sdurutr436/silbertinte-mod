package silbertinte.golem;

record Porte(float cadencia, float zancada, float rodilla, float balanceo, float giro, float alcance, String hombro) { // lo que distingue el andar de un cuerpo de losas del de otro
    static final Porte MURO = new Porte(.5F, .55F, .5F, .06F, .4F, 0, "hombro"),
        BASTION = new Porte(.42F, .7F, .35F, .1F, .35F, 9, "pecho"); // alcance: lo que estira la tinta el brazo al golpear, en pixeles
}
