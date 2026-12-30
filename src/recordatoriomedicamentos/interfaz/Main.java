package recordatoriomedicamentos.interfaz;
import recordatoriomedicamentos.modelo.*;
import recordatoriomedicamentos.negocio.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    static Scanner entrada = new Scanner(System.in);
    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static Usuario usuario;

    // MODULO 1

    public static void main() {
        cargarDatosPredeterminados();
        int opcion;
        do {
            System.out.println("\nRECORDATORIO MEDICAMENTOS");
            System.out.println("1. Iniciar sesión");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Recuperar contraseña");
            System.out.println("4. Salir del sistema");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            try {
                switch (opcion) {
                    case 1:
                        iniciarSesion();
                        break;
                    case 2:
                        registrarUsuario();
                        break;
                    case 3:
                        recuperarContrasena();
                        break;
                    case 4:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción incorrecta.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 4);
    }

    public static void registrarUsuario() {
        System.out.println("\nREGISTRO DE USUARIO");
        System.out.print("Ingrese su nombre completo: ");
        String nombreCompleto = entrada.nextLine();
        System.out.print("Ingrese un nombre de usuario: ");
        String nombreUsuario = entrada.nextLine();
        if (existeUsuario(nombreUsuario)) {
            System.out.println("El nombre de usuario ya existe.");
            return;
        }
        System.out.print("Ingrese una contraseña: ");
        String contrasena = entrada.nextLine();
        System.out.print("Ingrese una palabra clave para recuperar su contraseña: ");
        String palabraClave = entrada.nextLine();
        Usuario nuevoUsuario = new Usuario(nombreCompleto, nombreUsuario, contrasena, palabraClave);
        usuarios.add(nuevoUsuario);
        usuario = nuevoUsuario;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Sesion sesion = new Sesion(LocalDateTime.now().format(formato));
        sesion.setNombreUsuario(usuario.getNombreUsuario());
        sesion.iniciarSesion();
        usuario.getSesiones().add(sesion);
        System.out.println("\nBienvenido, " + usuario.getNombreCompleto());
        menuPrincipalUsuario(sesion);
    }

    public static boolean existeUsuario(String nombreUsuario) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)) {
                return true;
            }
        }
        return false;
    }

    public static void iniciarSesion() {
        System.out.println("\nINICIAR SESIÓN");
        System.out.print("Nombre de usuario: ");
        String nombreUsuario = entrada.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = entrada.nextLine();
        for (Usuario u : usuarios) {
            if (u.validarCredenciales(nombreUsuario, contrasena)) {
                usuario = u;
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                Sesion sesion = new Sesion(LocalDateTime.now().format(formato));
                sesion.setNombreUsuario(usuario.getNombreUsuario());
                sesion.iniciarSesion();
                usuario.getSesiones().add(sesion);
                System.out.println("\nBienvenido, " + usuario.getNombreCompleto());
                menuPrincipalUsuario(sesion);
                return;
            }
        }
        System.out.println("Usuario o contraseña incorrectos.");
    }

    public static void recuperarContrasena() {
        System.out.println("\nRECUPERAR CONTRASEÑA");
        System.out.print("Ingrese su nombre de usuario: ");
        String nombreUsuario = entrada.nextLine();
        Usuario usuarioEncontrado = null;
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equals(nombreUsuario)) {
                usuarioEncontrado = u;
                break;
            }
        }
        if (usuarioEncontrado == null) {
            System.out.println("El nombre de usuario no existe.");
            return;
        }
        int intentos = 0;
        boolean palabraCorrecta = false;
        while (intentos < 3 && !palabraCorrecta) {
            System.out.print("Ingrese su palabra clave: ");
            String palabraClave = entrada.nextLine();
            if (usuarioEncontrado.verificarPalabraClave(palabraClave)) {
                palabraCorrecta = true;
            } else {
                intentos++;
                System.out.println("Palabra clave incorrecta.");
                System.out.println("Intentos restantes: " + (3 - intentos));
            }
        }
        if (!palabraCorrecta) {
            System.out.println("Ha superado el límite de intentos.");
            System.out.println("Regresando al menú de inicio de sesión...");
            return;
        }
        System.out.print("Ingrese su nueva contraseña: ");
        String nuevaContrasena = entrada.nextLine();
        RecuperacionContrasena recuperacion = new RecuperacionContrasena(nombreUsuario);
        recuperacion.recuperarContrasena(usuarioEncontrado, usuarioEncontrado.getPalabraClave(), nuevaContrasena);
        usuarioEncontrado.getRecuperaciones().add(recuperacion);
    }

    // USUARIO PREDETERMINADO

    public static void cargarDatosPredeterminados() {
        Usuario juan = new Usuario("Juan Pérez", "juan", "1234", "medicina");
        juan.getMedicamentos().add(new Medicamento("Paracetamol", "Tabletas", 30, "2026-10-10"));
        juan.getMedicamentos().add(new Medicamento("Loratadina", "Tabletas", 20, "2026-09-15"));
        juan.getMedicamentos().add(new Medicamento("Ibuprofeno", "Tabletas", 25, "2026-08-20"));
        usuarios.add(juan);
    }

    // MENU PRINCIPAL

    public static void menuPrincipalUsuario(Sesion sesion) {
        int opcion;
        do {
            System.out.println("\nMENÚ PRINCIPAL");
            System.out.println("1. Gestión de medicamentos");
            System.out.println("2. Gestión de tratamientos y horarios");
            System.out.println("3. Recordatorios y registro de tomas");
            System.out.println("4. Reportes personales");
            System.out.println("5. Cerrar sesión");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            try {
                switch (opcion) {
                    case 1:
                        menuMedicamentos();
                        break;
                    case 2:
                        //menuTratamientos();
                        break;
                    case 3:
                        //menuRecordatorios();
                        break;
                    case 4:
                        System.out.println("Módulo por programar.");
                        break;
                    case 5:
                        sesion.cerrarSesion();
                        usuario = null;
                        break;
                    default:
                        System.out.println("Opción incorrecta.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 5);
    }

    // MODULO 2

    public static void menuMedicamentos() {
        int opcion;
        do {
            System.out.println("\nGESTIÓN DE MEDICAMENTOS");
            System.out.println("1. Registrar medicamento");
            System.out.println("2. Consultar medicamentos");
            System.out.println("3. Modificar medicamento");
            System.out.println("4. Eliminar medicamento");
            System.out.println("5. Agregar cantidad");
            System.out.println("6. Consultar medicamentos con pocas existencias");
            System.out.println("7. Volver al menú principal");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            try {
                switch (opcion) {

                    case 1:
                        registrarMedicamento();
                        break;
                    case 2:
                        consultarMedicamentos();
                        break;
                    case 3:
                        modificarMedicamento();
                        break;
                    case 4:
                        eliminarMedicamento();
                        break;
                    case 5:
                        agregarCantidad();
                        break;
                    case 6:
                        consultarPocasExistencias();
                        break;
                    case 7:
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("La fecha ingresada no es válida.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 7);
    }

    public static void registrarMedicamento() {
        System.out.println("\nREGISTRAR MEDICAMENTO");
        System.out.print("Ingrese el nombre del medicamento: ");
        String nombre = entrada.nextLine();
        System.out.print("Ingrese la unidad de medida: ");
        String unidad = entrada.nextLine();
        System.out.print("Ingrese la cantidad disponible: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
        String fecha = entrada.nextLine();
        Medicamento medicamento = new Medicamento(nombre, unidad, cantidad, fecha);
        usuario.getMedicamentos().add(medicamento);
        medicamento.registrarMedicamento();
    }

    public static void consultarMedicamentos() {
        System.out.println("\nMEDICAMENTOS REGISTRADOS");
        if (usuario.getMedicamentos().isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (Medicamento medicamento : usuario.getMedicamentos()) {
            if (medicamento.isEstado()) {
                medicamento.consultarMedicamento();
                System.out.println("-------------------------");
            }
        }
    }

    public static void modificarMedicamento() {
        System.out.println("\nMODIFICAR MEDICAMENTO");
        ArrayList<Medicamento> medicamentos = usuario.getMedicamentos();
        if (medicamentos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        ArrayList<Medicamento> activos = new ArrayList<>();
        for (Medicamento medicamento : medicamentos) {
            if (medicamento.isEstado()) {
                activos.add(medicamento);
            }
        }
        if (activos.isEmpty()) {
            System.out.println("No hay medicamentos activos.");
            return;
        }
        for (int i = 0; i < activos.size(); i++) {
            System.out.println((i + 1) + ". " + activos.get(i).getNombreMedicamento());
        }
        System.out.print("Seleccione el medicamento que desea modificar: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > activos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento medicamento = activos.get(opcion - 1);
        System.out.print("Ingrese el nuevo nombre: ");
        String nuevoNombre = entrada.nextLine();
        System.out.print("Ingrese la nueva unidad de medida: ");
        String nuevaUnidad = entrada.nextLine();
        medicamento.modificarMedicamento(nuevoNombre, nuevaUnidad);
        System.out.print("¿Desea modificar la fecha de caducidad? (SI/NO): ");
        String respuesta = entrada.nextLine();
        if (respuesta.equalsIgnoreCase("SI")) {
            System.out.print("Ingrese la nueva fecha (YYYY-MM-DD): ");
            String nuevaFecha = entrada.nextLine();
            medicamento.setFechaCaducidad(nuevaFecha);
        }
    }

    public static void eliminarMedicamento() {
        System.out.println("\nELIMINAR MEDICAMENTO");
        ArrayList<Medicamento> medicamentos = usuario.getMedicamentos();
        ArrayList<Medicamento> activos = new ArrayList<>();
        for (Medicamento medicamento : medicamentos) {
            if (medicamento.isEstado()) {
                activos.add(medicamento);
            }
        }
        if (activos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (int i = 0; i < activos.size(); i++) {
            System.out.println((i + 1) + ". " + activos.get(i).getNombreMedicamento());
        }
        System.out.print("Seleccione el medicamento que desea eliminar: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > activos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento medicamento = activos.get(opcion - 1);
        medicamento.eliminarMedicamento();
        medicamentos.remove(medicamento);
    }

    public static void agregarCantidad() {
        System.out.println("\nAGREGAR CANTIDAD");
        ArrayList<Medicamento> medicamentos = usuario.getMedicamentos();
        ArrayList<Medicamento> activos = new ArrayList<>();
        for (Medicamento medicamento : medicamentos) {
            if (medicamento.isEstado()) {
                activos.add(medicamento);
            }
        }
        if (activos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (int i = 0; i < activos.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + activos.get(i).getNombreMedicamento()
                            + " - Cantidad: " + activos.get(i).getCantidad()
            );
        }
        System.out.print("Seleccione el medicamento: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > activos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento medicamento = activos.get(opcion - 1);
        System.out.print("Ingrese la cantidad que desea agregar: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();
        medicamento.agregarCantidad(cantidad);
    }

}