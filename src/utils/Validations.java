package utils;

import java.util.Scanner;

public class Validations {

    public static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                String entrada = scanner.nextLine().trim();
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un numero entero valido.");
            }
        }
    }

    public static String leerCadenaNoVacia(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            if (entrada != null && !entrada.trim().isEmpty()) {
                return entrada.trim();
            }
            System.out.println("Error: La palabra no puede estar vacia.");
        }
    }

    public static void pausarConEnter(Scanner scanner) {
        System.out.print("Presiona ENTER para volver al menu principal...");
        scanner.nextLine();
    }
}