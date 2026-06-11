package ar.edu.uns.cs.ed.tdas.tdagrafo;

import ar.edu.uns.cs.ed.tdas.Position;

public class ArcoD<E,V> implements Edge<E> {
    E elemento; 
    Position<Edge<E>> posicion; 
    Vertex<V> VerticeSalida;
    Vertex<V> VerticeEntrante;

    public ArcoD(Vertex<V> origen, Vertex<V> destino, E etiqueta){
            this.elemento=etiqueta;
            this.VerticeEntrante=destino;
            this.VerticeSalida=origen;
    }

    public ArcoD(E etiqueta){
        this.elemento=etiqueta;
        this.VerticeSalida=null;
        this.VerticeEntrante=null;
    }

    @Override
    public E element() {
        return this.elemento;
    }

    public Position<Edge<E>> getPosicion(){
        return this.posicion;
    }

    public Vertex<V> getVerticeOrigen(){
       return  this.VerticeSalida;
    }

    public Vertex<V> getVerticeDestino(){
        return this.VerticeEntrante;
    }
    
    public void setElement(E eti){
        this.elemento= eti;
    }

    public void setPosition(Position<Edge<E>> pos){
        this.posicion=pos;
    }

    public void setVerticeOrigen(Vertex<V> nuevoOrigen){
            this.VerticeSalida=nuevoOrigen;
    }

    public void setVerticeDestino(Vertex<V> nuevoDestino){
        this.VerticeEntrante=nuevoDestino;
    }
}
