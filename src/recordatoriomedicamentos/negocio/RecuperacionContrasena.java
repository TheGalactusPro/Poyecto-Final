package recordatoriomedicamentos.negocio;
import recordatoriomedicamentos.modelo.Usuario;

public class RecuperacionContrasena {
    private String nombreUsuario;
    private String nuevaContrasena;
    private boolean estado;
    public RecuperacionContrasena(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar un usuario.");
        }
        this.nombreUsuario = nombreUsuario;
        this.estado = false;
    }
    public void recuperarContrasena(Usuario usuario, String nuevaContrasena) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no existe.");
        }
        if (!usuario.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
            throw new IllegalArgumentException("El usuario no coincide.");
        }
        if (nuevaContrasena == null || nuevaContrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }
        usuario.cambiarContrasena(nuevaContrasena);
        this.nuevaContrasena = nuevaContrasena;
        this.estado = true;
        System.out.println("Contraseña actualizada correctamente.");
    }
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    public String getNuevaContrasena() {
        return nuevaContrasena;
    }
    public boolean isEstado() {
        return estado;
    }
}