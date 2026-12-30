package recordatoriomedicamentos.negocio;
import java.util.ArrayList;
import recordatoriomedicamentos.modelo.*;

public class HistorialAdministracion {
    private ArrayList<RegistroToma> registrosTomas;
    private String fechaDesde;
    private String fechaHasta;

    public HistorialAdministracion() {
        registrosTomas = new ArrayList<>();
    }

    public void registrarRegistro(RegistroToma registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro no puede ser nulo.");
        }
        registrosTomas.add(registro);
        System.out.println("Registro agregado al historial.");
    }

    public void consultarHistorial() {
        if (registrosTomas.isEmpty()) {
            System.out.println("No existen registros en el historial.");
            return;
        }
        for (RegistroToma registro : registrosTomas) {
            registro.consultarRegistro();
            System.out.println("-------------------------");
        }
    }

    public void filtrarPorMedicamento(String nombreMedicamento) {
        if (nombreMedicamento == null || nombreMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar un medicamento.");
        }
        boolean encontrado = false;
        for (RegistroToma registro : registrosTomas) {
            if (registro.getMedicamento().getNombreMedicamento().equalsIgnoreCase(nombreMedicamento)) {
                registro.consultarRegistro();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No existen registros para ese medicamento.");
        }
    }

    public void filtrarPorEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar un estado.");
        }
        boolean encontrado = false;
        for (RegistroToma registro : registrosTomas) {
            if (registro.getEstadoToma().equalsIgnoreCase(estado)) {
                registro.consultarRegistro();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No existen registros con ese estado.");
        }
    }

    public ArrayList<RegistroToma> getRegistrosTomas() {
        return registrosTomas;
    }

    public String getFechaDesde() {
        return fechaDesde;
    }

    public String getFechaHasta() {
        return fechaHasta;
    }
}