package ar.edu.uns.cs.ed.tdas.tdaarbol;

import java.security.InvalidKeyException;
import java.util.Iterator;
import java.util.Map;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.BoundaryViolationException;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyTreeException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidOperationException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidPositionException;
import ar.edu.uns.cs.ed.tdas.tdagrafo.Vertex;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;
import ar.edu.uns.cs.ed.tdas.tdamapeo.MapHashAbierto;
import ar.edu.uns.cs.ed.tdas.tdamapeo.*;

public class ArbolGeneral<E> implements Tree<E> {
    Tnodo<E> raiz;
    int cantElementos;

    public ArbolGeneral(){
        raiz=null;
        cantElementos=0;
        raiz.setPadre(null);
    }

    @Override
    public int size() {
       return this.cantElementos;
    }

    @Override
    public boolean isEmpty() {
        return this.size()>0;
    }

    @Override
    public Iterator<E> iterator() {
        PositionList<E> iterable= new Lista<>();
      if(!this.isEmpty()){
            preorden(raiz,iterable);
      }
    return iterable.iterator();
    }

    private void preorden(Tnodo<E> nodo, PositionList<E> lista){
        lista.addLast(nodo.elemento);
        for(Tnodo<E> hijo:nodo.getHijos()){
            preorden(hijo, lista);
        }
    }

    @Override
    public Iterable<Position<E>> positions() {
       PositionList<Position<E>> iterable= new Lista<>();
       if(!this.isEmpty()){
            preordenPositions(raiz, iterable);
       }
       return iterable;
    }

    private void  preordenPositions(Tnodo<E> nodo, PositionList<Position<E>> lp){
            lp.addLast(nodo);
            for(Tnodo<E> hijo: nodo.getHijos()){
                preordenPositions(hijo, lp);
            }
    }

    @Override
    public E replace(Position<E> v, E e) {
       Tnodo<E> nodoV= checkPosition(v);
       E retorno=nodoV.element();
       nodoV.setElement(e);
    return retorno;
    }

    private Tnodo<E> checkPosition(Position<E> pos){
        Tnodo<E> nodoP=null;
        if(pos==null){
            throw new InvalidPositionException("Posicion invalida en checkPosition arbol");
        }
        if(this.isEmpty()){
            throw new InvalidPositionException("Arbol vacio");
        }
        try{
            nodoP=(Tnodo<E>) pos;
        }catch(ClassCastException e){
            throw new InvalidPositionException("Posicion Invalid");
        }
    return nodoP;
    }


    @Override
    public Position<E> root() {
        Tnodo<E> root=null;
        if(!this.isEmpty()){
            root=this.raiz;
        }
        return root;
    }

    @Override
    public Position<E> parent(Position<E> v) {
        Tnodo<E> nodoV= checkPosition(v);
        Tnodo<E> papa=null;
        if(nodoV.equals(this.raiz)){
            throw new BoundaryViolationException("posicion pasada es la raiz del nodo");
        }else{
            papa=nodoV.getPadre();
        }
        return papa;
    }

    @Override
    public Iterable<Position<E>> children(Position<E> v) {
       PositionList<Position<E>> hijos=new Lista();
        Tnodo<E> nodoV= checkPosition(v);
        for(Position<E> hijo: nodoV.getHijos()){
            hijos.addLast(hijo);
        }
    return hijos;
    }

    @Override
    public boolean isInternal(Position<E> v) {
       return (!this.isExternal(v));
    }

    @Override
    public boolean isExternal(Position<E> v) {
     Tnodo<E> nodoV= checkPosition(v);
     boolean esExterno=false;
     if(nodoV.getHijos().isEmpty()){
        esExterno=true;
     }
    return esExterno;
    }

    @Override
    public boolean isRoot(Position<E> v) {
       Tnodo<E> nodoV= checkPosition(v);
       return nodoV.element().equals(this.raiz.element());
    }

    @Override
    public void createRoot(E e) {
      if(this.raiz.element()==null){
            this.raiz.setElement(e);
      }else{
        throw new InvalidOperationException("la raiz ya tiene elemento");
      }
    }

    @Override
    public Position<E> addFirstChild(Position<E> p, E e) {
        Tnodo<E> nodoP= checkPosition(p);
        Tnodo<E> nuevoHijo= new Tnodo<E>(e, nodoP);
        nodoP.getHijos().addFirst(nuevoHijo);
        this.cantElementos++;
    return nuevoHijo;
    }

    @Override
    public Position<E> addLastChild(Position<E> p, E e) {
         Tnodo<E> nodoP= checkPosition(p);
        Tnodo<E> nuevoHijo= new Tnodo<E>(e, nodoP);
        nodoP.getHijos().addLast(nuevoHijo);
        this.cantElementos++;
    return nuevoHijo;
    }

    @Override
    public Position<E> addBefore(Position<E> p, Position<E> rb, E e) {
       Tnodo<E> nodoP= checkPosition(p);
        Tnodo<E> nuevoHijo= new Tnodo<E>(e, nodoP);
       Tnodo<E> hijoD= checkPosition(rb);
       boolean agregado=false;
       if(!this.parent(hijoD).equals(nodoP)){
            throw new InvalidPositionException("Pos invalida en addBefore");
       }else{
            Iterator<Position<Tnodo<E>>> ite= nodoP.getHijos().positions().iterator();
            while (ite.hasNext() && !agregado) {
                Position<Tnodo<E>> actual= ite.next();
                if(actual.element().equals(hijoD)){
                    agregado=true;
                    nodoP.getHijos().addBefore(actual, hijoD);
                    this.cantElementos++;
                }
            }
       }
    return nuevoHijo;
    }

    @Override
    public Position<E> addAfter(Position<E> p, Position<E> lb, E e) {
        Tnodo<E> nodoP= checkPosition(p);
        Tnodo<E> nuevoHijo= new Tnodo<E>(e, nodoP);
       Tnodo<E> hijoI= checkPosition(lb);
       boolean agregado=false;
        if(!this.parent(hijoI).equals(nodoP)){
            throw new InvalidPositionException("Pos invalida en addBefore");
       }else{
             Iterator<Position<Tnodo<E>>> ite= nodoP.getHijos().positions().iterator();
            while (ite.hasNext() && !agregado) {
                Position<Tnodo<E>> actual= ite.next();
                if(actual.element().equals(hijoI)){
                    agregado=true;
                    nodoP.getHijos().addBefore(actual, hijoI);
                    this.cantElementos++;
                }
            }
       }
    return nuevoHijo;   
    }

    @Override
    public void removeExternalNode(Position<E> p) {
        Tnodo<E> nodoP= checkPosition(p);
        if(this.isExternal(nodoP)){
            Iterator<Position<Tnodo<E>>> hermanos= nodoP.getPadre().getHijos().positions().iterator();
            boolean eliminado=false;
            while (hermanos.hasNext() && !eliminado) {
                    Position<Tnodo<E>> act= hermanos.next();
                    if(act.element().equals(nodoP)){
                        nodoP.getPadre().getHijos().remove(act);
                        eliminado=true;
                        this.cantElementos--;
                    }
            } 
        }else{
            throw new InvalidPositionException("Posicion no es externa");
        }
    }

    @Override
    public void removeInternalNode(Position<E> p) {
        Tnodo<E> nodoP= checkPosition(p);
        if(this.isInternal(nodoP)&& !this.root().equals(nodoP)){
            Iterator<Position<Tnodo<E>>> hermanos= nodoP.getPadre().getHijos().positions().iterator();
            boolean eliminado=false; 
            while(hermanos.hasNext() && !eliminado){
                    Position<Tnodo<E>> act= hermanos.next();
                    if(act.element().equals(nodoP)){
                        eliminado=true;
                        for(Tnodo<E> hijo: nodoP.getHijos()){
                            nodoP.getPadre().getHijos().addAfter(act, hijo);
                            this.cantElementos++;
                        }
                        nodoP.getPadre().getHijos().remove(act);
                        this.cantElementos--;
                    }
            }
        }else{
            if(this.isInternal(nodoP)&&this.root().equals(nodoP) && nodoP.getHijos().size()==1){
                Tnodo<E> nuevoRoot= nodoP.getHijos().first().element();
                nuevoRoot.setPadre(null);
                this.raiz=nuevoRoot;
                this.cantElementos--;
            }else{
                    throw new InvalidPositionException("Posicion ser el nodo raiz, no hay hijos,");
            }
        }
    }

    @Override
    public void removeNode(Position<E> p) {
       if(this.isExternal(p)){
            removeExternalNode(p);
       }else{
            if (this.isExternal(p)) {
                removeExternalNode(p);
            }
       }
    }

    // ejercicio 2 
    /* Agregue un método a la clase arbol definida anteriormente cuya signatura sea:
        public void eliminarUltimoHijo(Position<E> p)
        Este método deberá eliminar del árbol receptor del mensaje a la posición p siempre que p sea el último hijo */

    public void eliminarUltimoHijo(Position<E> p){
            Tnodo<E> eliminar= checkPosition(p);
            if(!eliminar.equals(this.root().element())){
                boolean esUltimo=esUltimoHijo(eliminar);
                if(esUltimo){
                    this.removeNode(p);
                }else{
                    throw new InvalidPositionException("La posicion no es ultimo hijo");
                }

            }else{
                throw new InvalidOperationException("La posicion es la de la raiz");
            }

    }

    private boolean esUltimoHijo(Tnodo<E> uH){
        boolean cumple =false;
        PositionList<Tnodo<E>> listaHijos= uH.getPadre().getHijos();
        if(uH.equals(listaHijos.last().element())){
                cumple=true;
        }
    return cumple;
    }
    
    // ejercicio 3 
    /* Programe un método con la siguiente signatura: public Map<Character, Integer>
        cantidadRepeticiones(Tree<Character> t). Este método deberá retornar un mapeo con cada uno de los
        caracteres del árbol y la cantidad de veces que aparece cada carácter en el árbol. Resuelva este problema utilizando
        un recorrido en preorden.*/

     public MapHashAbierto<Character, Integer> cantidadRepeticiones(Tree<Character> t) throws InvalidKeyException{
        MapHashAbierto<Character,Integer> result= new MapHashAbierto<>();
        cantRepesPreOrden(result, t.root(), t);
        return result;
     }
    
     private void cantRepesPreOrden(MapHashAbierto<Character, Integer> mapeo, Position<Character> pos, Tree<Character> arbol) throws InvalidKeyException{
        Character elemento= pos.element();
        if(mapeo.get(elemento)==null){
            mapeo.put(elemento, 1);
        }else{
                mapeo.put(elemento, mapeo.get(elemento)+1);
        }

        for(Position<Character> hijo: arbol.children(pos)){
            cantRepesPreOrden(mapeo, hijo , arbol);
        }
     }

     // ejercicio 4 
     /* Dado un árbol a de Strings y un String s, programe un método tal que retorne un Iterable con las
        posiciones del árbol en las que aparece el String s. Para resolver este problema implemente un recorrido en
        postorden.*/
  
     public Iterable<Position<String>> apariciones(Tree<String> a, String s){
        PositionList<Position<String>> ListaString= new Lista<>();
        BuscarAparciones(a,s,ListaString,a.root());
        return ListaString;
     }
     private void BuscarAparciones(Tree<String> arbol, String s, PositionList<Position<String>> lista, Position<String> pos){
            for(Position<String> elemento : arbol.children(pos)){
                    BuscarAparciones(arbol,s,lista,elemento);
            }
        if(pos.element().equals(s)){
            lista.addLast(pos);
        }

     }

     // ejercicio 5 

     /* Escriba un método tal que dado un árbol genérico a y un elemento e, elimine de a todas las apariciones de e.
    Compare los elementos por equivalencia. El método debe retornar la cantidad de eliminaciones realizadas.*/

    public int eliminarDelArbol(Tree<E> a, E e){
    return  eliminaciones(a,e,a.root(),0);
    }

    private int eliminaciones(Tree<E> arbol, E elemento, Position<E> nodo ,int eli){
        int kills =eli;
        for(Position<E> hijo: arbol.children(nodo)){
            kills= eliminaciones(arbol, elemento, hijo, kills);
        }

        if(nodo.element().equals(elemento)){
            arbol.removeNode(nodo);
            kills++;
        }
    return kills;
    }

    // ejercicio 6
    /*  Dado un árbol de enteros a y un entero n, escriba un 5método que determine si n pertenece al árbol a. Para
        resolver este método utilice el iterador del árbol. */

    public boolean perteneceAlArbol(Tree<Integer> a, int n){
        boolean cumple=false;
        Iterator<Integer> it= a.iterator();
        while (!cumple && it.hasNext()){
            Integer act=it.next();
            if(n==act){
                cumple=true;
            }
        }
    return cumple;
    }

    public boolean esAVL(){
        // no se puede hacer el AVL en arbol General pero si saber si esta balanceado.es mas generalizado
        int h= calcularAltura(this.raiz);
       return h<=Math.abs(1);
    }

    private int calcularAltura(Tnodo<E> r){
        int altura=0;
        if(r.getHijos().isEmpty()){
            altura=0;
        }else{
            for(Tnodo<E> hijo: r.getHijos()){
                altura=Math.max(altura, calcularAltura(hijo)+1);
            }
        }
    return altura;

    }

    /*b) Agregar un metodo a la clase Arbol, el cual devuelva 
        verdadero si el arbol en si es propio (cada nodo tiene 0 o 2 hijos). 
         Tiene acceso total  a la ED. */

    public boolean esPropio(){
        if(this.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
        }
        boolean cumple= recursivo(this.raiz);
        return cumple;
    }
// tiempo de ejecuccion es de O(log(n)) pues el peor de los casos es que voy a analizar un arbol de altura N 
    private boolean recursivo(Tnodo<E> n){
        boolean retorno=false;
        if(n.getHijos().size()==0){
            retorno=true;
        }else{
            if(n.getHijos().size()==2){
                    for(Tnodo<E> h: n.getHijos()){
                          retorno=recursivo(h);
                    }
            }
        }
    return retorno;
    }

}
