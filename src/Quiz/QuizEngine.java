package Quiz;

import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class QuizEngine {
    private QuestionBank bancoPreguntas;
    private ArrayList<GameRecord> historialPartidas;
    private String nombreUsuario;
    private int aciertos;
    private int errores;
    private int consecutivos;
    private int respondidas;
    private double porcentaje;

    private final int MIN_PREGUNTAS = 5;
    private final int MAX_PREGUNTAS = 20;
    private final int MAX_CONSECUTIVOS = 3;

    private final String MENSAJE_BAJO = "¡Muy Mal!";
    private final String MENSAJE_MEDIO = "¡No está mal!";
    private final String MENSAJE_ALTO = "¡Muy bien!";
    private final String MENSAJE_PERFECTO = "¡Perfecto!";

    private Scanner scanner = new Scanner(System.in);

    public QuizEngine(QuestionBank bancoPreguntas) {
        this.bancoPreguntas = bancoPreguntas;
        this.historialPartidas = new ArrayList<>();
    }
    public String pedirNombreUsuario() {
        do {
            System.out.println("Introduce tu nombre de usuario: ");
            nombreUsuario = scanner.nextLine().trim();
        } while (nombreUsuario.isEmpty());
        return nombreUsuario;
    }
    public int pedirCantidadPreguntas() {
        int cantidad = 0;
        boolean valido = false;
        do {
            System.out.println("¿Cuántas preguntas quieres? (5-20): ");
            if (scanner.hasNextInt()) {
                cantidad = scanner.nextInt();
                scanner.nextLine();
                if (cantidad >= MIN_PREGUNTAS && cantidad <= MAX_PREGUNTAS) {
                    valido = true;
                } else {
                    System.out.println("Mínimo 5 preguntas y máximo 20");
                }
            } else {
                System.out.println("Mínimo 5 preguntas y máximo 20");
                scanner.nextLine();
            }
        } while (!valido);
        return cantidad;
    }
    public String seleccionarCategoria() {
        int opcion = 0;
        do {
            System.out.println("Elige una categoría: ");
            System.out.println("1. Mascotas");
            System.out.println("2. Nuestra Protectora");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
            }
        } while (opcion < 1 || opcion > 2);

        if (opcion == 1) {
            return "Mascotas";
        } else {
            return "Nuestra Protectora";
        }
    }
    public void mostrarPregunta(Question pregunta) {
        System.out.println(pregunta.getEnunciado());
        for (Answer respuesta : pregunta.getRespuestas()) {
            System.out.println(respuesta.getRespuesta() + ") " + respuesta.getTexto());
        }
    }
    public char leerRespuesta() {
        String respuesta;
        char letra = ' ';
        boolean esValida = false;
        do {
            System.out.print("Tu respuesta (A, B o C): ");
            respuesta = scanner.nextLine().trim().toUpperCase();
            if (respuesta.length() == 1 && validarRespuesta(respuesta.charAt(0))) {
                letra = respuesta.charAt(0);
                esValida = true;
            } else {
                System.out.println("¡Solo puedes responder A, B o C!");
            }
        } while (!esValida);

        return letra;
    }
    public boolean validarRespuesta(char respuesta) {
        return respuesta == 'A' || respuesta == 'B' || respuesta == 'C';
    }
    public boolean comprobarRespuesta(Question pregunta, char respuesta) {
        return pregunta.getRespuestaCorrecta().getRespuesta() == respuesta;
    }
    public double calcularPorcentaje() {
        if (respondidas == 0) {
            porcentaje = 0;
        } else {
            porcentaje = aciertos * 100.0 / respondidas;
        }
        return porcentaje;
    }
    public void mostrarMensajeFinal() {
        System.out.println("--- RESULTADO FINAL ---");
        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
        System.out.printf("Porcentaje: %.2f%%%n", porcentaje);
        if (porcentaje < 34) {
            System.out.println(MENSAJE_BAJO);
        } else if (porcentaje < 67) {
            System.out.println(MENSAJE_MEDIO);
        } else if (porcentaje < 100) {
            System.out.println(MENSAJE_ALTO);
        } else {
            System.out.println(MENSAJE_PERFECTO);
        }
    }

    public GameRecord crearRegistroPartida() {
        return new GameRecord(nombreUsuario, LocalDateTime.now(), aciertos, errores);
    }

    public void guardarRegistroPartida() {
        historialPartidas.add(crearRegistroPartida());
    }

    public void jugarPartida() {
        aciertos = 0;
        errores = 0;
        consecutivos = 0;
        respondidas = 0;
        if (nombreUsuario == null) {
            pedirNombreUsuario();
        }
        bancoPreguntas.reiniciarPreguntasUsadas();
        int cantidad = pedirCantidadPreguntas();
        String categoria = seleccionarCategoria();
        for (int i = 0; i < cantidad && consecutivos < MAX_CONSECUTIVOS; i++) {
            Question pregunta = bancoPreguntas.obtenerPreguntaAleatoria(categoria);
            if (pregunta == null) {
                break;
            }
            mostrarPregunta(pregunta);
            char respuesta = leerRespuesta();
            respondidas++;
            if (comprobarRespuesta(pregunta, respuesta)) {
                System.out.println("¡Correcto!");
                aciertos++;
                consecutivos = 0;
            } else {
                System.out.println("Incorrecto. La respuesta correcta es: "
                        + pregunta.getRespuestaCorrecta().getRespuesta());
                errores++;
                consecutivos++;
            }
        }

        if (consecutivos == MAX_CONSECUTIVOS) {
            System.out.println("Juego terminado, has hecho 3 fallos consecutivos.");
        }
        calcularPorcentaje();
        mostrarMensajeFinal();
        guardarRegistroPartida();
    }

    public boolean jugarOtraVez() {
        String respuesta;
        do {
            System.out.print("¿Quieres jugar otra partida? (S/N): ");
            respuesta = scanner.nextLine().trim().toUpperCase();
        } while (!respuesta.equals("S") && !respuesta.equals("N"));
        return respuesta.equals("S");
    }

    public void mostrarEstadisticas() {
        System.out.println("--- HISTORIAL DE PARTIDAS ---");

        for (GameRecord partida : historialPartidas) {
            System.out.println(partida.toString());
        }
    }
}