package recordatoriomedicamentos.interfaz;
import java.util.ArrayList;
import recordatoriomedicamentos.modelo.*;

public class Recordatorio {
    private String nombreTratamiento;
    private String horaProgramada;
    private String frecuencia;
    private boolean estado;
    private ArrayList<Notificacion> notificaciones;

    public Recordatorio(String nombreTratamiento, String horaProgramada, String frecuencia) {
        if (nombreTratamiento == null || nombreTratamiento.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar el tratamiento.");
        }
        if (horaProgramada == null || horaProgramada.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar la hora.");
        }
        if (frecuencia == null || frecuencia.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar la frecuencia.");
        }
        this.nombreTratamiento = nombreTratamiento;
        this.horaProgramada = horaProgramada;
        this.frecuencia = frecuencia;
        this.estado = true;
        this.notificaciones = new ArrayList<>();
    }

    public void generarRecordatorio() {
        if (!estado) {
            throw new IllegalStateException("El recordatorio está cancelado.");
        }
        System.out.println("Recordatorio generado correctamente.");
    }

    public void programarRecordatorio() {
        estado = true;
        System.out.println("Recordatorio programado correctamente.");
    }

    public void cancelarRecordatorio() {
        if (!estado) {
            throw new IllegalStateException("El recordatorio ya está cancelado.");
        }
        estado = false;
        System.out.println("Recordatorio cancelado correctamente.");
    }

    public void verificarEstado() {

        if (estado) {
            System.out.println("Estado: Activo");
        } else {
            System.out.println("Estado: Cancelado");
        }
    }

    public void consultarNotificaciones() {
        if (notificaciones.isEmpty()) {
            System.out.println("No existen notificaciones.");
            return;
        }
        for (Notificacion notificacion : notificaciones) {
            notificacion.mostrarAlerta();
        }
    }

    public String getNombreTratamiento() {
        return nombreTratamiento;
    }

    public String getHoraProgramada() {
        return horaProgramada;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public boolean isEstado() {
        return estado;
    }

    public ArrayList<Notificacion> getNotificaciones() {
        return notificaciones;
    }
}