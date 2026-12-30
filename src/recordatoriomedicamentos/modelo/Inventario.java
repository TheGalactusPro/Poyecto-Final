package recordatoriomedicamentos.modelo;
import java.util.ArrayList;

public class Inventario {
    private ArrayList<Medicamento> lotes;
    public Inventario() {
        lotes = new ArrayList<>();
    }
    public void registrarLote(Medicamento medicamento) {
        if (medicamento == null) {
            throw new IllegalArgumentException("El medicamento no es válido.");
        }
        lotes.add(medicamento);
    }
    public ArrayList<Medicamento> getLotes() {
        return lotes;
    }
    public ArrayList<String> obtenerNombresMedicamentos() {
        ArrayList<String> nombres = new ArrayList<>();
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado()) {
                String nombre = medicamento.getNombreMedicamento();
                if (!nombres.contains(nombre)) {
                    nombres.add(nombre);
                }
            }
        }
        return nombres;
    }
    public ArrayList<Medicamento> obtenerLotesPorNombre(String nombre) {
        ArrayList<Medicamento> resultado = new ArrayList<>();
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado() && medicamento.getNombreMedicamento().equalsIgnoreCase(nombre)) {
                resultado.add(medicamento);
            }
        }
        return resultado;
    }
    public int obtenerCantidadTotal(String nombre) {
        int total = 0;
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado() && medicamento.getNombreMedicamento().equalsIgnoreCase(nombre)) {
                total += medicamento.getCantidad();
            }
        }
        return total;
    }
    public void eliminarMedicamento(String nombre) {
        boolean encontrado = false;
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado() && medicamento.getNombreMedicamento().equalsIgnoreCase(nombre)) {
                medicamento.eliminarMedicamento();
                encontrado = true;
            }
        }
        if (!encontrado) {
            throw new IllegalArgumentException("No se encontró el medicamento.");
        }
    }
    public boolean existeMedicamento(String nombre) {
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado() && medicamento.getNombreMedicamento().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    public void eliminarMedicamento(String nombre, String unidad) {
        boolean encontrado = false;
        for (Medicamento medicamento : lotes) {
            if (medicamento.isEstado() && medicamento.getNombreMedicamento().equalsIgnoreCase(nombre) && medicamento.getUnidadMedida().equalsIgnoreCase(unidad)) {
                medicamento.eliminarMedicamento();
                encontrado = true;
            }
        }
        if (!encontrado) {
            throw new IllegalArgumentException("No se encontró el medicamento.");
        }
    }
}