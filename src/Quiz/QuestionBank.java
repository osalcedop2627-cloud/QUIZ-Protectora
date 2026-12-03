package Quiz;
import java.util.Random;

public class QuestionBank {
    private static Question[] preguntas;
    private static final int MIN_PREGUNTAS_CATEGORIA = 20;
    private Random random = new Random();

    public QuestionBank() {
        cargarPreguntas();
    }

    public void cargarPreguntas() {
        preguntas = new Question[MIN_PREGUNTAS_CATEGORIA * 2];

        preguntas[0] = new Question("¿Qué necesita un perro para estar sano?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Agua, comida y ejercicio", true),
                        new Answer('B', "Solo dormir", false),
                        new Answer('C', "Estar siempre solo", false)
                });

        preguntas[1] = new Question("¿Qué alimento es peligroso para los perros?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Zanahoria", false),
                        new Answer('B', "Manzana", false),
                        new Answer('C', "Chocolate", true)
                });

        preguntas[2] = new Question("¿Con qué frecuencia hay que pasear a un perro?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Una vez al mes", false),
                        new Answer('B', "Todos los días", true),
                        new Answer('C', "Nunca", false)
                });

        preguntas[3] = new Question("¿Qué debemos hacer si nuestra mascota está enferma?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Ignorarla", false),
                        new Answer('B', "Dejarla sola", false),
                        new Answer('C', "Llevarla al veterinario", true)
                });

        preguntas[4] = new Question("¿Qué necesitan los gatos para afilarse las uñas?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Un rascador", true),
                        new Answer('B', "Un collar", false),
                        new Answer('C', "Un juguete de plástico", false)
                });

        preguntas[5] = new Question("¿Qué debemos hacer con los excrementos del perro?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Dejarlos en la calle", false),
                        new Answer('B', "Recogerlos", true),
                        new Answer('C', "Taparlos con papel", false)
                });

        preguntas[6] = new Question("¿Por qué es importante vacunar a las mascotas?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Para que crezcan más", false),
                        new Answer('B', "Para que duerman más", false),
                        new Answer('C', "Para proteger su salud", true)
                });

        preguntas[7] = new Question("¿Qué debemos hacer antes de adoptar una mascota?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Pensar si podemos cuidarla", true),
                        new Answer('B', "Elegirla por su aspecto", false),
                        new Answer('C', "No informarnos", false)
                });

        preguntas[8] = new Question("¿Qué necesita un gato para beber?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Leche siempre", false),
                        new Answer('B', "Zumo", false),
                        new Answer('C', "Agua limpia y fresca", true)
                });

        preguntas[9] = new Question("¿Qué significa tener una mascota de forma responsable?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Jugar solo cuando queremos", false),
                        new Answer('B', "Cuidarla durante toda su vida", true),
                        new Answer('C', "Abandonarla si molesta", false)
                });

        preguntas[10] = new Question("¿Qué debemos hacer si encontramos un animal perdido?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Quedárnoslo sin avisar", false),
                        new Answer('B', "Dejarlo en la calle", false),
                        new Answer('C', "Avisar a las autoridades o protectora", true)
                });

        preguntas[11] = new Question("¿Qué necesita una mascota para descansar?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Un lugar tranquilo y cómodo", true),
                        new Answer('B', "Ruido constante", false),
                        new Answer('C', "Estar siempre fuera", false)
                });

        preguntas[12] = new Question("¿Qué debemos hacer para evitar parásitos?", "Mascotas",
                new Answer[]{
                        new Answer('A', "No limpiar nunca", false),
                        new Answer('B', "Seguir las recomendaciones veterinarias", true),
                        new Answer('C', "Bañarla cada hora", false)
                });

        preguntas[13] = new Question("¿Cómo debemos tratar a los animales?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Con gritos", false),
                        new Answer('B', "Con golpes", false),
                        new Answer('C', "Con respeto y cariño", true)
                });

        preguntas[14] = new Question("¿Qué debemos hacer antes de dejar sola a una mascota?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Asegurarnos de que estará bien atendida", true),
                        new Answer('B', "Dejarla sin agua", false),
                        new Answer('C', "Encerrarla sin espacio", false)
                });

        preguntas[15] = new Question("¿Qué debemos hacer si un perro tiene miedo?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Gritarle", false),
                        new Answer('B', "Respetar su espacio y tranquilizarlo", true),
                        new Answer('C', "Obligarlo a acercarse", false)
                });

        preguntas[16] = new Question("¿Por qué hay que ponerle microchip a las mascotas?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Para que corran más", false),
                        new Answer('B', "Para que coman más", false),
                        new Answer('C', "Para facilitar que vuelvan a casa si se pierden", true)
                });

        preguntas[17] = new Question("¿Qué debemos hacer con una mascota durante las vacaciones?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Buscar una persona que la cuide", true),
                        new Answer('B', "Abandonarla", false),
                        new Answer('C', "Dejarla sola varios días", false)
                });

        preguntas[18] = new Question("¿Qué necesitan los animales para mantenerse activos?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Estar encerrados siempre", false),
                        new Answer('B', "Ejercicio y juegos adecuados", true),
                        new Answer('C', "No salir nunca", false)
                });

        preguntas[19] = new Question("¿Qué debemos hacer si ya no podemos cuidar de nuestra mascota?", "Mascotas",
                new Answer[]{
                        new Answer('A', "Abandonarla", false),
                        new Answer('B', "Dejarla en cualquier sitio", false),
                        new Answer('C', "Buscar una solución responsable", true)
                });

        preguntas[20] = new Question("¿Cuál es la función principal de una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Proteger y cuidar animales", true),
                        new Answer('B', "Vender juguetes", false),
                        new Answer('C', "Organizar carreras", false)
                });

        preguntas[21] = new Question("¿Qué animales podemos encontrar en una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Solo perros", false),
                        new Answer('B', "Solo animales salvajes", false),
                        new Answer('C', "Perros, gatos y otros animales", true)
                });

        preguntas[22] = new Question("¿Qué significa adoptar un animal?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Devolverlo cuando nos cansemos", false),
                        new Answer('B', "Ofrecerle un hogar y cuidados", true),
                        new Answer('C', "Comprar un juguete", false)
                });

        preguntas[23] = new Question("¿Qué hacen los voluntarios de una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Abandonan animales", false),
                        new Answer('B', "Los dejan sin comida", false),
                        new Answer('C', "Ayudan a cuidar a los animales", true)
                });

        preguntas[24] = new Question("¿Qué debemos hacer antes de adoptar?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Informarnos sobre sus necesidades", true),
                        new Answer('B', "Adoptar sin pensarlo", false),
                        new Answer('C', "Elegir sin conocer al animal", false)
                });

        preguntas[25] = new Question("¿Qué es el abandono animal?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Llevarlo al veterinario", false),
                        new Answer('B', "Dejar a un animal sin cuidados ni protección", true),
                        new Answer('C', "Darle comida", false)
                });

        preguntas[26] = new Question("¿Cómo podemos ayudar a una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Ignorando a los animales", false),
                        new Answer('B', "Abandonando mascotas", false),
                        new Answer('C', "Colaborando como voluntarios", true)
                });

        preguntas[27] = new Question("¿Qué es una casa de acogida?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Un hogar temporal para un animal", true),
                        new Answer('B', "Una tienda de animales", false),
                        new Answer('C', "Un parque", false)
                });

        preguntas[28] = new Question("¿Por qué algunos animales llegan a una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Porque quieren viajar", false),
                        new Answer('B', "Porque no necesitan cuidados", false),
                        new Answer('C', "Porque se han perdido o han sido abandonados", true)
                });

        preguntas[29] = new Question("¿Qué debemos hacer al visitar una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Gritar y correr", false),
                        new Answer('B', "Respetar las normas y a los animales", true),
                        new Answer('C', "Molestar a los animales", false)
                });

        preguntas[30] = new Question("¿Qué significa ser voluntario?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Comprar animales", false),
                        new Answer('B', "Abandonar animales", false),
                        new Answer('C', "Ayudar de forma voluntaria", true)
                });

        preguntas[31] = new Question("¿Qué debemos hacer si queremos adoptar?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Contactar con la protectora", true),
                        new Answer('B', "Llevarnos un animal sin permiso", false),
                        new Answer('C', "No preguntar nada", false)
                });

        preguntas[32] = new Question("¿Qué es la adopción responsable?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Adoptar por capricho", false),
                        new Answer('B', "Comprometerse a cuidar al animal", true),
                        new Answer('C', "Devolverlo cuando crezca", false)
                });

        preguntas[33] = new Question("¿Qué puede necesitar un animal recién llegado?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Mucho ruido", false),
                        new Answer('B', "Que lo molesten", false),
                        new Answer('C', "Tiempo para adaptarse", true)
                });

        preguntas[34] = new Question("¿Por qué es importante esterilizar a los animales?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Para evitar camadas no deseadas", true),
                        new Answer('B', "Para que aprendan trucos", false),
                        new Answer('C', "Para que no necesiten comida", false)
                });

        preguntas[35] = new Question("¿Qué podemos donar a una protectora?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Basura", false),
                        new Answer('B', "Comida, mantas y material útil", true),
                        new Answer('C', "Objetos peligrosos", false)
                });

        preguntas[36] = new Question("¿Qué debemos hacer si vemos un animal maltratado?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Ignorarlo", false),
                        new Answer('B', "Maltratarlo también", false),
                        new Answer('C', "Avisar a las autoridades", true)
                });

        preguntas[37] = new Question("¿Por qué llevan chapita identificativa los animales adoptados?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Para localizar rápido a su familia si se escapan", true),
                        new Answer('B', "Para que no duerman", false),
                        new Answer('C', "Para que no coman", false)
                });

        preguntas[38] = new Question("¿Qué debemos recordar al adoptar un animal mayor?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "No puede recibir cariño", false),
                        new Answer('B', "También merece una oportunidad y un hogar", true),
                        new Answer('C', "No necesita cuidados", false)
                });

        preguntas[39] = new Question("¿Cuál es el objetivo de una adopción?", "Nuestra Protectora",
                new Answer[]{
                        new Answer('A', "Conseguir un animal para abandonarlo", false),
                        new Answer('B', "Tenerlo solo unos días", false),
                        new Answer('C', "Encontrar un hogar adecuado para el animal", true)
                });
    }

    public Question[] getPreguntas() {
        return preguntas;
    }

    public Question obtenerPreguntaAleatoria(String categoria) {
        if (!hayPreguntasSinUsar(categoria)) {
            return null;
        }
        Question[] disponibles = obtenerPreguntasPorCategoria(categoria);
        int cantidad = 0;
        for (Question pregunta : disponibles) {
            if (!pregunta.isUsada()) {
                cantidad++;
            }
        }

        int posicion = random.nextInt(cantidad);
        for (Question pregunta : disponibles) {
            if (!pregunta.isUsada()) {
                if (posicion == 0) {
                    pregunta.setUsada(true);
                    return pregunta;
                }
                posicion--;
            }
        }
        return null;
    }

    public Question[] obtenerPreguntasPorCategoria(String categoria) {
        int cantidad = 0;
        for (Question pregunta : getPreguntas()) {
            if (pregunta.getCategoria().equals(categoria)) {
                cantidad++;
            }
        }

        Question[] resultado = new Question[cantidad];
        int posicion = 0;
        for (Question pregunta : getPreguntas()) {
            if (pregunta.getCategoria().equals(categoria)) {
                resultado[posicion] = pregunta;
                posicion++;
            }
        }

        return resultado;
    }

    public boolean hayPreguntasSinUsar(String categoria) {
        for (Question pregunta : preguntas) {
            if (pregunta.getCategoria().equals(categoria) && !pregunta.isUsada()) {
                return true;
            }
        }
        return false;
    }

    public void reiniciarPreguntasUsadas() {
        for (Question pregunta : preguntas) {
            pregunta.setUsada(false);
        }
    }
}