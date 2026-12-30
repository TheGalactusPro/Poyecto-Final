package recordatoriomedicamentos.modelo;
import java.time.LocalDate;

public class HoraProgramacion {
    private String fechaProgramada;
    private String horaProgramada;

    public HoraProgramacion(String fechaProgramada, String horaProgramada) {
        validarFecha(fechaProgramada);
        if (horaProgramada == null || !horaProgramada.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("La hora no tiene formato válido.");
        }
        int hora = Integer.parseInt(horaProgramada.substring(0, 2));
        int minuto = Integer.parseInt(horaProgramada.substring(3, 5));
        if (hora > 23 || minuto > 59) {
            throw new IllegalArgumentException("La hora no es válida.");
        }
        this.fechaProgramada = fechaProgramada;
        this.horaProgramada = horaProgramada;
    }

    public void programarHora() {
        System.out.println("Programación registrada correctamente.");
    }

    public void consultarHora() {
        System.out.println("Fecha: " + fechaProgramada);
        System.out.println("Hora: " + horaProgramada);
    }

    public void validarFecha(String fecha) {
        if (fecha == null || !fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException(
                    "Utilice el formato YYYY-MM-DD.");
        }
        LocalDate fechaIngresada = LocalDate.parse(fecha);
        LocalDate fechaLimite = LocalDate.of(2026, 11, 23);
        if (fechaIngresada.isAfter(fechaLimite)) {
            throw new IllegalArgumentException("La fecha no puede superar el 2026-11-23.");
        }
    }

    public String getFechaProgramada() {
        return fechaProgramada;
    }

    public String getHoraProgramada() {
        return horaProgramada;
    }

    public void setFechaProgramada(String fechaProgramada) {
        validarFecha(fechaProgramada);
        this.fechaProgramada = fechaProgramada;
    }

    public void setHoraProgramada(String horaProgramada) {
        if (horaProgramada == null || !horaProgramada.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("La hora no es válida.");
        }
        int hora = Integer.parseInt(horaProgramada.substring(0, 2));
        int minuto = Integer.parseInt(horaProgramada.substring(3, 5));
        if (hora > 23 || minuto > 59) {
            throw new IllegalArgumentException("La hora no es válida.");
        }
        this.horaProgramada = horaProgramada;
    }
}