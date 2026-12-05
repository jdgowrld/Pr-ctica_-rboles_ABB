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

    // =========================================================
    // BLOQUE BUCIO: INSERTAR, RECORRIDOS Y LIBERAR (POSTORDER)
    // =========================================================

    public void insertar(String palabra) {
        this.raiz = insertarRec(this.raiz, palabra);
    }

    private Nodo insertarRec(Nodo actual, String palabra) {
        // Caso base: llegamos a una referencia nula, creamos el nuevo nodo
        if (actual == null) {
            return new Nodo(palabra);
        }

        // Comparación ignorando mayúsculas/minúsculas, pero guardando 'palabra' intacta
        int comparacion = palabra.compareToIgnoreCase(actual.info);

        if (comparacion < 0) {
            // Menor va a la izquierda
            actual.izq = insertarRec(actual.izq, palabra);
        } else {
            // Mayor o igual (permite repetidos) va a la derecha
            actual.der = insertarRec(actual.der, palabra);
        }

        return actual;
    }

    public void mostrarPreOrder() {
        System.out.print("Recorrido PreOrder: ");
        preOrderRec(this.raiz);
        System.out.println();
    }

    private void preOrderRec(Nodo actual) {
        if (actual != null) {
            System.out.print("[" + actual.info + "] ");
            preOrderRec(actual.izq);
            preOrderRec(actual.der);
        }
    }

    public void mostrarInOrder() {
        System.out.print("Recorrido InOrder (Ordenado): ");
        inOrderRec(this.raiz);
        System.out.println();
    }

    private void inOrderRec(Nodo actual) {
        if (actual != null) {
            inOrderRec(actual.izq);
            System.out.print("[" + actual.info + "] ");
            inOrderRec(actual.der);
        }
    }

    public void mostrarPostOrder() {
        System.out.print("Recorrido PostOrder: ");
        postOrderRec(this.raiz);
        System.out.println();
    }

    private void postOrderRec(Nodo actual) {
        if (actual != null) {
            postOrderRec(actual.izq);
            postOrderRec(actual.der);
            System.out.print("[" + actual.info + "] ");
        }
    }

    public void liberar() {
        liberarPostOrder(this.raiz);
        this.raiz = null; // Al final la raíz queda en nulo
    }

    private void liberarPostOrder(Nodo actual) {
        if (actual != null) {
            liberarPostOrder(actual.izq);
            liberarPostOrder(actual.der);
            // Desconectamos referencias en PostOrder para liberar memoria
            actual.izq = null;
            actual.der = null;
        }
    }

    // =========================================================
    // BLOQUE DANI: BÚSQUEDA CON NIVEL Y BUSCAR PADRE
    // =========================================================

    public int buscarNivel(String palabra) {
        // TODO Dani: Implementar búsqueda recursiva empezando en nivel 1 desde raiz.
        // Retornar el nivel si se encuentra, o -1 si no existe en el ABB.
        return -1;
    }

    // =========================================================
    // BLOQUE EMI: ELIMINAR (3 CASOS) Y MODIFICAR
    // =========================================================

    public boolean eliminar(String palabra) {
        // TODO Emi: Implementar eliminación conservando orden (hoja, 1 hijo, 2 hijos con predecesor).
        // Retornar true si se eliminó, false si no se encontró.
        return false;
    }

    public boolean modificar(String palabraVieja, String palabraNueva) {
        // TODO Emi: Verificar si existe/eliminar palabraVieja; si se elimina, insertar(palabraNueva).
        return false;
    }
}