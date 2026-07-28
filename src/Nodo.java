public class Nodo {
    private String simbolo;
    private int linea;
    private int columna;
    private Nodo siguiente;

    public Nodo(String simbolo, int linea, int columna) {
        this.simbolo = simbolo;
        this.linea = linea;
        this.columna = columna;
    this.siguiente = null;
}

    public String getSimbolo() { return simbolo; }
    public int getLinea() { return linea; }
    public int getColumna() { return columna; }
    public Nodo getSiguiente() { return siguiente; }
    public void setSiguiente(Nodo siguiente) { this.siguiente = siguiente; }
}