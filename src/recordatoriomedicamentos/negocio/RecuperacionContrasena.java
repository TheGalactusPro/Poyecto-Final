package recordatoriomedicamentos.negocio;
import recordatoriomedicamentos.modelo.Usuario;

public class RecuperacionContrasena {
    private String nombreUsuario;
    private String nuevaContrasena;
    private boolean estado;

    public RecuperacionContrasena(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio.");
        }
        this.nombreUsuario = nombreUsuario;
        this.estado = false;
    }

    public void recuperarContrasena(Usuario usuario, String palabraClave, String nuevaContrasena) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no existe.");
        }
        if (!usuario.getNombreUsuario().equals(nombreUsuario)) {
            throw new IllegalArgumentException("Nombre de usuario incorrecto.");
        }
        if (!usuario.verificarPalabraClave(palabraClave)) {
            throw new IllegalArgumentException("La palabra clave es incorrecta.");
        }
        if (nuevaContrasena == null || nuevaContrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La nueva contraseña es obligatoria.");
        }
        usuario.cambiarContrasena(nuevaContrasena);
        this.nuevaContrasena = nuevaContrasena;
        this.estado = true;
        System.out.println("Contraseña actualizada.");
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