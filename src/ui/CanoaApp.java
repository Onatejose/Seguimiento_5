package ui;
import java.util.Scanner;
import java.time.LocalDate;
import model.CanoaController;

public class CanoaApp {

    /**
     * Registra un nuevo usuario en el sistema.
     * Si el tipo de usuario ingresado es Premium, también solicita la fecha de inscripción
     * y asigna un descuento base del 10%.
     *
     * Pre: El lector y el controlador deben estar inicializados.
     * Pos: Se ha intentado registrar un usuario regular o premium en el sistema.
     *
     * @param lector Scanner para leer datos ingresados por el usuario.
     * @param controller Controlador de la aplicación que gestiona los registros.
     * @return No retorna valor. Muestra en consola el resultado del registro.
     */
    private static void registrarUsuario(Scanner lector, CanoaController controller) {
        System.out.print("Nombre completo: ");
        String nombre = lector.nextLine();
        System.out.print("Documento: ");
        String doc = lector.nextLine();
        System.out.print("Email: ");
        String email = lector.nextLine();
        System.out.print("Teléfono: ");
        String tel = lector.nextLine();
        System.out.print("Tipo (R=Regular, P=Premium): ");
        String tipo = lector.nextLine();
        if (tipo.equalsIgnoreCase("P")) {
            System.out.print("Fecha inscripción Premium (YYYY-MM-DD): ");
            LocalDate f = LocalDate.parse(lector.nextLine());
            double d = 0.10;
            String mensaje = controller.registrarUsuarioPremium(nombre, doc, email, tel, f, d);
            System.out.println(mensaje);
        } else {
            String mensaje = controller.registrarUsuarioRegular(nombre, doc, email, tel);
            System.out.println(mensaje);
        }
    }

    /**
     * Registra un nuevo pasaje en el sistema.
     * Dependiendo del tipo de clase ingresada (Económica o Ejecutiva), se piden datos
     * adicionales específicos como grupo de abordaje o código de silla.
     *
     * Pre: El lector y el controlador deben estar inicializados.
     * Pos: Se ha intentado registrar un pasaje con los datos ingresados.
     *
     * @param lector Scanner utilizado para la entrada de datos.
     * @param controller Controlador de la aplicación que gestiona los pasajes.
     * @return No retorna valor. Muestra en consola el resultado del registro.
     */
    private static void registrarPasaje(Scanner lector, CanoaController controller) {
        System.out.print("Aerolínea: ");
        String aerolinea = lector.nextLine();
        System.out.print("Número de vuelo: ");
        String num = lector.nextLine();
        System.out.print("Ciudad de salida: ");
        String cs = lector.nextLine();
        System.out.print("Ciudad de llegada: ");
        String cl = lector.nextLine();
        System.out.print("Fecha de salida (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(lector.nextLine());
        System.out.print("Kilómetros: ");
        int kms = lector.nextInt();
        lector.nextLine();
        System.out.print("Clase (E/J): ");
        String clase = lector.nextLine();
        if (clase.equalsIgnoreCase("J")) {
            System.out.print("Código de silla: ");
            String silla = lector.nextLine();
            String mensaje = controller.registrarPasajeEjecutivo(aerolinea, num, cs, cl, fecha, kms, silla);
            System.out.println(mensaje);
        } else {
            System.out.print("Grupo de abordaje: ");
            int grupo = lector.nextInt();
            lector.nextLine();
            String mensaje = controller.registrarPasajeEconomico(aerolinea, num, cs, cl, fecha, kms, grupo);
            System.out.println(mensaje);
        }
    }

    /**
     * Realiza una reserva para un usuario y muestra un resumen.
     *
     * Pre: El controlador debe tener usuarios y pasajes registrados previamente.
     * Pos: Se ha intentado realizar la reserva para el usuario indicado y se muestra el resumen.
     *
     * @param lector Scanner usado para ingresar los datos requeridos.
     * @param controller Controlador de la aplicación que gestiona las reservas.
     * @return No retorna valor. Muestra en consola el resumen de la reserva.
     */
    private static void hacerReserva(Scanner lector, CanoaController controller) {
        System.out.print("Documento del usuario: ");
        String doc = lector.nextLine();
        System.out.print("Aerolínea: ");
        String aerolinea = lector.nextLine();
        System.out.print("Número de vuelo: ");
        String num = lector.nextLine();
        System.out.print("Fecha de salida (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(lector.nextLine());
        String resumen = controller.reservarYObtenerResumen(doc, aerolinea, num, fecha);
        System.out.println();
        System.out.println(resumen);
    }

    /**
     * Despliega la lista de todos los usuarios registrados en el sistema.
     *
     * Pre: El controlador debe estar inicializado.
     * Pos: Se muestra la lista de usuarios por consola.
     *
     * @param controller Controlador de la aplicación que gestiona los usuarios.
     * @return No retorna valor. Imprime el listado de usuarios en consola.
     */
    private static void desplegarUsuarios(CanoaController controller) {
        String listado = controller.desplegarUsuarios();
        System.out.println(listado);
    }

    /**
     * Cuenta e imprime la cantidad de usuarios Premium con un descuento mayor al base (10%).
     *
     * Pre: El controlador debe tener usuarios registrados.
     * Pos: Se muestra en consola el conteo de usuarios Premium con descuento superior.
     *
     * @param controller Controlador de la aplicación que gestiona los usuarios Premium.
     * @return No retorna valor. Imprime el número de usuarios que cumplen la condición.
     */
    private static void contarPremiumConDescuentoSuperiorABase(CanoaController controller) {
        int conteo = controller.contarPremiumConDescuentoSuperiorABase();
        System.out.println("Premium con descuento > 10%: " + conteo);
    }

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        CanoaController controller = new CanoaController();
        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenu");
            System.out.println("1) Registrar usuario");
            System.out.println("2) Registrar pasaje");
            System.out.println("3) Hacer reserva");
            System.out.println("4) Desplegar usuarios");
            System.out.println("5) Desplegar premium con descuento > 10%");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String opcion = lector.nextLine();

            switch (opcion) {
                case "1":
                    registrarUsuario(lector, controller);
                    break;
                case "2":
                    registrarPasaje(lector, controller);
                    break;
                case "3":
                    hacerReserva(lector, controller);
                    break;
                case "4":
                    desplegarUsuarios(controller);
                    break;
                case "5":
                    contarPremiumConDescuentoSuperiorABase(controller);
                    break;
                case "0":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}
