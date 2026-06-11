package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;

public class Vertice<V,E> implements Vertex<V> {
    V etiqueta;
    PositionList<Edge<E>> listaAdyacencia;
    Position<Vertex<V>> posicion;
    public Vertice(V eti){
        this.etiqueta=eti;
        this.listaAdyacencia=new Lista<>();
        
    }

    @Override
    public V element() {
       return this.etiqueta;
    }

    public PositionList<Edge<E>> getAdyacencia(){
        return this.listaAdyacencia;
    }

    public Position<Vertex<V>> gePosition(){
        return this.posicion;
    }

    public void setElement(V nueva){
        this.etiqueta=nueva;
    }

    public void setAdyacencia(PositionList<Edge<E>> nuevaAdyacencia){
            this.listaAdyacencia=nuevaAdyacencia;

    }

    public void setPosition(Position<Vertex<V>> pos){
        this.posicion=pos;
    }

    
}
