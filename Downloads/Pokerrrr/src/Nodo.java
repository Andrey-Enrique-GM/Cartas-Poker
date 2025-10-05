
// @author Andrey

public class Nodo {
    
    public Carta valor;
    public Nodo siguiente;
    
    public Nodo(Carta v, Nodo sig) {
        this.valor = v;
        this.siguiente = sig;
    }
    
    public Nodo(Carta v){
        this.valor = v;
        this.siguiente = null;
    }

    /**
     * @return the valor
     */
    public Carta getValor() {
        return valor;
    }

    /**
     * @param valor the valor to set
     */
    public void setValor(Carta valor) {
        this.valor = valor;
    }

    /**
     * @return the siguiente
     */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /**
     * @param siguiente the siguiente to set
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
    
    

    
}
