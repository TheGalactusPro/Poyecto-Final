package recordatoriomedicamentos.modelo;

public class RegistroToma {
    private Medicamento medicamento;
    private String estadoToma;
    private String fechaHoraReal;
    private int cantidadAdministrada;
    private String observacion;

    public RegistroToma() {
        this.cantidadAdministrada = 0;
    }

    public void registrarToma() {
        if (medicamento == null) {
            throw new IllegalArgumentException("Debe seleccionar un medicamento.");
        }
        if (estadoToma == null || estadoToma.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar el estado de la toma.");
        }
        if (fechaHoraReal == null || fechaHoraReal.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar la fecha y hora.");
        }
        if (cantidadAdministrada < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        System.out.println("Toma registrada correctamente.");
    }

    public void actualizarEstadoToma(String estadoToma) {
        if (estadoToma == null || estadoToma.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar el estado.");
        }
        if (!estadoToma.equalsIgnoreCase("REALIZADA") && !estadoToma.equalsIgnoreCase("OMITIDA") && !estadoToma.equalsIgnoreCase("PENDIENTE")) {
            throw new IllegalArgumentException("Estado de toma no válido.");
        }
        this.estadoToma = estadoToma.toUpperCase();
    }

    public void descontarInventario() {
        if (medicamento == null) {
            throw new IllegalStateException("No hay medicamento seleccionado.");
        }
        if (cantidadAdministrada <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        medicamento.descontarCantidad(cantidadAdministrada);
    }

    public void consultarRegistro() {
        System.out.println("Medicamento: " + medicamento.getNombreMedicamento());
        System.out.println("Estado: " + estadoToma);
        System.out.println("Fecha y hora: " + fechaHoraReal);
        System.out.println("Cantidad administrada: " + cantidadAdministrada);
        System.out.println("Observación: " + observacion);
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        if (medicamento == null) {
            throw new IllegalArgumentException("Debe seleccionar un medicamento.");
        }
        this.medicamento = medicamento;
    }

    public String getEstadoToma() {
        return estadoToma;
    }

    public void setEstadoToma(String estadoToma) {
        actualizarEstadoToma(estadoToma);
    }

    public String getFechaHoraReal() {
        return fechaHoraReal;
    }

    public void setFechaHoraReal(String fechaHoraReal) {
        if (fechaHoraReal == null || fechaHoraReal.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar la fecha y hora.");
        }
        this.fechaHoraReal = fechaHoraReal;
    }

    public int getCantidadAdministrada() {
        return cantidadAdministrada;
    }

    public void setCantidadAdministrada(int cantidadAdministrada) {
        if (cantidadAdministrada < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        this.cantidadAdministrada = cantidadAdministrada;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}