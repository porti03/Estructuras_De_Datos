package ar.edu.uns.cs.ed.tdas.tdaarbol;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;

public class Tnodo<E> implements Position<E>{
    E elemento;
    Tnodo padre;
    PositionList<Tnodo<E>> hijos;

    public Tnodo(E etiqueta){
        this.elemento=etiqueta;
        this.padre=null;
        this.hijos= new Lista<>();
    }

    public Tnodo(E etiqueta, Tnodo<E> padre){
        this.elemento=etiqueta;
        this.padre=padre;
        this.hijos=new Lista<>();
    }

    @Override
    public E element() {
       return this.elemento;
    }

    public Tnodo<E> getPadre(){
        return this.padre;
    }

    public PositionList<Tnodo<E>> getHijos(){
        return this.hijos;
    }

    public void setElement(E etiquetaNueva){
        this.elemento=etiquetaNueva;
    }

    public void setPadre(Tnodo<E> nuevoPadre){
        this.padre=nuevoPadre;
    }

    public void setHijos(PositionList<Tnodo<E>> hijosNuevos){
        this.hijos=hijosNuevos;
    }
    
}
