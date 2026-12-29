package recordatoriomedicamentos.modelo;

public class Sesion {
    private String nombreUsuario;
    private String fechaInicio;
    private boolean estado;
    public Sesion(String fechaInicio) {
        if (fechaInicio == null || fechaInicio.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        this.fechaInicio = fechaInicio;
        this.estado = false;
    }
    public void iniciarSesion() {
        if (estado) {
            throw new IllegalStateException("La sesión ya está iniciada.");
        }
        estado = true;
        System.out.println("Sesión iniciada correctamente.");
    }
    public void cerrarSesion() {
        if (!estado) {
            throw new IllegalStateException("La sesión ya está cerrada.");
        }
        estado = false;
        System.out.println("Sesión cerrada correctamente.");
    }
    public boolean verificarSesion() {
        return estado;
    }
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public void setNombreUsuario(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío.");
        }
        this.nombreUsuario = nombreUsuario;
    }
    public String getFechaInicio() {
        return fechaInicio;
    }
    public void setFechaInicio(String fechaInicio) {
        if (fechaInicio == null || fechaInicio.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía.");
        }
        this.fechaInicio = fechaInicio;
    }
    public boolean isEstado() {
        return estado;
    }
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}