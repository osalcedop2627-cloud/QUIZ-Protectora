package Quiz;

public class Answer {
    private char respuesta;
    private String texto;
    private boolean esCorrecta;

    public Answer(char respuesta, String texto, boolean esCorrecta) {
        this.respuesta = respuesta;
        this.texto = texto;
        this.esCorrecta = esCorrecta;
    }

    public char getRespuesta() {
        return respuesta;
    }

    public String getTexto() {
        return texto;
    }

    public boolean isEsCorrecta() {
        return esCorrecta;
    }

    @Override
    public String toString() {
        return getRespuesta() + ") " + getTexto();
    }
}