package models;

public class Nodo {
    public String info;
    public Nodo izq;
    public Nodo der;

    public Nodo(String info) {
        this.info = info;
        this.izq = null;
        this.der = null;
    }
}