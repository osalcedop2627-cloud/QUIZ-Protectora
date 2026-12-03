package Quiz;
public class Main {

    public static void main(String[] args) {
        iniciarJuego();
    }
    public static void iniciarJuego() {
        QuestionBank bancoPreguntas = new QuestionBank();
        QuizEngine juego = new QuizEngine(bancoPreguntas);

        System.out.println("================================");
        System.out.println("       BIENVENIDO AL QUIZ");
        System.out.println("================================");
        juego.pedirNombreUsuario();
        do {
            juego.jugarPartida();
        } while (juego.jugarOtraVez());
        juego.mostrarEstadisticas();
        System.out.println("¡Gracias por jugar!");
    }
}
