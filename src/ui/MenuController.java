package ui;

import data_structures.ABB;
import utils.Validations;
import java.util.Scanner;

public class MenuController {
    private final Scanner scanner;
    private final ABB arbol;

    public MenuController() {
        this.scanner = new Scanner(System.in);
        this.arbol = new ABB();
    }

    public void iniciar() {
        int opcion = 0;

        while (opcion != 8) {
            mostrarMenuPrincipal();
            opcion = Validations.leerEntero(scanner, "Elija una opcion: ");

            try {
                switch (opcion) {
                    case 1 -> {
                        manejarInicializarBorrar();
                        Validations.pausarConEnter(scanner);
                    }
                    case 2 -> {
                        manejarMostrarArbol();
                        Validations.pausarConEnter(scanner);
                    }
                    case 3 -> {
                        manejarBuscar();
                        Validations.pausarConEnter(scanner);
                    }
                    case 4 -> {
                        manejarInsertar();
                        Validations.pausarConEnter(scanner);
                    }
                    case 5 -> {
                        manejarEliminar();
                        Validations.pausarConEnter(scanner);
                    }
                    case 6 -> {
                        manejarModificar();
                        Validations.pausarConEnter(scanner);
                    }
                    case 7 -> {
                        mostrarCreditos();
                        Validations.pausarConEnter(scanner);
                    }
                    case 8 -> System.out.println("Saliendo del sistema de ABB. ¡Hasta luego!");
                    default -> {
                        System.out.println("Opcion no valida. Escoja un numero del 1 al 8.");
                        Validations.pausarConEnter(scanner);
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validacion: " + e.getMessage());
                Validations.pausarConEnter(scanner);
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                Validations.pausarConEnter(scanner);
            }
        }
        scanner.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println(" GESTION DE ARBOL BINARIO DE BUSQUEDA (ABB) ");
        System.out.println("1. Inicializar / Borrar Arbol");
        System.out.println("2. Mostrar Arbol");
        System.out.println("3. Buscar");
        System.out.println("4. Insertar");
        System.out.println("5. Eliminar");
        System.out.println("6. Modificar");
        System.out.println("7. Creditos");
        System.out.println("8. Salir");
    }

    private void manejarInicializarBorrar() {
        System.out.println("--- INICIALIZAR / BORRAR ARBOL ---");
        if (arbol.estaVacio()) {
            System.out.println("El arbol ya se encuentra vacio e inicializado.");
        } else {
            arbol.liberar();
            System.out.println("Arbol liberado en PostOrder y raiz establecida en nulo.");
        }
    }

    private void manejarMostrarArbol() {
        System.out.println("--- MOSTRAR ARBOL ---");
        if (arbol.estaVacio()) {
            System.out.println("Aviso: El arbol esta vacio. No hay nodos para mostrar.");
            return;
        }

        System.out.println("Selecciona el tipo de recorrido:");
        System.out.println("1. PreOrder");
        System.out.println("2. InOrder");
        System.out.println("3. PostOrder");

        int tipo = Validations.leerEntero(scanner, "Opcion de recorrido: ");
        switch (tipo) {
            case 1 -> System.out.println(arbol.mostrarPreOrder());
            case 2 -> System.out.println(arbol.mostrarInOrder());
            case 3 -> System.out.println(arbol.mostrarPostOrder());
            default -> System.out.println("Tipo de recorrido no valido.");
        }
    }

    private void manejarBuscar() {
        System.out.println("--- BUSCAR PALABRA ---");
        if (arbol.estaVacio()) {
            System.out.println("Aviso: El arbol esta vacio.");
            return;
        }
        String palabra = Validations.leerCadenaNoVacia(scanner, "Ingresa la palabra a buscar: ");
        int nivel = arbol.buscarNivel(arbol.raiz, palabra,1);

        if (nivel != -1) {
            System.out.println("La palabra '" + palabra + "' fue encontrada en el nivel: " + nivel);
        } else {
            System.out.println("La palabra '" + palabra + "' no se encuentra en el ABB (o pendiente de implementar).");
        }
    }

    private void manejarInsertar() {
        System.out.println("--- INSERTAR PALABRA ---");
        String palabra = Validations.leerCadenaNoVacia(scanner, "Ingresa la palabra a insertar: ");
        arbol.insertar(palabra);
        System.out.println("Palabra '" + palabra + "' insertada correctamente en el ABB.");
    }

    private void manejarEliminar() {
        System.out.println("--- ELIMINAR PALABRA ---");
        if (arbol.estaVacio()) {
            System.out.println("Aviso: El arbol esta vacio.");
            return;
        }
        String palabra = Validations.leerCadenaNoVacia(scanner, "Ingresa la palabra a eliminar: ");
        boolean eliminado = arbol.eliminar(palabra);

        if (eliminado) {
            System.out.println("La palabra '" + palabra + "' fue eliminada correctamente.");
        } else {
            System.out.println("No se encontro la palabra '" + palabra + "' (o pendiente de implementar).");
        }
    }

    private void manejarModificar() {
        System.out.println("--- MODIFICAR PALABRA ---");
        if (arbol.estaVacio()) {
            System.out.println("Aviso: El arbol esta vacio.");
            return;
        }
        String vieja = Validations.leerCadenaNoVacia(scanner, "Ingresa la palabra actual a modificar: ");
        String nueva = Validations.leerCadenaNoVacia(scanner, "Ingresa la nueva palabra: ");
        boolean modificado = arbol.modificar(vieja, nueva);

        if (modificado) {
            System.out.println("Palabra modificada y reordenada correctamente en el ABB.");
        } else {
            System.out.println("No se pudo localizar '" + vieja + "' (o pendiente de implementar).");
        }
    }

    private void mostrarCreditos() {
        System.out.println("--- CREDITOS ---");
        System.out.println("Materia: Estructuras de Datos");
        System.out.println("Integrantes:");
        System.out.println("- Juan Diego Arroyo Bucio [55420050]");
        System.out.println("- Daniel Martinez Rodriguez [25420122]");
        System.out.println("- Emiliano Lara [25420010]");
    }
}