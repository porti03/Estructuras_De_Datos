package ar.edu.uns.cs.ed.tdas.tdacola;
import java.util.Arrays;

import ar.edu.uns.cs.ed.tdas.excepciones.EmptyQueueException;

public class Cola<E> implements Queue<E> {
    private int size; 
    private E[] cola;
    public Cola() {
        size = 0;
        cola = (E[]) new Object[10];
    }
    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
    boolean vacia=false;
     if(size==0){
        vacia=true;
     }
     return vacia;
    }

    @Override
    public E front() {
        E frente=null;
       if(!this.isEmpty()){
         frente=cola[0]; 
       }else{
        throw new EmptyQueueException("La cola esta vacia");
       }    
       return frente;
    }

    @Override
    public void enqueue(E element) {
        if(element==null){
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }else{
            if(size<=cola.length-1){
                colaMasGrande();
                cola[size]=element;
                size++;
            }
        }
    }

    private void colaMasGrande(){
        size=size*4;
        E[]ColaNueva=(E[]) new Object[size];
        for(int i=0;i<cola.length;i++){
            ColaNueva[i]=cola[i];
        }
        cola=ColaNueva;
    }

    @Override
    public E dequeue() {
        if(this.isEmpty()){
            throw new EmptyQueueException("La cola esta vacia");
        }
        E eliminar=cola[0];
        cola[0]=null;
        size--;
        acomodarCola();
        return eliminar;
    }

    private void acomodarCola(){
        for(int i=0;i<size-1;i++){
            cola[i]=cola[i+1];
        }
        cola[size-1]=null;
    }
    
}
