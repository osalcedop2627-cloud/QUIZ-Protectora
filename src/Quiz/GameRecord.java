package Quiz;
import java.time.LocalDateTime;

public class GameRecord {
    private String nombreUsuario;
    private LocalDateTime fechaHora;
    private int aciertos;
    private int errores;

    public GameRecord(String nombreUsuario, LocalDateTime fechaHora, int aciertos, int errores) {
        this.nombreUsuario = nombreUsuario;
        this.fechaHora = fechaHora;
        this.aciertos = aciertos;
        this.errores = errores;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getErrores() {
        return errores;
    }

    @Override
    public String toString() {
        return "Usuario: " + getNombreUsuario()
                + ", Fecha: " + getFechaHora()
                + ", Aciertos: " + getAciertos()
                + ", Errores: " + getErrores();
    }
}