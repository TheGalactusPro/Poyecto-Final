package recordatoriomedicamentos.modelo;
import java.util.ArrayList;

public class Tratamiento {
    private String nombreTratamiento;
    private ArrayList<Medicamento> medicamentos;

    public Tratamiento(String nombreTratamiento) {
        if (nombreTratamiento == null || nombreTratamiento.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del tratamiento no puede estar vacío.");
        }
        this.nombreTratamiento = nombreTratamiento;
        this.medicamentos = new ArrayList<>();
    }

    public void registrarTratamiento() {
        System.out.println("Tratamiento registrado correctamente.");
    }

    public void modificarTratamiento(String nombreTratamiento) {
        if (nombreTratamiento == null || nombreTratamiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombreTratamiento = nombreTratamiento;
    }

    public void finalizarTratamiento() {
        System.out.println("Tratamiento finalizado correctamente.");
    }

    public void consultarTratamiento() {
        System.out.println("Nombre del tratamiento: " + nombreTratamiento);
        if (medicamentos.isEmpty()) {
            System.out.println("No tiene medicamentos asociados.");
        } else {
            System.out.println("Medicamentos asociados:");
            for (Medicamento medicamento : medicamentos) {
                System.out.println("- " + medicamento.getNombreMedicamento());
            }
        }
    }

    public String getNombreTratamiento() {
        return nombreTratamiento;
    }

    public void setNombreTratamiento(String nombreTratamiento) {
        if (nombreTratamiento == null || nombreTratamiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombreTratamiento = nombreTratamiento;
    }

    public ArrayList<Medicamento> getMedicamentos() {
        return medicamentos;
    }
}