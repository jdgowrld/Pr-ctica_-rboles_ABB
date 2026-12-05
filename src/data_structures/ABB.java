package data_structures;

import models.Nodo;

public class ABB {
    public Nodo raiz;

    public ABB() {
        this.raiz = null;
    }

    public boolean estaVacio() {
        return this.raiz == null;
    }

    private void validarPalabra(String palabra) {
        if (palabra == null || palabra.trim().isEmpty()) {
            throw new IllegalArgumentException("La palabra no puede ser nula ni estar vacia.");
        }
    }


    // BLOQUE BUCIO: INSERTAR, RECORRIDOS (SRP) Y LIBERAR (POSTORDER)
    // =========================================================
    public void insertar(String palabra) {
        validarPalabra(palabra);
        this.raiz = insertarRec(this.raiz, palabra);
    }

    private Nodo insertarRec(Nodo actual, String palabra) {
        if (actual == null) {
            return new Nodo(palabra);
        }
        // Orden alfabetico sin importar may/min conservando el texto original
        int comparacion = palabra.compareToIgnoreCase(actual.info);

        if (comparacion < 0) {
            actual.izq = insertarRec(actual.izq, palabra);
        } else {
            // Mayor o igual (permite elementos repetidos) va a la derecha
            actual.der = insertarRec(actual.der, palabra);
        }

        return actual;
    }

    public String mostrarPreOrder() {
        StringBuilder sb = new StringBuilder("Recorrido PreOrder: ");
        preOrderRec(this.raiz, sb);
        return sb.toString().trim();
    }

    private void preOrderRec(Nodo actual, StringBuilder sb) {
        if (actual != null) {
            sb.append("[").append(actual.info).append("] ");
            preOrderRec(actual.izq, sb);
            preOrderRec(actual.der, sb);
        }
    }

    public String mostrarInOrder() {
        StringBuilder sb = new StringBuilder("Recorrido InOrder (Ordenado): ");
        inOrderRec(this.raiz, sb);
        return sb.toString().trim();
    }

    private void inOrderRec(Nodo actual, StringBuilder sb) {
        if (actual != null) {
            inOrderRec(actual.izq, sb);
            sb.append("[").append(actual.info).append("] ");
            inOrderRec(actual.der, sb);
        }
    }

    public String mostrarPostOrder() {
        StringBuilder sb = new StringBuilder("Recorrido PostOrder: ");
        postOrderRec(this.raiz, sb);
        return sb.toString().trim();
    }

    private void postOrderRec(Nodo actual, StringBuilder sb) {
        if (actual != null) {
            postOrderRec(actual.izq, sb);
            postOrderRec(actual.der, sb);
            sb.append("[").append(actual.info).append("] ");
        }
    }

    public void liberar() {
        liberarPostOrder(this.raiz);
        this.raiz = null;
    }

    private void liberarPostOrder(Nodo actual) {
        if (actual != null) {
            liberarPostOrder(actual.izq);
            liberarPostOrder(actual.der);
            actual.izq = null;
            actual.der = null;
        }
    }


    // BLOQUE DANI: BÚSQUEDA CON NIVEL Y BUSCAR PADRE

    public int buscarNivel(String palabra) {
        validarPalabra(palabra);
        // TODO Dani: Implementar búsqueda recursiva empezando en nivel 1 desde raiz.
        return -1;
    }

    public Nodo buscarPadre(String palabra) {
        validarPalabra(palabra);
        // TODO Dani: Retornar el nodo padre de 'palabra' (o null si es raiz o no existe)
        // para apoyar el algoritmo de eliminación de Emi.
        return null;
    }


    // BLOQUE EMI: ELIMINAR (3 CASOS) Y MODIFICAR

    public boolean eliminar(String palabra) {
        validarPalabra(palabra);
        // TODO Emi: Implementar eliminación conservando orden (hoja, 1 hijo, 2 hijos con predecesor).
        // Retornar true si se eliminó, false si no se encontró.
        return false;
    }

    public boolean modificar(String palabraVieja, String palabraNueva) {
        validarPalabra(palabraVieja);
        validarPalabra(palabraNueva);
        // TODO Emi: Si eliminar(palabraVieja) es true -> insertar(palabraNueva) y retornar true.
        return false;
    }
}