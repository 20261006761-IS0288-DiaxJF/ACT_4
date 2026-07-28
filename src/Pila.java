public class Pila {
    private Nodo cima;

public Pila() {
    this.cima = null;
}

    public void push(String simbolo, int linea, int columna) {
        Nodo nuevo = new Nodo(simbolo, linea, columna);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public Nodo pop() throws ExceptionPilaVacia {
        if (isEmpty()) {
            throw new ExceptionPilaVacia("Error: Intentando realizar pop en una pila vacía.");
        }
        Nodo aux = cima;
        cima = cima.getSiguiente();
        aux.setSiguiente(null);
        return aux;
    }

    public Nodo peek() throws ExceptionPilaVacia {
        if (isEmpty()) {
            throw new ExceptionPilaVacia("Error: La pila está vacía.");
        }
        return cima;
    }

    public boolean isEmpty() {
        return cima == null;
    }
}