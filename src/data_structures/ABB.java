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


    //para usar este de buscar nivel tiene que poner el nodo en R y el nivel en 1
    public int buscarNivel(Nodo n ,String palabra, int nivel ) {
        validarPalabra(palabra);
        if (n==null) {
            return -1;
        }

        if (palabra.equalsIgnoreCase(n.info)){
            return nivel;
        }

        if (palabra.compareToIgnoreCase(n.info)<0) {
            return buscarNivel(n.izq, palabra , nivel +1);
        } else {
            return buscarNivel(n.der, palabra, nivel+1);
        }

    }

    public Nodo buscarPadre(Nodo n, String palabra) {
        if (n == null || palabra.equalsIgnoreCase(n.info)) {
            return null;
        }

        if (palabra.compareToIgnoreCase(n.info) < 0) {
            if (n.izq == null) {
                return null;
            }
            if (palabra.equalsIgnoreCase(n.izq.info)) {
                return n;
            }
            return buscarPadre(n.izq, palabra);
        } else {
            if (n.der == null) {
                return null;
            }
            if (palabra.equalsIgnoreCase(n.der.info)) {
                return n;
            }
            return buscarPadre(n.der, palabra);
        }
    }



    // BLOQUE EMI: ELIMINAR (3 CASOS) Y MODIFICAR



    public boolean eliminar(String palabra) {
        validarPalabra(palabra);
        boolean[] eliminado = {false};
        this.raiz = eliminarRec(this.raiz, palabra, eliminado);
        return eliminado[0];
    }

    private Nodo eliminarRec(Nodo actual, String palabra, boolean[] eliminado) {
        if (actual == null) {
            return null;
        }

        int comparacion = palabra.compareToIgnoreCase(actual.info);

        if (comparacion < 0) {
            actual.izq = eliminarRec(actual.izq, palabra, eliminado);
        } else if (comparacion > 0) {
            actual.der = eliminarRec(actual.der, palabra, eliminado);
        } else {
            // Nodo encontrado
            eliminado[0] = true;

            // Caso 1: Nodo hoja (sin hijos)
            if (actual.izq == null && actual.der == null) {
                return null;
            }

            // Caso 2: Nodo con 1 solo hijo
            if (actual.izq == null) {
                return actual.der;
            }
            if (actual.der == null) {
                return actual.izq;
            }

            // Caso 3: Nodo con 2 hijos -> sustituir por el predecesor
            // (entrar una vez a la izquierda y bajar todo a la derecha)
            Nodo predecesor = buscarPredecesor(actual.izq);
            actual.info = predecesor.info;

            // Eliminar el nodo predecesor que subimos
            boolean[] descartado = {false};
            actual.izq = eliminarRec(actual.izq, predecesor.info, descartado);
        }

        return actual;
    }

    private Nodo buscarPredecesor(Nodo subarbolIzq) {
        Nodo actual = subarbolIzq;
        while (actual.der != null) {
            actual = actual.der;
        }
        return actual;
    }

    public boolean modificar(String palabraVieja, String palabraNueva) {
        validarPalabra(palabraVieja);
        validarPalabra(palabraNueva);

        if (!eliminar(palabraVieja)) {
            return false;
        }

        insertar(palabraNueva);
        return true;
    }
}