package recordatoriomedicamentos.modelo;
import java.util.ArrayList;
import recordatoriomedicamentos.negocio.*;

public class Usuario {
    private String nombreCompleto;
    private String nombreUsuario;
    private String contrasena;
    private Inventario inventario;
    private ArrayList<Tratamiento> tratamientos;
    private ArrayList<Sesion> sesiones;
    private ArrayList<RecuperacionContrasena> recuperaciones;
    private ArrayList<Reporte> reportes;
    private HistorialAdministracion historial;
    private String palabraClave;

    public Usuario(String nombreCompleto, String nombreUsuario, String contrasena, String palabraClave) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty() || nombreUsuario == null || nombreUsuario.trim().isEmpty() || contrasena == null || contrasena.trim().isEmpty() || palabraClave == null || palabraClave.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        this.nombreCompleto = nombreCompleto;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.palabraClave = palabraClave;
        inventario = new Inventario();
        tratamientos = new ArrayList<>();
        sesiones = new ArrayList<>();
        recuperaciones = new ArrayList<>();
        reportes = new ArrayList<>();
        historial = new HistorialAdministracion();
    }

    public void registrarUsuario() {
        System.out.println("Usuario registrado correctamente.");
    }

    public void modificarDatos(String nombreCompleto, String nombreUsuario) {

        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()
                || nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("Los datos no pueden estar vacíos.");
        }
        this.nombreCompleto = nombreCompleto;
        this.nombreUsuario = nombreUsuario;
    }

    public boolean validarCredenciales(String nombreUsuario, String contrasena) {
        if (nombreUsuario == null || contrasena == null) {
            throw new IllegalArgumentException("Debe ingresar sus credenciales.");
        }
        return this.nombreUsuario.equals(nombreUsuario) && this.contrasena.equals(contrasena);
    }

    public void cambiarContrasena(String nuevaContrasena) {
        if (nuevaContrasena == null || nuevaContrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede estar vacía.");
        }

        this.contrasena = nuevaContrasena;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto;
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

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        cambiarContrasena(contrasena);
    }

    public Inventario getInventario() {
        return inventario;
    }

    public ArrayList<Tratamiento> getTratamientos() {
        return tratamientos;
    }

    public ArrayList<Sesion> getSesiones() {
        return sesiones;
    }

    public ArrayList<RecuperacionContrasena> getRecuperaciones() {
        return recuperaciones;
    }

    public ArrayList<Reporte> getReportes() {
        return reportes;
    }

    public HistorialAdministracion getHistorial() {
        return historial;
    }

    public boolean verificarPalabraClave(String palabraClave) {
        return this.palabraClave.equals(palabraClave);
    }

    public String getPalabraClave() {
        return palabraClave;
    }

    public void setPalabraClave(String palabraClave) {
        if (palabraClave == null || palabraClave.trim().isEmpty()) {
            throw new IllegalArgumentException("La palabra clave no puede estar vacía.");
        }
        this.palabraClave = palabraClave;
    }

    public ArrayList<Medicamento> getMedicamentos() {
        return inventario.getLotes();
    }
}