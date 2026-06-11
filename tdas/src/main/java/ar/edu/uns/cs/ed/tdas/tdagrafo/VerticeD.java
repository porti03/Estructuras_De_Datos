package ar.edu.uns.cs.ed.tdas.tdagrafo;
import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;

public class VerticeD<V,E> implements Vertex<V> {
    V elemento;
    PositionList<Edge<E>> listaArcosEntrantes;
    PositionList<Edge<E>> listaArcosSalientes;
    Position<Vertex<V>> posicion;

    public VerticeD(V etiqueta){
        this.elemento=etiqueta;
        this.listaArcosEntrantes=new Lista<>();
        this.listaArcosSalientes= new Lista<>();
    }
   
    public V element() {
       return this.elemento;
    }

    public PositionList<Edge<E>> getArcosEntrantes(){
        return this.listaArcosEntrantes;
    }

    public PositionList<Edge<E>> getArcosSalientes(){
        return this.listaArcosSalientes;
    }

    public Position<Vertex<V>> getPosicion(){
        return this.posicion;
    }

    public void setElemento(V nuevo){
        this.elemento=nuevo;
    }

    public void setPosicion(Position<Vertex<V>> nueva){
        this.posicion=nueva;
    }

    public void setListaArcoEntrantes(PositionList<Edge<E>> nuevaLista){
        this.listaArcosEntrantes=nuevaLista;
    }

    public void setListaArcoSalientes(PositionList<Edge<E>> nuevaLista){
        this.listaArcosSalientes=nuevaLista;
    }
    
}
