
package videoclub;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Lector {
    private static final Scanner sc = new Scanner(System.in);

    public static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Error: El texto no puede estar vacio.");
        }
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    public static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero decimal valido.");
            }
        }
    }

    public static String leerDni(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String dni = sc.nextLine().trim();
            if (dni.matches("\\d{8}")) {
                return dni;
            }
            System.out.println("Error: El DNI debe tener exactamente 8 digitos.");
        }
    }

    public static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Error: Formato invalido. Use yyyy-MM-dd (ej. 2026-12-03).");
            }
        }
    }
}
