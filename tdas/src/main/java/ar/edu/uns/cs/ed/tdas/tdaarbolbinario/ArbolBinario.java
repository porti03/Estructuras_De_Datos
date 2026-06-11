package ar.edu.uns.cs.ed.tdas.tdaarbolbinario;

import java.security.InvalidKeyException;
import java.util.Iterator;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.BoundaryViolationException;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyTreeException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidOperationException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidPositionException;
import ar.edu.uns.cs.ed.tdas.tdaarbol.Tnodo;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Map;
import ar.edu.uns.cs.ed.tdas.tdamapeo.MapHashAbierto;

public class ArbolBinario<E> implements BinaryTree<E>{
    BTnodo<E> raiz;
    int size;

    public ArbolBinario(){
        raiz=null;
        size=0;
        this.raiz.setPadre(null);
    }
    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
       boolean vacia=false;
       if(this.size()==0){
            vacia=true;
       }
       return vacia;
    }

    @Override
    public Iterator<E> iterator() {
            PositionList<E> iterable= new Lista<>();
             if(!this.isEmpty()){
                for(Position<E> pos : this.positions()){
                        iterable.addLast(pos.element());
                }
             }
        return iterable.iterator();
    }

  
    @Override
    public Iterable<Position<E>> positions() {
         PositionList<Position<E>> posiciones=new Lista<>();
         if(!this.isEmpty()){
                preOrden(posiciones, this.raiz);
         }
    return posiciones;
    }

    private void preOrden(PositionList<Position<E>> list, Position<E> pos){
            list.addLast(pos);
            BTnodo<E> nodo= (BTnodo<E>) pos;
            if(nodo.getHijoDerecho()!=null && nodo.getHijoDerecho().element()!=null){
                preOrden(list, nodo.getHijoDerecho());
            }

            if(nodo.getHijoIzquierdo()!=null && nodo.getHijoIzquierdo().element()!=null){
                preOrden(list,nodo.getHijoIzquierdo());
            }
     }

    @Override
    public E replace(Position<E> v, E e) {
       BTnodo<E> nodoV= checkPosition(v);
       E elementoAnterior= nodoV.element();
       nodoV.setElement(e);
       return elementoAnterior;
    }

    private BTnodo<E> checkPosition(Position<E> v) throws InvalidPositionException{
		BTnodo<E> resultado=null;
		if(v==null) {
			throw new InvalidPositionException("posicion nula");
		}
		if(this.isEmpty()) {
			throw new InvalidPositionException("posicion invalida");
		}
		try {
				resultado=(BTnodo<E>) v;
		}catch(ClassCastException e){
			throw new InvalidPositionException("Posicion invalida");
		}
		return resultado;
		
	}

    @Override
    public Position<E> root() {
       if(this.isEmpty()){
            throw new EmptyTreeException("No hay raiz");
       }
     return this.raiz;
    }

    @Override
    public Position<E> parent(Position<E> v) {
        BTnodo<E> nodo= checkPosition(v);
        if(this.root().element().equals(nodo)){
            throw new InvalidPositionException("la posicion es la raiz");
        }
        return nodo.getPadre();
    }

    @Override
    public Iterable<Position<E>> children(Position<E> v) {
        PositionList<Position<E>> hijos= new Lista<>();
        BTnodo<E> nodo=checkPosition(v);
        if(nodo.element()!=null&& nodo.getHijoDerecho()!=null){
            hijos.addLast(nodo.getHijoDerecho());
        }
        if(nodo.element()!=null && nodo.getHijoIzquierdo()!=null){
            hijos.addLast(nodo.getHijoIzquierdo());
        }
    return hijos;
    }

    @Override
    public boolean isInternal(Position<E> v) {
       BTnodo<E> nodo= checkPosition(v);
       boolean cumple=false;
       if(nodo.getHijoIzquierdo()!=null  && nodo.getHijoDerecho()!=null || 
            nodo.getHijoDerecho().element()!=null && nodo.getHijoIzquierdo().element()!=null ){
            cumple=true;
       }
    return cumple;
    }

    @Override
    public boolean isExternal(Position<E> v) {
       return !this.isInternal(v);
    }

    @Override
    public boolean isRoot(Position<E> v) {
      boolean esRaiz=false;
      BTnodo<E> nodo= checkPosition(v);
      if(nodo.getPadre().element()==null && nodo.getPadre()==null && this.root().equals(nodo)){
            esRaiz=true;
      }
      return esRaiz;
    }

    @Override
    public void createRoot(E e) {
        BTnodo<E> nuevaRaiz= new BTnodo<E>(e, null);
        this.raiz=nuevaRaiz;
        size++;
    }

    @Override
    public Position<E> addFirstChild(Position<E> p, E e) {
       BTnodo<E> nodo= checkPosition(p);
       BTnodo<E> nuevoHijo= new BTnodo<E>(e, null);
        if(this.isEmpty()){
            throw new EmptyTreeException("arbol vacio");
        }else{
            if(nodo.getHijoIzquierdo()==null){
                nodo.setHijoIzquierdo(nuevoHijo);
                nuevoHijo.setPadre(nodo);
                size++;
            }else{
                   throw new InvalidPositionException("la posicion ya tiene un hijo izq");
            }
        }
    return nuevoHijo;
    }

    @Override
    public Position<E> addLastChild(Position<E> p, E e) {
        BTnodo<E> nodo= checkPosition(p);
        BTnodo<E> nuevoHijo= new BTnodo<E>(e, null);
        if(this.isEmpty()){
            throw new EmptyTreeException("arbol vacia");
        }else{
            if (nodo.getHijoDerecho()==null) {
                nodo.setHijoDerecho(nuevoHijo);
                nuevoHijo.setPadre(nodo);
                size++;
            }
        }
    return nuevoHijo;
    }

    @Override
    public Position<E> addBefore(Position<E> p, Position<E> rb, E e) {
        BTnodo<E> hermanoDerecho= checkPosition(rb);
        BTnodo<E> nodo= checkPosition(p);
        BTnodo<E> nuevoNodo= new BTnodo<E>(e, null);
        if(this.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
        }else{
            if (nodo.getHijoIzquierdo()==null && nodo.getHijoDerecho().element().equals(hermanoDerecho.element())) {
                nodo.setHijoIzquierdo(nuevoNodo);
                nuevoNodo.setPadre(nodo);
                size++;
            }else{
                throw new InvalidPositionException("posicion invalida");
            }

        }
    return nuevoNodo;
    }

    @Override
    public Position<E> addAfter(Position<E> p, Position<E> lb, E e) {
        BTnodo<E> HijoDerecho= new BTnodo<E>(e, null);
        if(this.isEmpty()){
            throw new EmptyTreeException("arbol vacio");
        }else{
            BTnodo<E> nodo= checkPosition(p);
            BTnodo<E> HijoIzquierdo= checkPosition(lb);
            if(nodo.getHijoDerecho()==null && nodo.getHijoIzquierdo().element().equals(HijoIzquierdo.element())){
                   nodo.setHijoDerecho(HijoDerecho);
                   HijoDerecho.setPadre(nodo);
                   size++;
            }else{
                throw new InvalidPositionException("Posicion invalida");
            }
        }
    return HijoDerecho;
    }

    @Override
    public void removeExternalNode(Position<E> p) {
        BTnodo<E> nodoP=checkPosition(p);
        if(this.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
        }else{
                if(nodoP.equals(this.raiz)){
                    if(nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()!=null || 
                        nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()==null
                        || nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()!=null){
                            throw new InvalidPositionException("no es externo");
                    }else{
                        if(nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()==null){
                            this.raiz=null;
                            size--;
                        }
                    }
                }else{
                    if(nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()==null){
                        BTnodo<E> papa= nodoP.getPadre();
                        if(papa.getHijoDerecho().equals(nodoP)){
                            nodoP.setPadre(null);
                            papa.setHijoDerecho(null);
                            size--;
                        }else{
                            if(papa.getHijoIzquierdo().equals(nodoP)){
                                nodoP.setPadre(null);
                                papa.setHijoIzquierdo(null);
                                size--;
                            }
                        }
                    }else{
                        throw new InvalidPositionException("no es un nodo externo");
                    }
                }
        }
    }

    @Override
    public void removeInternalNode(Position<E> p) {
       BTnodo<E> nodoP= checkPosition(p);
       if(this.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
       }else{
            if(nodoP.equals(this.raiz)){
                if(nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()!=null){
                    throw new InvalidPositionException("hay mas de dos hijos");
                }else{
                    if(nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()==null){
                        throw new InvalidPositionException("no es interno");
                    }else{
                            if(nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()==null){
                                  this.raiz=nodoP.getHijoDerecho();
                                  nodoP.getHijoDerecho().setPadre(null);
                                  size--;
                            }else{
                                if(nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()!=null){
                                        this.raiz=nodoP.getHijoIzquierdo();
                                        nodoP.getHijoIzquierdo().setPadre(null);
                                        size--;
                                }
                            }
                    }
                }
            }else{
                if(nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()!=null){
                    throw new InvalidPositionException("tiene dos hijo");
                }else{
                    if(nodoP.getHijoDerecho()!=null && nodoP.getHijoIzquierdo()==null){
                        BTnodo<E> padre= nodoP.getPadre();
                        if(padre.getHijoDerecho().equals(nodoP)){
                            padre.setHijoDerecho(nodoP.getHijoDerecho());
                            nodoP.getHijoDerecho().setPadre(padre);
                            nodoP.setPadre(null);
                            nodoP.setHijoDerecho(null);
                            size--;
                            
                        }else{
                            if (padre.getHijoIzquierdo().equals(nodoP)) {
                                padre.setHijoIzquierdo(nodoP.getHijoDerecho());
                                nodoP.getHijoDerecho().setPadre(padre);
                                nodoP.setPadre(null);
                                nodoP.setPadre(null);
                                size--;
                            }
                        }
                    }else{
                        if(nodoP.getHijoDerecho()==null && nodoP.getHijoIzquierdo()!=null){
                            BTnodo<E> padre= nodoP.getPadre();
                            if(padre.getHijoDerecho().equals(nodoP)){
                                padre.setHijoDerecho(nodoP.getHijoIzquierdo());
                                nodoP.getHijoIzquierdo().setPadre(padre);
                                nodoP.setPadre(null);
                                nodoP.setHijoIzquierdo(null);
                                size--;
                            }else{
                                if(padre.getHijoIzquierdo().equals(nodoP)){
                                    padre.setHijoIzquierdo(nodoP.getHijoIzquierdo());
                                    nodoP.getHijoIzquierdo().setPadre(padre);
                                    nodoP.setPadre(null);
                                    nodoP.setHijoIzquierdo(null);
                                    size--;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void removeNode(Position<E> p) {
       if(this.isInternal(p)){
            this.removeInternalNode(p);
       }else{
            this.removeExternalNode(p);
       }
    }

    @Override
    public Position<E> left(Position<E> v) {
        BTnodo<E> izquierdo=null;
        BTnodo<E> nodo=checkPosition(v);
        if(nodo.getHijoIzquierdo()==null){
                throw new BoundaryViolationException("no hay hijo izquierdo en este nodo");
        }else{
            izquierdo= nodo.getHijoIzquierdo();
        }
    return izquierdo;
    }

    @Override
    public Position<E> right(Position<E> v) {
        BTnodo<E> nodo= checkPosition(v);
       if(nodo.getHijoDerecho()==null){
            throw new BoundaryViolationException("no hay hijo derecho");
       }
    return nodo.getHijoDerecho();
    }

    @Override
    public boolean hasLeft(Position<E> v) {
        BTnodo<E> nodo= checkPosition(v);
        return nodo.getHijoIzquierdo()!=null;
    }

    @Override
    public boolean hasRight(Position<E> v) {
       BTnodo<E> nodo= checkPosition(v);
       return nodo.getHijoDerecho()!=null;
    }

    @Override
    public Position<E> addLeft(Position<E> v, E r) {
      BTnodo<E> nodoV= checkPosition(v);
      BTnodo<E> hijoIzq=new BTnodo<E>(r, null);
      if(this.isEmpty()){
            throw new InvalidPositionException("Arbol Vacio");
      }else{
            if(this.hasLeft(v)){
                throw new InvalidOperationException("El nodo ya tiene un hijo izquierdo");
            }else{
                nodoV.setHijoIzquierdo(hijoIzq);
                hijoIzq.setPadre(nodoV);
                size++;
            }
         }
    return hijoIzq;
    }

    @Override
    public Position<E> addRight(Position<E> v, E r) {
       BTnodo<E> nodoV=checkPosition(v);
       BTnodo<E> hijoDerecho= new BTnodo<E>(r, null);
        if(this.isEmpty()){
            throw new InvalidOperationException("Arbol vacio");
        }else{
                if(this.hasRight(v)){
                    throw new InvalidOperationException("el nodo ya tiene hijo derecho");
                }else{
                    nodoV.setHijoDerecho(hijoDerecho);
                    hijoDerecho.setPadre(nodoV);
                    size++;
                }
        }
    return hijoDerecho;
    }

    @Override
    public void attach(Position<E> r, BinaryTree<E> T1, BinaryTree<E> T2) {
        BTnodo<E> hoja= checkPosition(r);
        if(this.isEmpty()){
            throw new InvalidOperationException("Arbol vacio");
        }else{
                if(hoja.getHijoDerecho()!=null && hoja.getHijoIzquierdo()!=null){
                        throw new InvalidOperationException("no es un nodo hoja");
                }else{
                    if(!T1.isEmpty()){
                        BTnodo<E> raiz1= checkPosition(T1.root());
                        hoja.setHijoIzquierdo(raiz1);
                        this.size+=T1.size();
                    }else{
                          throw new InvalidOperationException("Arbol vacio");
                    }

                    if(!T2.isEmpty()){
                        BTnodo<E> raiz2= checkPosition(T2.root());
                        hoja.setHijoDerecho(raiz2);
                       this.size+=T2.size();
                    }
                }
        }
    }

    // ejercicio 2 
    /*  Agregue un método a la clase árbol binario programada en el inciso anterior tal que recorra el árbol en pre-orden y
    retorne un diccionario donde sus entradas tengan como clave al rótulo del padre y como valor a los rótulos de cada
    uno de sus hijos. Los rótulos ubicados en hojas del árbol no deben pertenecer al diccionario, de esta forma en el
    diccionario no pueden existir valores nulos.*/

    public Map<E,E> DiccionarioArbol() throws InvalidKeyException{
        Map<E,E> resul= new MapHashAbierto<>();
        preOrdenMapeo(resul,this.root());
        return resul;
    }

    private void preOrdenMapeo(Map<E,E> map, Position<E> pos) throws InvalidKeyException{
        BTnodo<E> nodo= checkPosition(pos);
       if(nodo.getHijoIzquierdo()!=null){
            map.put(nodo.element(), nodo.getHijoIzquierdo().element());
       }
       if (nodo.getHijoDerecho()!=null) {
            map.put(nodo.element(), nodo.getHijoDerecho().element());
       }

       // recorrido.
       if(nodo.getHijoIzquierdo()!=null){
            preOrdenMapeo(map, nodo.getHijoIzquierdo());
       }

       if(nodo.getHijoIzquierdo()!=null){
            preOrdenMapeo(map, nodo.getHijoIzquierdo());
       }
    }


    //ejercicio 3 
    /*Un árbol binario de expresión es un árbol binario donde cada uno de sus nodos
    internos están rotulados con operadores y sus hojas con operandos (tal como el que se
    muestra en la figura). 1
    Dado un árbol binario A que representa una expresión aritmética, escriba un método
    recursivo (es decir, no puede usar los iteradores) que retorne un iterable de caracteres
    con la notación infija de la expresión que el árbol representa */
    // a+b es una notacion infija. 

    public Iterable<E> NotacionInfija(BinaryTree<E> tree){
        if(tree.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
        }
         PositionList<E> iterable= new Lista<>();
       notacionInfijaInOrden(tree, iterable,tree.root());
    return iterable;
    }

    private void notacionInfijaInOrden(BinaryTree<E> a, PositionList<E> ite, Position<E> pos){
        BTnodo<E> nodo= checkPosition(pos);
        if(a.isExternal(nodo)){
            ite.addLast(nodo.element());
        }else{
                notacionInfijaInOrden(a, ite, nodo.getHijoIzquierdo());
                ite.addLast(nodo.element());
                notacionInfijaInOrden(a, ite, nodo.getHijoDerecho());
              
        }
    }
    //  ejercicio 4 

    /* Escriba un método cuya signatura sea: public void completarDerechos(E r, BinaryTree<E> t)
        tal que agregue como hijos derechos (de aquellos nodos que solo tengan hijo izquierdo) nodos con rótulos r.
        Este método deberá lanzar EmptyTreeException en caso de que el árbol t se encuentre vacío.*/

 public void completarDerechos(E r, BinaryTree<E> t){
    if(t.isEmpty()){
        throw new EmptyTreeException("arbol vacio");
    }
     preOrdenCompletarDerechos(t, t.root(),r);

    }

    private void  preOrdenCompletarDerechos(BinaryTree<E> tree, Position<E> raiz, E rotulo){
       BTnodo<E> nodo= checkPosition(raiz);
        if(nodo.getHijoIzquierdo()!=null && nodo.getHijoDerecho()==null){
            tree.addRight(nodo, rotulo);
            preOrdenCompletarDerechos(tree, nodo.getHijoIzquierdo(), rotulo);
        }else{
              if(nodo.getHijoIzquierdo()!=null && nodo.getHijoDerecho()!=null){
                preOrdenCompletarDerechos(tree, nodo.getHijoIzquierdo(), rotulo);
                preOrdenCompletarDerechos(tree,nodo.getHijoDerecho(), rotulo);
            }

        }
      
    }

    // ejercicio 5 
    /*Agregue un método a la clase definida en el ejercicio 1 cuya signatura sea: public void
    eliminarSubarbol(Position<E> p). Este método deberá eliminar del árbol receptor del mensaje todo el
    subárbol con raíz p. Recuerde que para este ejercicio cuenta con acceso total a la estructura y que el método deberá
    lanzar InvalidPositionException si p no es válida.*/

    public void eliminarSubArbol(Position<E> p){
        if(this.isEmpty()){
            throw new EmptyTreeException("Arbol vacio");
        }
        BTnodo<E> nodoP= checkPosition(p);
        Boolean encontre=false;
        Iterator<E> ite= this.iterator();
        while(ite.hasNext() && !encontre){
            E act=ite.next();
            if(act.equals(nodoP.element())){
                encontre=true;
            }
        }
        eliminarPostOrden(nodoP);
      
    }
    private void eliminarPostOrden(Position<E> p){
        if(this.hasLeft(p)){
            eliminarPostOrden(this.left(p));
            removeNode(left(p));
            if(!hasRight(p)){
                    removeNode(p);
            }
        }
        if(this.hasRight(p)){
            eliminarPostOrden(this.right(p));
            removeNode(right(p));
            if (!hasLeft(p)) {
                removeNode(p);
            }
        }
    }
    /*b. Recibo dos rótulos de nodos A y B. 
	- Buscar al nodo N con rótulo A.
	- Buscar el nodo M más a la derecha en el subárbol determinado por N.
	- Si no se encontró ningún nodo X con rótulo B, insertar un hijo derecho con rótulo B.
	- Si no se econtró N o ya existía un nodo con rótulo B, excepción. */

    public void nodosAyB(E a, E b){
        Position<E> N= buscarN(this.root(),a);
        if(N==null){
            throw new InvalidOperationException("No se encontro nodo con rotulo A");
        }
        Position<E> M= elMasDerecho(N);
        boolean seEncontro=buscarB(N,b);
        if(!seEncontro){
            agregarB(M,b);
        }else{
            throw new InvalidOperationException("Hay un nodo con rotulo B");
        }
    }
    private Position<E> buscarN(Position<E> position,E a){
        Position<E> retornoN=null;
        if (position.element().equals(a)) {
            retornoN=position;  
        }else{
            if (this.hasLeft(position)) {
                    retornoN=buscarN(this.left(position), a);
            }
            if(retornoN==null){
                    if (this.hasRight(position)) {
                        retornoN=buscarN(this.right(position), a);
                    }
            }
        }
        
        return retornoN;
    }

    private Position<E> elMasDerecho(Position<E> n){
        Position derechisimo=null;
        if(this.hasRight(n)){
                derechisimo=elMasDerecho(this.right(n));
        }else{
            derechisimo=n;
        }
    return derechisimo;
    }
    
    private Boolean buscarB(Position<E> n, E b){
        boolean esta=false;
        if(this.hasLeft(n)){
            if (!this.left(n).element().equals(b)) {
                esta=buscarB(this.left(n), b);
            }else{
                esta=true;
            }
        }
        if (this.hasRight(n)) {
            if(!this.right(n).element().equals(b)){
                esta=buscarB(this.right(n), b);
            }else{
                esta=true;
            }
        }
        return esta;
    } 

    private void agregarB(Position<E> m, E b){
        BTnodo<E> masDerecho= checkPosition(m);
        BTnodo<E> nodoConRotuloB=new BTnodo<E>(b, masDerecho);
        masDerecho.setHijoDerecho(nodoConRotuloB);
    }

    /*Implementacion abb(signatura de las interfaces, y clases con atributos usadas),
 hacer un metodo dentro del abb donde t pasan una clave x y tenes 
 q devolver una lista con las claves menores a la pasada por parametro,
pero sin pasar por ningun nodo no necesario y calcular el tiempo de ejecucion */
// el O(log(n)) porque el peor caso es que me den la raiz del arbol
public PositionList<E> menores(Position<E> x){
    PositionList<E> listaMenores= new Lista<>();
    BTnodo<E> nodoX= checkPosition(x);
    if(this.hasLeft(x)){
        generarListaMenores(this.left(x),listaMenores);
    }else{
        throw new InvalidOperationException("no tiene hijos izquierdos, osea hijos menores a x");
    }
    return listaMenores;
}
private void generarListaMenores(Position<E> menor, PositionList<E> lista){
    BTnodo<E> nodoIzq= checkPosition(menor);
    lista.addLast(nodoIzq.element());
    if(nodoIzq.getHijoIzquierdo()!=null){
        generarListaMenores(this.left(nodoIzq), lista);
    }

    if (nodoIzq.getHijoDerecho()!=null) {
        generarListaMenores(this.right(nodoIzq), lista);
    }
    
}
}