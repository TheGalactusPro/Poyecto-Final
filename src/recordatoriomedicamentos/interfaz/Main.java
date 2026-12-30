package recordatoriomedicamentos.interfaz;
import recordatoriomedicamentos.modelo.*;
import recordatoriomedicamentos.negocio.*;

import java.time.LocalDate;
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

        Usuario usuario = new Usuario("Juan Pérez", "juan", "1234", "medicina");
        usuarios.add(usuario);
        LocalDate fechaPredeterminada = LocalDate.now().plusDays(30);
        String fecha = fechaPredeterminada.toString();
        usuario.getInventario().registrarLote(new Medicamento("Paracetamol", "Tabletas", 30, fecha));
        usuario.getInventario().registrarLote(new Medicamento("Loratadina", "Tabletas", 20, fecha));
        usuario.getInventario().registrarLote(new Medicamento("Ibuprofeno", "Tabletas", 25, fecha));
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
            System.out.println("5. Volver al menú principal");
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
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("La fecha ingresada no es válida.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        } while (opcion != 5);
    }

    public static void registrarMedicamento() {
        System.out.println("\nREGISTRAR MEDICAMENTO");
        System.out.print("Ingrese el nombre del medicamento: ");
        String nombre = entrada.nextLine();
        System.out.print("Ingrese la unidad de medida: ");
        String unidad = entrada.nextLine();
        System.out.print("Ingrese la cantidad: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese la fecha de caducidad (YYYY-MM-DD): ");
        String fecha = entrada.nextLine();
        Medicamento medicamento = new Medicamento(nombre, unidad, cantidad, fecha);
        usuario.getInventario().registrarLote(medicamento);
        medicamento.registrarMedicamento();
    }

    public static void consultarMedicamentos() {
        System.out.println("\nINVENTARIO GENERAL");
        ArrayList<Medicamento> lotes = usuario.getInventario().getLotes();
        ArrayList<Medicamento> productos = new ArrayList<>();
        for (Medicamento medicamento : lotes) {
            if (!medicamento.isEstado()) {
                continue;
            }
            boolean existe = false;
            for (Medicamento producto : productos) {
                if (producto.getNombreMedicamento().equalsIgnoreCase(medicamento.getNombreMedicamento()) && producto.getUnidadMedida().equalsIgnoreCase(medicamento.getUnidadMedida())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                productos.add(medicamento);
            }
        }
        if (productos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (Medicamento producto : productos) {
            int total = 0;
            for (Medicamento lote : lotes) {
                if (lote.isEstado() && lote.getNombreMedicamento().equalsIgnoreCase(producto.getNombreMedicamento()) && lote.getUnidadMedida().equalsIgnoreCase(producto.getUnidadMedida())) {
                    total += lote.getCantidad();
                }
            }
            System.out.println("\nMedicamento: " + producto.getNombreMedicamento());
            System.out.println("Unidad de medida: " + producto.getUnidadMedida());
            System.out.println("Cantidad total: " + total);
        }
        System.out.print("\n¿Desea consultar los lotes por separado? (SI/NO): ");
        String respuesta = entrada.nextLine();
        if (!respuesta.equalsIgnoreCase("SI")) {
            return;
        }
        System.out.println("\nSELECCIONE UN MEDICAMENTO");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).getNombreMedicamento() + " - " + productos.get(i).getUnidadMedida());
        }
        System.out.print("Seleccione una opción: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > productos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento seleccionado = productos.get(opcion - 1);
        System.out.println("\nLOTES DE " + seleccionado.getNombreMedicamento().toUpperCase());
        int numeroLote = 1;
        for (Medicamento lote : lotes) {
            if (lote.isEstado() && lote.getNombreMedicamento().equalsIgnoreCase(seleccionado.getNombreMedicamento()) && lote.getUnidadMedida().equalsIgnoreCase(seleccionado.getUnidadMedida())) {
                System.out.println("\nLote " + numeroLote);
                System.out.println("Cantidad: " + lote.getCantidad());
                System.out.println("Fecha de caducidad: " + lote.getFechaCaducidad());
                numeroLote++;
            }
        }
    }

    public static void modificarMedicamento() {
        System.out.println("\nMODIFICAR MEDICAMENTO");
        ArrayList<Medicamento> lotes = usuario.getInventario().getLotes();
        ArrayList<Medicamento> productos = new ArrayList<>();
        for (Medicamento medicamento : lotes) {
            if (!medicamento.isEstado()) {
                continue;
            }
            boolean existe = false;
            for (Medicamento producto : productos) {
                if (producto.getNombreMedicamento().equalsIgnoreCase(medicamento.getNombreMedicamento()) && producto.getUnidadMedida().equalsIgnoreCase(medicamento.getUnidadMedida())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                productos.add(medicamento);
            }
        }
        if (productos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).getNombreMedicamento() + " - " + productos.get(i).getUnidadMedida());
        }
        System.out.print("Seleccione el medicamento: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > productos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento seleccionado = productos.get(opcion - 1);
        System.out.println("\n¿QUÉ DESEA MODIFICAR?");
        System.out.println("1. Nombre del medicamento");
        System.out.println("2. Unidad de medida");
        System.out.println("3. Agregar cantidad");
        System.out.println("4. Volver");
        System.out.print("Seleccione una opción: ");
        int opcionModificar = entrada.nextInt();
        entrada.nextLine();
        switch (opcionModificar) {
            case 1:
                System.out.print("Ingrese el nuevo nombre: ");
                String nuevoNombre = entrada.nextLine();
                if (nuevoNombre.trim().isEmpty()) {
                    throw new IllegalArgumentException("El nombre no puede estar vacío.");
                }
                for (Medicamento lote : lotes) {
                    if (lote.isEstado() && lote.getNombreMedicamento().equalsIgnoreCase(seleccionado.getNombreMedicamento()) && lote.getUnidadMedida().equalsIgnoreCase(seleccionado.getUnidadMedida())) {
                        lote.setNombreMedicamento(nuevoNombre);
                    }
                }
                break;
            case 2:
                System.out.print("Ingrese la nueva unidad de medida: ");
                String nuevaUnidad = entrada.nextLine();
                if (nuevaUnidad.trim().isEmpty()) {
                    throw new IllegalArgumentException("La unidad de medida no puede estar vacía.");
                }
                for (Medicamento lote : lotes) {
                    if (lote.isEstado() && lote.getNombreMedicamento().equalsIgnoreCase(seleccionado.getNombreMedicamento()) && lote.getUnidadMedida().equalsIgnoreCase(seleccionado.getUnidadMedida())) {
                        lote.setUnidadMedida(nuevaUnidad);
                    }
                }
                break;
            case 3:
                System.out.print("Ingrese la cantidad que desea agregar: ");
                int cantidad = entrada.nextInt();
                entrada.nextLine();
                System.out.print("Ingrese la fecha de caducidad del nuevo lote (YYYY-MM-DD): ");
                String fecha = entrada.nextLine();
                Medicamento nuevoLote = new Medicamento(seleccionado.getNombreMedicamento(), seleccionado.getUnidadMedida(), cantidad, fecha);
                usuario.getInventario().registrarLote(nuevoLote);
                nuevoLote.registrarMedicamento();
                break;
            case 4:
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    public static void eliminarMedicamento() {
        System.out.println("\nELIMINAR MEDICAMENTO");
        ArrayList<Medicamento> lotes = usuario.getInventario().getLotes();
        ArrayList<Medicamento> productos = new ArrayList<>();
        for (Medicamento medicamento : lotes) {
            if (!medicamento.isEstado()) {
                continue;
            }
            boolean existe = false;
            for (Medicamento producto : productos) {
                if (producto.getNombreMedicamento().equalsIgnoreCase(medicamento.getNombreMedicamento()) && producto.getUnidadMedida().equalsIgnoreCase(medicamento.getUnidadMedida())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                productos.add(medicamento);
            }
        }
        if (productos.isEmpty()) {
            System.out.println("No hay medicamentos registrados.");
            return;
        }
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).getNombreMedicamento() + " - " + productos.get(i).getUnidadMedida());
        }
        System.out.print("Seleccione el medicamento que desea eliminar: ");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        if (opcion < 1 || opcion > productos.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        Medicamento seleccionado = productos.get(opcion - 1);
        usuario.getInventario().eliminarMedicamento(seleccionado.getNombreMedicamento(), seleccionado.getUnidadMedida());
    }
}