package recordatoriomedicamentos.modelo;
import java.util.ArrayList;

public class Horario {
    private String horaAdministracion;
    private String frecuencia;
    private String dias;
    private ArrayList<HoraProgramacion> programaciones;

    public Horario(String horaAdministracion, String frecuencia, String dias) {
        if (horaAdministracion == null || horaAdministracion.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar una hora.");
        }
        if (!horaAdministracion.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("Utilice el formato HH:mm.");
        }
        int hora = Integer.parseInt(horaAdministracion.substring(0, 2));
        int minuto = Integer.parseInt(horaAdministracion.substring(3, 5));
        if (hora > 23 || minuto > 59) {
            throw new IllegalArgumentException("La hora ingresada no es válida.");
        }
        if (frecuencia == null || frecuencia.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar la frecuencia.");
        }
        if (dias == null || dias.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar los días.");
        }
        this.horaAdministracion = horaAdministracion;
        this.frecuencia = frecuencia;
        this.dias = dias;
        this.programaciones = new ArrayList<>();
    }

    public void programarHorario() {
        System.out.println("Horario programado correctamente.");
    }

    public void modificarHorario(String horaAdministracion, String frecuencia, String dias) {
        if (horaAdministracion == null || !horaAdministracion.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("La hora no es válida.");
        }
        int hora = Integer.parseInt(horaAdministracion.substring(0, 2));
        int minuto = Integer.parseInt(horaAdministracion.substring(3, 5));
        if (hora > 23 || minuto > 59) {
            throw new IllegalArgumentException("La hora no es válida.");
        }
        if (frecuencia == null || frecuencia.trim().isEmpty()
                || dias == null || dias.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe completar la frecuencia y los días.");
        }
        this.horaAdministracion = horaAdministracion;
        this.frecuencia = frecuencia;
        this.dias = dias;
    }

    public void consultarHorario() {
        System.out.println("Hora: " + horaAdministracion);
        System.out.println("Frecuencia: " + frecuencia);
        System.out.println("Días: " + dias);
    }

    public String getHoraAdministracion() {
        return horaAdministracion;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public String getDias() {
        return dias;
    }

    public ArrayList<HoraProgramacion> getProgramaciones() {
        return programaciones;
    }
}