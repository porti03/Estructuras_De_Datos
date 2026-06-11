package ar.edu.uns.cs.ed.tdas.tdagrafo;
import java.security.InvalidKeyException;
import java.security.KeyStore.Entry;
import java.util.Iterator;
import java.util.function.BiFunction;

import javax.xml.crypto.dsig.spec.HMACParameterSpec;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidEdgeException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidPositionException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidVertexException;
import ar.edu.uns.cs.ed.tdas.tdacola.Cola;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Entrada;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Map;
import ar.edu.uns.cs.ed.tdas.tdamapeo.MapHashAbierto;

public class GrafoNoDirigido<V,E> implements Graph<V,E> {
    private PositionList<Edge<E>> listaArcos;
    private PositionList<Vertex<V>> listaVertices;


    public GrafoNoDirigido(){
        this.listaArcos=    new Lista<>();
        this.listaVertices= new Lista<>();
    }

    @Override
    public Iterable<Vertex<V>> vertices() {
       PositionList<Vertex<V>> iterableVertices= new Lista<>();
       for(Vertex<V> vertice: this.listaVertices){
            iterableVertices.addLast(vertice);
       }
       return iterableVertices;
    }

    @Override
    public Iterable<Edge<E>> edges() {
      PositionList<Edge<E>> iterableArcos= new Lista<>();
      for(Edge<E> arco: this.listaArcos){
            iterableArcos.addLast(arco);
      }
    return iterableArcos;
    }

    @Override
    public Iterable<Edge<E>> incidentEdges(Vertex<V> v) {
         PositionList<Edge<E>> iterableIncidentes= new Lista<>();
         Vertice<V,E> vertice= checkVertex(v);
         for(Edge<E> incidente:vertice.getAdyacencia()){
            iterableIncidentes.addLast(incidente);
         }
    return iterableIncidentes;
    }

    @Override
    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) {
       Vertice<V,E> verti= checkVertex(v);
       Arco<E,V> arco= checkEdge(e);
        Vertice<V,E> opuesto=null;
        if(arco.getAdyacenteUno().equals(verti)){
            Vertice<V,E> ad=checkVertex(arco.getAdyacenteDos());
            opuesto=ad;
        }else{
            if(arco.getAdyacenteDos().equals(verti)){
                Vertice<V,E> ad= checkVertex(arco.getAdyacenteUno());
                opuesto=ad;
            }else{
                throw new InvalidPositionException("el arco no esta conectado a este vertice");
            }
        }
    return opuesto;
    }

    @Override
    public Vertex<V>[] endvertices(Edge<E> e) {
       Vertex<V> [] arr= (Vertex<V>[]) new Object[2];
       Arco<E,V> arco= checkEdge(e);
    arr[0]=arco.getAdyacenteUno();
     arr[1]=arco.getAdyacenteDos();
       
    return arr;
    }

    @Override
    public boolean areAdjacent(Vertex<V> v, Vertex<V> w) {
        boolean cumple=false;
        Vertice<V,E> v1= checkVertex(v);
        Vertice<V,E> v2= checkVertex(w);
        Iterator<Edge<E>> ite1= v1.getAdyacencia().iterator();
        Iterator<Edge<E>> ite2= v2.getAdyacencia().iterator();
        while(ite1.hasNext() && !cumple){
                Edge<E> act=ite1.next();
                while (ite2.hasNext() && !cumple) {
                    Edge<E> act2=ite2.next();
                    if(act.element().equals(act2.element())){
                        cumple=true;
                    }
                }
        }
    return cumple;
    }

    @Override
    public V replace(Vertex<V> v, V x) {
       Vertice<V,E> verti= checkVertex(v);
       V ant=null;
       boolean encontre= estaEnELGrafo(verti);
       if(encontre){
            ant=verti.element();
            verti.setElement(x);
       }
    return ant;
    }

    private boolean estaEnELGrafo(Vertice<V,E> v){
        boolean esta=false;
        Iterator<Vertex<V>> ite= this.listaVertices.iterator();
        while(ite.hasNext() && !esta){
            Vertex<V> act= ite.next();
            if(act.element().equals(v.element())){
                esta=true;
            }
        }
    return true;
    }

    @Override
    public E replace(Edge<E> e, E x) {
        Arco<E,V> arco=checkEdge(e);
        Boolean esta= estaEnELGrafo(arco);
        E ant=null;
        if(esta){
            ant=arco.element();
            arco.setElement(x);
        }
    return ant;
    }

    private boolean estaEnELGrafo(Edge<E> a){
        boolean cumple=false;
        Iterator<Edge<E>> it= this.listaArcos.iterator();
        while(it.hasNext() && !cumple){
            Edge<E> act= it.next();
            if(act.equals(a)){
                cumple=true;
            }
        }
    return cumple;
    }

    @Override
    public Vertex<V> insertVertex(V x) {
        Vertice<V, E> vertice = new Vertice<>(x);
        listaVertices.addLast(vertice);
        vertice.setPosition(listaVertices.last());
        return vertice;
    }

    @Override
    public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) {
        Vertice<V,E> v1= checkVertex(v);
        Vertice<V,E> v2= checkVertex(w);
        Arco<E,V> arco= new Arco<E,V>(e);
        arco.setAdyacente1(v1);
        arco.setAdyacente2(v2);
        this.listaArcos.addLast(arco);
        arco.setPosition(this.listaArcos.last());
    return arco;
    }

    @Override
    public V removeVertex(Vertex<V> v) {
       V removido= null;
       Vertice<V,E> verti= checkVertex(v);
       removido= verti.element();
       // veo si el vertice esta en el grafo
       boolean esta= estaEnELGrafo(verti);
       if(!esta){
        throw new InvalidVertexException("no esta en el grafo");
       }

       PositionList<Position<Edge<E>>> copiaAd= new Lista<>();
       for(Position<Edge<E>> e: verti.listaAdyacencia.positions()){
            copiaAd.addLast(e);
       } 

       for(Position<Edge<E>> a: copiaAd){
            Arco<E,V> arco= checkEdge(a.element());
            Vertice<V,E> opuesto= checkVertex(this.opposite(verti, arco));
            opuesto.listaAdyacencia.remove(a);
            verti.listaAdyacencia.remove(a);
            this.listaArcos.remove(arco.getPosition());
       }
       this.listaVertices.remove(verti.gePosition());
       return removido;
    }

    @Override
    public E removeEdge(Edge<E> e) {
       Arco<E,V> arco= checkEdge(e);
       Boolean esta= estaEnELGrafo(arco);
       if(!esta){
            throw new InvalidEdgeException("el arco no esta en el grafo");
       }
       Vertice<V,E> v1= checkVertex(arco.getAdyacenteUno());
       Vertice<V,E> v2= checkVertex(arco.getAdyacenteDos());
       v1.getAdyacencia().remove(arco.getPosition());
       v2.getAdyacencia().remove(arco.getPosition());
       this.listaArcos.remove(arco.getPosition());
    
       return arco.element();
    }
    
    private Vertice<V,E> checkVertex(Vertex<V> v){
        Vertice<V,E> nuevo_Verti= null;

        if(this.listaVertices.size()==0){
             throw new InvalidPositionException("No hay vertices en el grafo");
        }
        if(v==null){
            throw new InvalidPositionException("referencia de V nula");
        }

        if(v.element()==null){
             throw new InvalidPositionException("Contenido nulo de V");
        }

        try{
            nuevo_Verti= (Vertice<V,E>) v;
        }catch(ClassCastException e){
            throw new InvalidPositionException("posicioin nula, entre en el catch");
        }
    return nuevo_Verti;
    }

      private Arco<E,V> checkEdge(Edge<E> ed){
        Arco<E,V> nuevo_Arco=null;

        if(this.listaArcos.size()==0){
             throw new InvalidPositionException("No hay Arcos en el grafo");
        }
        if(ed==null){
            throw new InvalidPositionException("referencia de ed nula");
        }

        if(ed.element()==null){
             throw new InvalidPositionException("Contenido nulo de ed");
        }

        try{
            nuevo_Arco= (Arco<E,V>) ed;
        }catch(ClassCastException e){
            throw new InvalidPositionException("posicioin nula, entre en el catch");
        }
    return nuevo_Arco;
    }


    // ejercicio 3
    /* Dado un grafo no dirigido g, escriba un método que determine si g es conexo. Resuelva este ejercicio
    implementando un recorrido depth-first-search (DFS). */

    public Boolean EsConexo(GrafoNoDirigido<V,E> g) throws InvalidKeyException{
        Map<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        Iterator<ar.edu.uns.cs.ed.tdas.Entry<Vertex<V>,Boolean>> iteMap= visitados.entries().iterator();
        Iterator<Vertex<V>> iteVertex= g.listaVertices.iterator();
        boolean todosVisitados=true;

         for(Vertex<V> vertice: g.listaVertices ){
                visitados.put(vertice, false);
         }

     
         if(!iteVertex.hasNext()){
            todosVisitados=true;
         }else{
            Vertex<V> act= iteVertex.next();
            DFSConexo(visitados, g, act);
         }
      
        while(iteMap.hasNext() && todosVisitados){
                Entrada<Vertex<V>,Boolean> act =(Entrada<Vertex<V>,Boolean>) iteMap.next();
                if(act.getValue()==false){
                    todosVisitados=false;
                }
        }
    return todosVisitados;
    }

    private void DFSConexo(Map<Vertex<V>,Boolean> m, GrafoNoDirigido<V,E> g,Vertex<V> v) throws InvalidKeyException{
            m.put(v, true);
            Vertice<V,E> vertice= checkVertex(v);
            for(Edge<E> a: vertice.getAdyacencia()){
                    Arco<E,V> arco= checkEdge(a);
                    if(!m.get(g.opposite(vertice, arco))){
                         DFSConexo(m, g, g.opposite(vertice, arco));    
                     }   
            }
    }


    // ejercicio 4 
    /* Dado un grafo conexo no dirigido g y dos vértices v1 y v2 (pertenecientes al grafo), escriba un método
    que determine la longitud del camino más corto entre v1 y v2. Resuelva este ejercicio implementando un recorrido
    primero en anchura (Breadth-First Search - BFS).*/

    public int CaminoMasCorto(GrafoNoDirigido<V,E> g, Vertex<V> v1,Vertex<V> v2) throws InvalidKeyException{
        Vertice<V,E> verti1= checkVertex(v1);
        Vertice<V,E> verti2= checkVertex(v2);
        Cola<Vertex<V>> cola= new Cola<>();
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>,Integer> distancia= new MapHashAbierto<>();
        int dis=0;
        boolean salir=false;
       marcarNoVisitados(visitados, g);
       visitados.put(verti1, true);
       distancia.put(verti1, 0);
       cola.enqueue(verti1);

       while(!cola.isEmpty() && !salir){
            Vertice<V,E> actual= checkVertex(cola.dequeue());
            if(verti2.equals(actual)){
                    dis= distancia.get(verti2);
                    salir=true;
            }
            if(!salir){
                    for(Edge<E> a: actual.listaAdyacencia){
                            Vertice<V,E> opuesto=checkVertex (g.opposite(actual, a));
                            if(!visitados.get(opuesto)){
                                    visitados.put(opuesto, true);
                                    cola.enqueue(opuesto);
                                    distancia.put(opuesto, distancia.get(actual)+1);
                            }
                    }
            }
       }

      
    return dis;
    }

  private void marcarNoVisitados(MapHashAbierto<Vertex<V>,Boolean> m, GrafoNoDirigido<V,E> g) throws InvalidKeyException{
        for(Vertex<V> vertice: g.listaVertices){
            m.put(vertice, false);
        }
  }


  // ejercicio 5

  /*: Dado un grafo G y dos vértices v1 y v2, escriba un método que determine si existe un camino entre v1 y
        v2. El método debe imprimir el camino. */
  
    public PositionList<Vertex<V>> caminoEntre(Vertex<V> inicio , Vertex<V> fin, GrafoNoDirigido<V,E> g) throws InvalidKeyException{
        PositionList<Vertex<V>> camino= new Lista<>();
        MapHashAbierto<Vertex<V> ,Boolean> visitados= new MapHashAbierto<>();
        marcarNoVisitados(visitados, g);
        CaminoDFS(g,camino,visitados,inicio,fin);
        return camino;
    }

    private void CaminoDFS(GrafoNoDirigido<V,E> g, PositionList<Vertex<V>> lista, MapHashAbierto<Vertex<V>,Boolean> m, Vertex<V> v1,Vertex<V> v2) throws InvalidKeyException{
        m.put(v1, true);
        lista.addLast(v1);
        Vertice<V,E> verti= checkVertex(v1);
        for(Edge<E> a: verti.listaAdyacencia){
                Vertice<V,E> opuesto= checkVertex(g.opposite(verti, a));
                if(!m.get(opuesto)){
                    CaminoDFS(g, lista, null, opuesto, v2);
                }
        }

          if(!lista.last().equals(v2)){
                    m.put(lista.last().element(), false);
                    lista.remove(lista.last());
                }

    }


    // ejercicio 6 
    /*  Dado un grafo G pesado con arcos conteniendo números reales y dos vértices v1 y v2, escriba un método
    que encuentre el camino de costo mínimo entre v1 y v2. El método debe imprimir el camino y el costo del mismo.*/

    public MapHashAbierto<PositionList<Vertex<V>>,Float> caminoMenosCostoso(GrafoNoDirigido<V,E> g,Vertex<V> inicio, Vertex<V> fin) throws InvalidKeyException{
      MapHashAbierto<PositionList<Vertex<V>>,Float> caminos= new MapHashAbierto<>();
        MapHashAbierto<PositionList<Vertex<V>>,Float> caminoPiola= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        PositionList<Vertex<V>> lista= new Lista<>();
        float menosCosto=-1;
        Iterator<Float> it= caminos.values().iterator();
        Boolean salir=false;
        Iterator<Entrada<PositionList<Vertex<V>>,Float>> entries= caminos.entries().iterator();
        PositionList<Vertex<V>> camino= new Lista<>();
        for(Vertex<V> verti: g.listaVertices){
            visitados.put(verti, false);
        }
        CaminoDFS(g,visitados,caminos,inicio,fin,0,lista); 
        while (it.hasNext()){
            float act= it.next();
            if(act<menosCosto){
                menosCosto=act;
            }
        }
        while(entries.hasNext() && !salir){
            Entrada<PositionList<Vertex<V>>,Float> actual= entries.next();
            if(actual.getValue()==menosCosto){
                camino=actual.getKey();
                salir=true;
            }
        }
        caminoPiola.put(camino, menosCosto);
        return caminoPiola;
    }

    private void CaminoDFS(GrafoNoDirigido<V,E> graf,MapHashAbierto<Vertex<V>,Boolean> vis, 
     MapHashAbierto<PositionList<Vertex<V>>, Float> camino,Vertex<V> in,Vertex<V> end,float actual,PositionList<Vertex<V>> lista) throws InvalidKeyException{
       float suma= actual;
        vis.put(in, true);
        lista.addLast(in);
        Vertice<V,E> inicio= checkVertex(in);
        for(Edge<E> a: inicio.listaAdyacencia){
            Arco<E,V> arco= checkEdge(a);
            Vertice<V,E> opuestoVertice= checkVertex(graf.opposite(inicio, arco)); 
           if(!vis.get(opuestoVertice)){
                if(!lista.last().element().equals(end)){
                    suma+=(float)arco.element();
                    CaminoDFS(graf, vis, camino, opuestoVertice, end,suma,lista);
                    suma-=(float)arco.element(); 
                     lista.remove(lista.last()); 
                  
                }else{
                    camino.put(lista, suma);
                    vis.put(inicio, false);
                }
           }else{
                if(lista.last().element().equals(end)){
                    camino.put(lista, suma);
                    vis.put(inicio, false);
                }
           }
        }
       
        
     }

    public MapHashAbierto<Integer,Integer> ParteConexas(GrafoNoDirigido<V,E> g) throws InvalidKeyException{
        MapHashAbierto<Integer,Integer> resultado= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>,Boolean> visi= new MapHashAbierto<>();
        int componenteConexa=0;
        for(Vertex<V> v: g.listaVertices){
            visi.put(v, false);
        }
        for(Vertex<V> v: g.listaVertices){
            ConexaDFS(g,v,componenteConexa,0,visi,resultado);
            componenteConexa++;
        }
     return resultado;
    }

    private void ConexaDFS(GrafoNoDirigido<V,E> g,Vertex<V> v, Integer componente,Integer suma ,MapHashAbierto<Vertex<V>,Boolean> vis, MapHashAbierto<Integer,Integer> r) throws InvalidKeyException{
        Vertice<V,E> vertice= checkVertex(v);
        int sumaAristas=suma;
        vis.put(vertice, true);
        r.put(componente, suma);
        for(Edge<E> e: vertice.listaAdyacencia){
                Arco<E,V> arco= checkEdge(e);
                Vertice<V,E> opuesto= checkVertex(g.opposite(vertice, arco));
                if(!vis.get(opuesto)){
                    sumaAristas+=(Integer)arco.element();
                    ConexaDFS(g, vertice, componente, sumaAristas, vis, r);
                }
        }
    
    }

    public MapHashAbierto<Vertex<V>,Vertex<V>> masLejano(GrafoNoDirigido<V,E> g) throws InvalidKeyException{
        MapHashAbierto<Vertex<V>,Vertex<V>> resultado= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        MapHashAbierto<Vertex<V>,Integer> distancias= new MapHashAbierto<>();
       
        for(Vertex<V> v: g.listaVertices){
            distancias.put(v, 0);
             resultado.put(v, v);
            visitados.put(v, false);
        }

        for(Vertex<V> verti: g.listaVertices){
            Vertice<V,E> v= checkVertex(verti);
            visitados.put(v, true);
            for(Edge<E> a: v.listaAdyacencia){
                Arco<E,V> arco= checkEdge(a);
                Vertice<V,E> opuesto= checkVertex(g.opposite(v, arco));
                if (!visitados.get(opuesto)) {
                    DFSMasLejano(g, visitados, resultado,distancias, 1, v, opuesto);
                }
            }
        }
        
    return resultado;
    }

    private void DFSMasLejano(GrafoNoDirigido<V,E> g, MapHashAbierto<Vertex<V>,Boolean> vis, MapHashAbierto<Vertex<V>,Vertex<V>> res, MapHashAbierto<Vertex<V>,Integer> distancias,Integer distancia, Vertex<V> origen,Vertex<V> destino) throws InvalidKeyException{
       int sumaArcos= distancia;
        vis.put(destino, true);
        Vertice<V,E> sig= checkVertex(destino);
        if(distancia>distancias.get(origen)){
                distancias.put(origen, distancia);
                res.put(origen, destino);
        }
        for(Edge<E> a:sig.listaAdyacencia){
                Arco<E,V> arco= checkEdge(a);
                Vertice<V,E> opuesto= checkVertex(g.opposite(sig, arco));
                if(!vis.get(opuesto)){
                    sumaArcos++;
                    DFSMasLejano(g, vis, res, distancias, sumaArcos, origen, opuesto);
                 sumaArcos--;
                }
                
        }
        vis.put(destino, false);
    }

    // Final EDD 05/03
    /* Dado un Grafo no Dirigido donde los vertices son Strings y el peso de los Arcos Enteros, donde cada vertice representa a una persona.
   Si dos vertices estan unidos, significan que son amigos, donde el peso del arco es la fuerza de amistad, siendo 1 poca fuerza y 10 mucha fuerza.
   a) Dar un metodo que devuelva la persona que mas amigos tiene.*/
   public Vertex<V> masAmigos(GrafoNoDirigido<V,E> g) throws InvalidKeyException{
       Vertex<V> amiguero=null;
       int maximo=0;
       for(Vertex<V> v: g.listaVertices){
            Vertice<V,E> vertice=checkVertex(v);
            int maxArcos=0;
            for(Edge<E> a: vertice.getAdyacencia()){
                maxArcos++;
            }
        if (maxArcos>maximo) {
            maximo=maxArcos;
            amiguero=vertice;
        }
       }
       return amiguero;
   }

  // b) Dar un metodo que devuelva la persona que mas fuerza de amistad tenga.

   public Vertex<V> masFuerzaAmistad(GrafoNoDirigido<V,E> g){
    Vertex<V> forzudo=null;
    int maximaFuerza=0;
    for(Vertex<V> verti: g.listaVertices){
        Vertice<V,E> vertice=checkVertex(verti);
        int sumaArcos=0;
        for(Edge<E> a: vertice.getAdyacencia()){
            Arco<E,V> arco= checkEdge(a);
            sumaArcos+=(Integer)arco.element();
        }
        if (sumaArcos>maximaFuerza) {
            maximaFuerza=sumaArcos;
            forzudo=vertice;
        }
    }    
    return forzudo;
   }
   //c) Dar un metodo que devuelva si existen un camino entre dos personas (representadas por sus vertices). */
    public boolean existeCamino(GrafoNoDirigido<V,E> g,Vertex<V> v, Vertex<V> u) throws InvalidKeyException{
        MapHashAbierto<Vertex<V>,Boolean> visitados= new MapHashAbierto<>();
        PositionList<Vertex<V>> camino= new Lista<>();
        int caminos=0;
        for(Vertex<V> w: g.listaVertices){
            visitados.put(w, false);
        }
        caminos=DFSCaminoEntrePersonas(g,camino,visitados,v,u,0);
        return caminos==1;
    }
    private Integer DFSCaminoEntrePersonas(GrafoNoDirigido<V,E> g,PositionList<Vertex<V>>camino, MapHashAbierto<Vertex<V>,Boolean> map, Vertex<V> origen, Vertex<V> destino,Integer numeroCaminos) throws InvalidKeyException{
        int cantCaminos=numeroCaminos;
        Vertice<V,E> actual= checkVertex(origen);
        map.put(actual, true);
        camino.addLast(actual);
        if (camino.last().element().equals(destino)) {
            cantCaminos++;
        }else{
            for(Edge<E> a: actual.getAdyacencia()){
                Arco<E,V> arco= checkEdge(a);
                Vertice<V,E> opuesto= checkVertex(g.opposite(actual, arco));
                if(!map.get(opuesto)){
                   cantCaminos= DFSCaminoEntrePersonas(g, camino, map, opuesto, destino,cantCaminos);
                }
            }
        }
         map.put(actual, false);
        camino.remove(camino.last());
       
    return cantCaminos;
    }
} 
  
