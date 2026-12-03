package Quiz;

public class Question {
    private String enunciado;
    private String categoria;
    private Answer[] respuestas;
    private boolean usada;

    public Question(String enunciado, String categoria, Answer[] respuestas) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.respuestas = respuestas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public Answer[] getRespuestas() {
        return respuestas;
    }

    public void setUsada(boolean usada) {
        this.usada = usada;
    }

    public boolean isUsada() {
        return usada;
    }

    public Answer getRespuestaCorrecta() {
        for (Answer respuesta : respuestas) {
            if (respuesta.isEsCorrecta()) {
                return respuesta;
            }
        }
        return  null;
    }
}