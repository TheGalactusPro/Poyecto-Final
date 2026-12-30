package recordatoriomedicamentos.interfaz;

public class Notificacion {
    private String mensaje;
    private String fechaHora;
    private boolean estado;
    private boolean notificacionesActivas;

    public Notificacion(String mensaje) {
        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío.");
        }
        this.mensaje = mensaje;
        this.estado = false;
        this.notificacionesActivas = true;
    }

    public void enviarNotificacion() {
        if (!notificacionesActivas) {
            throw new IllegalStateException("Las notificaciones están desactivadas.");
        }
        estado = true;
        System.out.println("Notificación enviada: " + mensaje);
    }

    public void activarNotificaciones() {
        notificacionesActivas = true;
        System.out.println("Notificaciones activadas.");
    }

    public void desactivarNotificaciones() {
        notificacionesActivas = false;
        System.out.println("Notificaciones desactivadas.");
    }

    public void mostrarAlerta() {
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Fecha y hora: " + fechaHora);
        System.out.println("Estado: " + (estado ? "Enviada" : "Pendiente"));
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {

        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío.");
        }
        this.mensaje = mensaje;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        if (fechaHora == null || fechaHora.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar la fecha y hora.");
        }
        this.fechaHora = fechaHora;
    }

    public boolean isEstado() {
        return estado;
    }

    public boolean isNotificacionesActivas() {
        return notificacionesActivas;
    }
}