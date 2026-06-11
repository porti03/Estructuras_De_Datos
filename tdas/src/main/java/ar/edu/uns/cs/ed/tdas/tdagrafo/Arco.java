package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;

public class Arco<E,V> implements Edge<E> {
    private E elem;
    private Vertex<V> ad1;
    private Vertex<V> ad2;
    private Position<Edge<E>> pos;
    public Arco(E etiqueta){
        this.elem=etiqueta;
        this.ad1=null;
        this.ad2=null;
    }

    public Arco(E etiqueta, Vertex<V> adyacente1, Vertex<V> adyacente2){
        this.elem=etiqueta;
        this.ad1=adyacente1;
        this.ad2=adyacente2;
    }

    @Override
    public E element() {
        return this.elem;
    }

    public Vertex<V> getAdyacenteUno(){
        return this.ad1;
    }

    public Vertex<V> getAdyacenteDos(){
     return this.ad2;
    }

    public Position<Edge<E>> getPosition(){
        return this.pos;
    }
    public void setElement(E elemnew){
        this.elem=elemnew;
    }

    public void setAdyacente1(Vertex<V> adyacenteNuevo){
        this.ad1=adyacenteNuevo;
    }

    public void setAdyacente2(Vertex<V> adyacenteNuevo){
        this.ad2=adyacenteNuevo;
    }

    public void setPosition(Position<Edge<E>> pos){
        this.pos=pos;
    }
    
}
