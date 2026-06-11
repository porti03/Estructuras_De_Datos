package ar.edu.uns.cs.ed.tdas.tdalista;

import ar.edu.uns.cs.ed.tdas.Position;

public class DNodo<E>implements Position<E> {
    private E element;
    private DNodo<E> anterior;
    private DNodo<E> siguiente;
   
    public DNodo(E element) {
        this.element = element;
        anterior=null;
        siguiente=null;
    }


    @Override
    public E element() {
     return element;  
    }
    public DNodo<E> getAnterior() {
        return anterior;
    }

    public DNodo<E> getSiguiente() {
        return siguiente;
    }

    public void setElement(E element) {
        this.element = element;
    }
    public void setAnterior(DNodo<E> anterior) {
        this.anterior = anterior;
    }
    public void setSiguiente(DNodo<E> siguiente) {
        this.siguiente = siguiente;
    }
}
