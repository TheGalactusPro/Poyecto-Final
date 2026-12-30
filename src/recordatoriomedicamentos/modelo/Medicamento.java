package recordatoriomedicamentos.modelo;
import java.util.ArrayList;
import java.time.LocalDate;

public class Medicamento {
    private String nombreMedicamento;
    private String unidadMedida;
    private int cantidad;
    private String fechaCaducidad;
    private boolean estado;
    private ArrayList<Horario> horarios;

    public Medicamento(String nombreMedicamento, String unidadMedida, int cantidad, String fechaCaducidad) {
        if (nombreMedicamento == null || nombreMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del medicamento no puede estar vacío.");
        }
        if (unidadMedida == null || unidadMedida.trim().isEmpty()) {
            throw new IllegalArgumentException("La unidad de medida no puede estar vacía.");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        validarFecha(fechaCaducidad);
        this.nombreMedicamento = nombreMedicamento;
        this.unidadMedida = unidadMedida;
        this.cantidad = cantidad;
        this.fechaCaducidad = fechaCaducidad;
        this.estado = true;
        this.horarios = new ArrayList<>();
    }

    public void registrarMedicamento() {
        System.out.println("Medicamento registrado correctamente.");
    }

    public void modificarMedicamento(String nombreMedicamento, String unidadMedida) {
        if (nombreMedicamento == null || nombreMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (unidadMedida == null || unidadMedida.trim().isEmpty()) {
            throw new IllegalArgumentException("La unidad no puede estar vacía.");
        }
        this.nombreMedicamento = nombreMedicamento;
        this.unidadMedida = unidadMedida;
    }

    public void consultarMedicamento() {
        System.out.println("Nombre: " + nombreMedicamento);
        System.out.println("Unidad de medida: " + unidadMedida);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Estado: " + (estado ? "Activo" : "Inactivo"));
    }

    public void consultarHorarios() {
        if (horarios.isEmpty()) {
            System.out.println("No existen horarios registrados.");
            return;
        }
        for (Horario horario : horarios) {
            horario.consultarHorario();
        }
    }

    public void eliminarMedicamento() {
        if (!estado) {
            throw new IllegalStateException("El medicamento ya está inactivo.");
        }
        estado = false;
        System.out.println("Medicamento eliminado correctamente.");
    }

    public void agregarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.cantidad += cantidad;
        System.out.println("Cantidad actualizada correctamente.");
    }

    public void descontarCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        if (cantidad > this.cantidad) {
            throw new IllegalArgumentException("No hay suficiente cantidad disponible.");
        }
        this.cantidad -= cantidad;
    }

    public void validarFecha(String fecha) {
        if (fecha == null || !fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("La fecha debe tener el formato YYYY-MM-DD.");
        }
        LocalDate fechaIngresada = LocalDate.parse(fecha);
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaLimite = fechaActual.plusYears(1);
        if (fechaIngresada.isBefore(fechaActual)) {
            throw new IllegalArgumentException("El medicamento ya está caducado.");
        }
        if (fechaIngresada.isAfter(fechaLimite)) {
            throw new IllegalArgumentException("La fecha no puede superar " + fechaLimite + ".");
        }
    }

    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    public void setNombreMedicamento(String nombreMedicamento) {
        if (nombreMedicamento == null || nombreMedicamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        this.nombreMedicamento = nombreMedicamento;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        if (unidadMedida == null || unidadMedida.trim().isEmpty()) {
            throw new IllegalArgumentException("La unidad no puede estar vacía.");
        }

        this.unidadMedida = unidadMedida;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        this.cantidad = cantidad;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        validarFecha(fechaCaducidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public ArrayList<Horario> getHorarios() {
        return horarios;
    }
}