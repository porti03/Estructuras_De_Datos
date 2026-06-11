package ar.edu.uns.cs.ed.tdas.tdagrafo;

import java.security.InvalidKeyException;
import java.security.KeyStore.Entry;
import java.util.Iterator;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyListException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidEdgeException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidVertexException;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Entrada;
import ar.edu.uns.cs.ed.tdas.tdamapeo.MapHashAbierto;

public class GrafoD<V,E> implements GraphD<V,E> {
    PositionList<Vertex<V>> ListaVertices;
    PositionList<Edge<E>> ListaArcos;

    public GrafoD(){
        this.ListaVertices= new Lista<>();
        this.ListaArcos= new Lista<>();
    }

    @Override
    public Iterable<Vertex<V>> vertices() {
        PositionList<Vertex<V>> copiaVertices= new Lista<>();
        for(Vertex<V> v: this.ListaVertices){
            copiaVertices.addLast(v);
        }
    return copiaVertices;
    }

    @Override
    public Iterable<Edge<E>> edges() {
        PositionList<Edge<E>> copiaArcos= new Lista<>();
        for(Edge<E> a: this.ListaArcos){
            copiaArcos.addLast(a);
        }
    return copiaArcos;
    }

    @Override
    public Iterable<Edge<E>> incidentEdges(Vertex v) {
       PositionList<Edge<E>> ArcosIncidentes= new Lista<>();
       VerticeD<V,E> vertice= checkVertex(v);
       for(Edge<E> entrante:vertice.getArcosEntrantes()){
            ArcosIncidentes.addLast(entrante);
       }
    return ArcosIncidentes;
    }

    @Override
    public Iterable<Edge<E>> succesorEdges(Vertex v) {
      VerticeD<V,E>vertice= checkVertex(v);
      PositionList<Edge<E>> adyacentes= new Lista<>();
      for(Edge<E> b: vertice.getArcosSalientes()){
            adyacentes.addLast(b);
      }
      return adyacentes;
    }

    @Override
    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) {
      VerticeD<V,E> vertice = checkVertex(v);
      ArcoD<E,V> arco=checkEdge(e);
      Vertex<V> opuesto=null;
      if(arco.getVerticeOrigen().equals(vertice)){
            opuesto=arco.getVerticeDestino();
      }else{
            if (arco.getVerticeDestino().equals(vertice)) {
                opuesto=arco.getVerticeOrigen();
            }
      }
      return opuesto;
    }

    @Override
    public Vertex<V>[] endvertices(Edge<E> e) {
       Vertex<V> [] arreglo= (Vertex<V>[]) new Object[2];
       ArcoD<E,V> arco= checkEdge(e);
       arreglo[0]=arco.getVerticeOrigen();
       arreglo[1]=arco.getVerticeDestino();
       return arreglo;
    }

    @Override
    public boolean areAdjacent(Vertex v, Vertex w) {
      Boolean sonAdyacente= false;
      VerticeD<V,E> verti1= checkVertex(v);
      VerticeD<V,E> verti2=checkVertex(w);
      Iterator<Edge<E>>incidentes1=this.incidentEdges(verti1).iterator();
      Iterator<Edge<E>> incidentes2= this.incidentEdges(verti2).iterator();
      while(incidentes1.hasNext() && incidentes2.hasNext() && !sonAdyacente){
            Edge<E> act1= incidentes1.next();
            Edge<E> act2= incidentes2.next();
            if(act1.equals(act2)){
                sonAdyacente=true;
            }
      }
    return sonAdyacente;
    }

    @Override
    public V replace(Vertex<V> v, V x) {
        V etiquetaAntigua=null;
        VerticeD<V,E> vertice= checkVertex(v);
        etiquetaAntigua= vertice.element();
        vertice.setElemento(x);
        return etiquetaAntigua;
    }

    @Override
    public E replace(Edge e, E x) {
       ArcoD<E,V> arco= checkEdge(e);
       E etiquetaAntigua=arco.element();
       arco.setElement(x);
       return etiquetaAntigua;
    }

    @Override
    public Vertex<V> insertVertex(V x) {
        VerticeD<V,E> verticeNuevo= new VerticeD<>(x);
        this.ListaVertices.addLast(verticeNuevo);
        verticeNuevo.setPosicion(this.ListaVertices.last());
        return verticeNuevo;
    }

    @Override
    public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) {
        VerticeD<V,E> v1= checkVertex(v);
        VerticeD<V,E> v2= checkVertex(w);
        ArcoD<E,V> arco= new ArcoD<>(e);
        arco.setVerticeOrigen(v1);
        arco.setVerticeDestino(v2);
        v1.getArcosSalientes().addLast(arco);
        v2.getArcosEntrantes().addLast(arco);
        this.ListaArcos.addLast(arco);
        arco.setPosition(this.ListaArcos.last());
        return arco;
    }

    @Override
    public V removeVertex(Vertex v) {
        V removido= null; 
        VerticeD<V,E> v1= checkVertex(v);
        removido= v1.element();
       for(Position<Edge<E>> saliente: v1.getArcosSalientes().positions()){
            VerticeD<V,E> opuesto= checkVertex(this.opposite(v1, saliente.element()));
            opuesto.getArcosEntrantes().remove(saliente);
            this.ListaArcos.remove(saliente);
       }

       for(Position<Edge<E>> entrante: v1.getArcosEntrantes().positions()){
            VerticeD<V,E> opuesto= checkVertex(this.opposite(v1, entrante.element()));
            opuesto.getArcosSalientes().remove(entrante);
            this.ListaArcos.remove(entrante);
       }
       Position<Vertex<V>> pos=buscoPosicionVertice(v1);
       this.ListaVertices.remove(pos);
        return removido;
    }

    private Position<Vertex<V>> buscoPosicionVertice(Vertex<V> v){
            Boolean esta= false;
            Iterator<Position<Vertex<V>>> it= this.ListaVertices.positions().iterator();
            Position<Vertex<V>> posi=null;
            while (it.hasNext() && !esta) {
               Position<Vertex<V>> act= it.next();
                if(act.element().equals(v)){
                    esta=true;
                    posi=act;
                }
            }
    return posi;
    }

    @Override
    public E removeEdge(Edge<E> e) {
      ArcoD<E,V> arco= checkEdge(e);
      VerticeD<V,E> entrante= checkVertex(arco.getVerticeDestino());
      VerticeD<V,E> saliente= checkVertex(arco.getVerticeOrigen());
        entrante.getArcosEntrantes().remove(arco.getPosicion());
        saliente.getArcosSalientes().remove(arco.getPosicion());
      this.ListaArcos.remove(arco.getPosicion());
      return arco.element();
    }

    private VerticeD<V,E> checkVertex(Vertex<V> v){
        VerticeD<V,E> vertice;
        Iterator<Vertex<V>> it= this.ListaVertices.iterator();
        boolean esta=true;
        while (!esta && it.hasNext()){
            Vertex<V> act=it.next();
            if(act.equals(v)){
                esta=true;
            }
        }
        if(!esta){
            throw new InvalidVertexException("Vertice no estar en el grafo");
        }
        if(v==null){
            throw new InvalidVertexException("Vertice nulo");
        }else{
            if(this.ListaVertices.isEmpty()){
                    throw new EmptyListException("No hay vertices");
            }else{
                    try{
                        vertice=(VerticeD<V,E>) v;
                    }catch(ClassCastException e){
                            throw new InvalidVertexException("Vertice no exitir en grafo");
                    }
            }
        }
         return vertice;
    }
   
    private ArcoD<E,V> checkEdge(Edge<E> e){
        ArcoD<E,V> arco;
        Boolean esta=false;
        Iterator<Edge<E>> it = this.ListaArcos.iterator();
        while (!esta && it.hasNext()) {
            Edge<E> act= it.next();
            if(act.equals(e)){
                esta=true;
            }
        }

        if(!esta){
            throw new InvalidEdgeException("el arco no esta en el grafo");
        }
        if(e==null){
            throw new InvalidEdgeException("Arco nulo");
        }else{
            if(this.ListaArcos.isEmpty()){
                throw new EmptyListException("No hay Arcos en el grafo");
            }else{
                try{
                    arco=(ArcoD<E,V>) e;
                }catch(ClassCastException a){
                    throw new InvalidEdgeException("No hay arcos en el grafo");
                }
            }
        }


        
    return arco;
    }

    // FINALLLLLLL 28 AGOSTO 2025 
    // ejercicio 1

    public PositionList<PositionList<Vertex<V>>> CaminosOrdenados(GrafoD<V,E> g, Vertex<V> v1, Vertex<V> v2) throws InvalidKeyException{
        MapHashAbierto<Vertex<V>,Boolean> vis= new MapHashAbierto<>();
        PositionList<PositionList<Vertex<V>>> caminosLista= new Lista<>();
        MapHashAbierto<PositionList<Vertex<V>>,Integer> caminosMapeo= new MapHashAbierto<>();
        PositionList<Vertex<V>> camino= new Lista<>();
        for(Vertex<V> v: g.vertices()){
            vis.put(v, false);
        }
        caminoDFS(g,vis,v1,v2,camino,caminosMapeo,caminosLista,0);
        ordenarListaDeCaminos(caminosLista,caminosMapeo);
    return caminosLista;
    }

    private void ordenarListaDeCaminos(PositionList<PositionList<Vertex<V>>> listaDeLista,MapHashAbierto<PositionList<Vertex<V>>,Integer> caminos){
        int mayor=-1;
        int menor=-1;
        Iterator<Entrada<PositionList<Vertex<V>>,Integer>> ite= caminos.entries().iterator();
        while (ite.hasNext()) {
            Entrada<PositionList<Vertex<V>>,Integer> e= ite.next();
            if (listaDeLista.isEmpty()) {
                listaDeLista.addLast(e.getKey());
                mayor=e.getValue();
                menor=e.getValue();
            }else{
                if(e.getValue()>mayor){
                    listaDeLista.addAfter(listaDeLista.last(),e.getKey());
                    mayor=e.getValue();
                }else{
                    if (e.getValue()<menor) {
                        listaDeLista.addBefore(listaDeLista.first(), e.getKey());
                        menor=e.getValue();
                    }else{
                        if (e.getValue()> menor) {
                            listaDeLista.addAfter(listaDeLista.first(), e.getKey());
                        }else{
                            if (e.getValue()<mayor) {
                                listaDeLista.addBefore(listaDeLista.last(), e.getKey());
                            }
                        }
                    }
                }
            }
        }
    }
    private void caminoDFS(GrafoD<V,E> g,MapHashAbierto<Vertex<V>,Boolean> vis,Vertex<V> v1,Vertex<V> v2,PositionList<Vertex<V>> caminoActual,MapHashAbierto<PositionList<Vertex<V>>,Integer> map,PositionList<PositionList<Vertex<V>>> listacam, Integer sumaActual ) throws InvalidKeyException{
    
        int sumaAct= sumaActual;    
        VerticeD<V,E> verti= checkVertex(v1);
            vis.put(verti, true);
            caminoActual.addLast(verti);
            if(caminoActual.last().element().equals(v2)){
                    PositionList<Vertex<V>> copia= new Lista<>();
                    for(Vertex<V> v: caminoActual){
                            copia.addLast(v);
                    }
                 map.put(copia, sumaAct);
                }else{
                        for(Edge<E> a: g.succesorEdges(verti)){
                            ArcoD<E,V> arco= checkEdge(a);
                            VerticeD<V,E> opuesto= checkVertex(g.opposite(verti, arco));
                            if(!vis.get(opuesto)){
                                sumaAct+=(Integer) arco.element();
                                caminoDFS(g, vis, opuesto, v2, caminoActual, map,listacam,sumaAct);
                            }
                            sumaAct-=(Integer)arco.element();
                        }
                    }
             vis.put(caminoActual.last().element(), false);
            caminoActual.remove(caminoActual.last());
            
    }
    
    // otro final 
    /*Dado un grafo dirigido <E, Integer> y un entero t, computar para cada nodo del grafo, 
    el camino con mas nodos dado que la suma de los pesos de las aristas sea menor que t. Retornar lo computado mediante un mapeo. */
    public MapHashAbierto<Vertex<V>,PositionList<Vertex<V>>> caminoConMasNodos(GrafoD<V,E> g,Integer t) throws InvalidKeyException{
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>, PositionList<Vertex<V>>> caminos= new MapHashAbierto<>();

        // inicializo vertices como no visitados 
        for(Vertex<V> v: g.ListaVertices){
            visitados.put(v, false);
        }
    // agrego al mapeo para cada vertice una lista vacia. 
    for(Vertex<V> vertice: g.ListaVertices){
        PositionList<Vertex<V>> camino=new Lista<>();
        caminos.put(vertice, camino);
    }

    for(Vertex<V> verti: g.ListaVertices){
          visitados.put(verti, true);
        for(Edge<E> arc: g.succesorEdges(verti)){
            PositionList<Vertex<V>> listaVerti= new Lista<>();
            listaVerti.addLast(verti);
            int suma=0;
            ArcoD<E,V> arco= checkEdge(arc);
            VerticeD<V,E> opuesto= checkVertex(g.opposite(verti, arco));
            suma+=(Integer)arco.element();
            recursivo(g,visitados,caminos,listaVerti,t,suma,verti,opuesto);
            suma-=(Integer)arco.element();
        }
        visitados.put(verti, false);
    }
    return caminos;
    }
    private void recursivo(GrafoD<V,E> g,MapHashAbierto<Vertex<V>,Boolean>vis,MapHashAbierto<Vertex<V>,PositionList<Vertex<V>>>caminos,PositionList<Vertex<V>> caminoAct, Integer tope, Integer suma,Vertex<V> inicial, Vertex<V> sig ) throws InvalidKeyException{
       int nuevaSuma= suma;
        VerticeD<V,E> v= checkVertex(sig);
       vis.put(v, true); 
       caminoAct.addLast(v);
       if (tope>suma) {
            if(caminoAct.size()>caminos.get(inicial).size()){
             PositionList<Vertex<V>> mejorCamino= new Lista<>();
                for(Vertex<V> vertice : caminoAct){
                    mejorCamino.addLast(vertice);
                }
             caminos.put(inicial, mejorCamino);
            }
       }
    for(Edge<E> arc: g.succesorEdges(v)){
         ArcoD<E,V> arco= checkEdge(arc);
        VerticeD<V,E> opuesto= checkVertex(g.opposite(v, arco));
            if(!vis.get(opuesto)){
                nuevaSuma+=(Integer)arco.element();
                recursivo(g, vis, caminos, caminoAct, tope, nuevaSuma, inicial,opuesto);
                nuevaSuma-=(Integer) arco.element();
             }
        }
         vis.put(v, false);
         caminoAct.remove(caminoAct.last());
          
       
    }

   // b) Explique la representacion de grafos con lista de adyacencias que se utiliza para resolver a).
    
   /*en este caso el Grafo tendra 2 positionList una que va a contener todos los Arcos del grafo, y otra
   PositionList que guarda todos los Vertices del grafo.  */
   
   // otro final 
   /* Dfs de grafo dirigido dnd tenes que devolver un mapeo de vertices 
   y float, con m(v) = suma de los pesos de los arcos emergentes,y los vertices del mapeo 
   son los q son alcanzables desde el vertice pasado por parametro. */
   public MapHashAbierto<Vertex<V>,Float> SumaArcosAlcanzables(GrafoD<V,E> g,Vertex<V> v) throws InvalidKeyException{
    MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
    MapHashAbierto<Vertex<V>,Float> res= new MapHashAbierto<>();
    DFSSuma(g,v,res,visitados);
    return res;
   }

   private void DFSSuma(GrafoD<V,E>g,Vertex<V> v, MapHashAbierto<Vertex<V>,Float> res,MapHashAbierto<Vertex<V>,Boolean>vis) throws InvalidKeyException{
    vis.put(v, true);
    res.put(v, 0.0f);
        VerticeD<V,E> vertice= checkVertex(v);
        for(Edge<E> a: vertice.getArcosSalientes()){
            ArcoD<E,V> arco= checkEdge(a);
            VerticeD<V,E> vecino= checkVertex(g.opposite(vertice, arco));
             res.put(vertice, res.get(vertice)+(Float)arco.element());
            if(!vis.get(vecino)){
                DFSSuma(g, vecino, res, vis);
            }
        }
   }

   // final 11/7/24 
   // punto 1 
   /*Ejercicio 1:  Usando las operaciones del TDA grafo visto en clase, escriba en Java un 
   método tal que, dado un grafo dirigido y un entero k, retorna verdadero si el grafo 
   posee un ciclo de longitud mayor a k y falso en caso contrario. 
   Si considera que necesita algún otro TDA de los vistos en la materia, 
   puede asumirlos como totalmente implementados. Si necesita alguna otra clase, 
   la tiene que implementar.*/

   public boolean cicloMayor(GrafoD<V,E> g,Integer k) throws InvalidKeyException{
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        PositionList<Vertex<V>> camino= new Lista<>();
        Boolean cumple= false;
        for(Vertex<V> v: g.ListaVertices){
            visitados.put(v, false);
        }
        for(Vertex<V> verti: g.ListaVertices){
            VerticeD<V,E> vertice= checkVertex(verti);
            visitados.put(vertice, true);
            camino.addLast(vertice);
            if(!cumple){
                for(Edge<E> a: vertice.getArcosSalientes()){
                ArcoD<E,V> arco= checkEdge(a);
                VerticeD<V,E> vecino= checkVertex(g.opposite(vertice, arco));
                    if(!visitados.get(vecino) && !cumple){
                    int suma= (Integer)arco.element();
                        cumple= DFSCiclo(g,visitados,camino,k,suma,vecino);
                     }
                }
                visitados.put(vertice, false);
             }

        }
        return cumple;
   }
   
   private boolean DFSCiclo(GrafoD<V,E>g, MapHashAbierto<Vertex<V>,Boolean>m,PositionList<Vertex<V>>actual,Integer k,Integer suma,Vertex<V> v) throws InvalidKeyException{
    Boolean cumple=false;
    int sumaActual=suma;
    VerticeD<V,E> vertice=checkVertex(v);
    m.put(vertice, true);
    actual.addLast(vertice);
    if(actual.first().element().equals(actual.last().element())){
        if (k<suma) {
            cumple=true;
        }
    }else{
        for(Edge<E> a:vertice.getArcosSalientes()){
            if (!cumple) {
                ArcoD<E,V> arco= checkEdge(a);
                VerticeD<V,E> vecino=checkVertex(g.opposite(vertice, arco));
                sumaActual+=(Integer)arco.element();
                cumple=DFSCiclo(g, m, actual, k, sumaActual, vecino);
                sumaActual-=(Integer) arco.element();
            }
                
        }
    }
    m.put(vertice, false);
    actual.remove(actual.last());
    return cumple;
   }
}
