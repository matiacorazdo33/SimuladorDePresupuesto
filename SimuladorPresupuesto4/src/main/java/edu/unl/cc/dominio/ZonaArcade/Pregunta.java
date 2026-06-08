package edu.unl.cc.dominio.ZonaArcade;

public class Pregunta {
    private String enunciado;
    private String opcionA;
    private String opcionB;
    private String respuestaCorrecta;

    public Pregunta(String enunciado, String opcionA, String opcionB, String respuestaCorrecta) {
        this.enunciado = enunciado;
        this.opcionA = opcionA;
        this.opcionB = opcionB;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public void mostrarPregunta() {
        System.out.println(enunciado);
        System.out.println("A) " + opcionA);
        System.out.println("B) " + opcionB);
    }

    public boolean verificarRespuesta(String respuestaUsuario) {
        return this.respuestaCorrecta.equalsIgnoreCase(respuestaUsuario.trim());
    }

    // Getter añadido para poder mostrar la respuesta correcta cuando el usuario falla
    public String getRespuestaCorrecta() {
        return respuestaCorrecta;
    }
}