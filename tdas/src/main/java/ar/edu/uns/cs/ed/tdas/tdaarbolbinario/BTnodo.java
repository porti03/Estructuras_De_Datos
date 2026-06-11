package ar.edu.uns.cs.ed.tdas.tdaarbolbinario;

import ar.edu.uns.cs.ed.tdas.Position;

public class BTnodo<E> implements Position<E> {
    E elemento;
    BTnodo Padre;
    BTnodo derecho;
    BTnodo izquierdo;
    public  BTnodo(E elem,BTnodo papa){
        this.elemento= elem;
        this.Padre=papa;
        this.derecho=null;
        this.izquierdo=null;
    }
    public E element(){
        return elemento;
    }

    public  BTnodo<E> getPadre(){
        return this.Padre;
    }

    public BTnodo<E> getHijoDerecho(){
        return this.derecho;
    }

    public BTnodo<E> getHijoIzquierdo(){
        return this.izquierdo;
    }

    public void setElement(E elemNuevo){
        this.elemento=elemNuevo;
    }

    public void setPadre(BTnodo<E> nuevoPapa){
        this.Padre=nuevoPapa;
    }

    public void setHijoDerecho(BTnodo<E> nuevoHD){
        this.derecho=nuevoHD;
    }

    public void setHijoIzquierdo(BTnodo<E> nuevoHI){
        this.izquierdo=nuevoHI;
    }

}
