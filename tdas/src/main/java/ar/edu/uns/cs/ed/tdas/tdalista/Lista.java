package ar.edu.uns.cs.ed.tdas.tdalista;

import java.util.Iterator;


import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.BoundaryViolationException;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyListException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidPositionException;

public class Lista<E> implements PositionList<E> {
    private DNodo<E> cabeza;
    private DNodo<E> cola;
    private int cant_elementos;
    public Lista() {
        cabeza = null;
        cola = null;
        cant_elementos = 0;
        cola.setSiguiente(cola);
        cabeza.setAnterior(cola);
    }
    @Override
    public int size() {
        return cant_elementos;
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
    public Position<E> first() {
        DNodo<E> PrimerNodo=this.cabeza;
       if(this.isEmpty()){
            PrimerNodo=null;
       }
       return PrimerNodo.getSiguiente();
    }

    @Override
    public Position<E> last() {
       DNodo<E> UltimoNodo=this.cola;
       if(this.isEmpty()){
            UltimoNodo=null;
       }
       return UltimoNodo.getAnterior();
    }

    @Override
    public Position<E> next(Position<E> p) {
        DNodo<E> nodoP=checkPosition(p);
        return nodoP.getSiguiente();
    }

private DNodo<E> checkPosition(Position<E> p) throws InvalidPositionException {
		try {
            if( p == null )
                throw new InvalidPositionException("Posicion nula.");
            if( p == cabeza )
                throw new InvalidPositionException("Posicion invalida.");
            if( p == cola )
                throw new InvalidPositionException("Posicion invalida.");
            if( p.element() == null )
                throw new InvalidPositionException("Posicion eliminada previamente.");
            DNodo<E> n = (DNodo<E>) p;
            if ((n.getAnterior() == null) || (n.getSiguiente() == null))
                throw new InvalidPositionException("La posicion no tiene anterior o siguiente");
            return n;
        } catch (ClassCastException e) {
            throw new InvalidPositionException("Posicion no es de tipo Nodo E");
        }
	}

    @Override
    public Position<E> prev(Position<E> p) {
       DNodo<E> nodoP= checkPosition(p);
         return nodoP.getAnterior();
    }

    @Override
    public void addFirst(E element) {
       
        if(element==null){
            throw new IllegalArgumentException("El elemento es nulo");
        }else{
             DNodo<E> primerNodo= new DNodo<E>(element);
             primerNodo.setAnterior(cabeza);
            primerNodo.setSiguiente(cabeza.getSiguiente());
            cabeza.getSiguiente().setAnterior(primerNodo);
            cabeza.setSiguiente(primerNodo);
        }
    }

    @Override
    public void addLast(E element) {
        if(element==null){
            throw new IllegalArgumentException("El elemento es nulo");
        }else{
            DNodo<E> ultimoNodo=new DNodo<E>(element);
            ultimoNodo.setSiguiente(cola);
            ultimoNodo.setAnterior(cola.getAnterior());
            cola.getAnterior().setSiguiente(ultimoNodo);
            cola.setAnterior(ultimoNodo);
        }
    }

    @Override
    public void addAfter(Position<E> p, E element) {
     DNodo<E> nodoP=checkPosition(p);
      DNodo<E> nuevoNodo=new DNodo<E>(element);
      nodoP.getSiguiente().setAnterior(nuevoNodo);
      nuevoNodo.setSiguiente(nodoP.getSiguiente());
      nuevoNodo.setAnterior(nodoP);
      nodoP.setSiguiente(nuevoNodo);
    }
    @Override
    public void addBefore(Position<E> p, E element) {
        DNodo<E> nodoP=checkPosition(p);
      DNodo<E> nuevoNodo=new DNodo<E>(element);
      nodoP.getAnterior().setSiguiente(nuevoNodo);
      nuevoNodo.setAnterior(nodoP.getAnterior());
      nuevoNodo.setSiguiente(nodoP);
      nodoP.setAnterior(nuevoNodo);
    }
    @Override
    public E remove(Position<E> p) {
       DNodo<E> nodoP=checkPosition(p);
       E elemento=nodoP.element();
      nodoP.getSiguiente().setAnterior(nodoP.getSiguiente());
      nodoP.getAnterior().setSiguiente(nodoP.getAnterior());
      nodoP.setElement(null);
      nodoP.setAnterior(null);
      nodoP.setSiguiente(null);
      return elemento;
    }

    @Override
    public E set(Position<E> p, E element) {
        DNodo<E> nodoP=checkPosition(p);
        E elementoAnterior=nodoP.element();
        nodoP.setElement(element);
        return elementoAnterior;
    }

    @Override
    public Iterator<E> iterator() {
       Iterador<E> iterador = new Iterador<E>(this);
		return iterador;
    }

    @Override
    public Iterable<Position<E>> positions() {
       PositionList<Position<E>> lista = new Lista<Position<E>>();
		DNodo<E> nodo = cabeza.getSiguiente();
		while(nodo != cola) {
			lista.addLast(nodo);
			nodo=nodo.getSiguiente();
		}
		return lista;
	}

    // ejercicio 2 del tp4 
    /*Agregue un método a la lista programada en el ejercicio 1 tal que reciba dos elementos, e1 y e2, y modifique la lista
receptora del mensaje de la siguiente manera:
● Deberá agregar a e1 como segundo elemento de la lista;
● Deberá agregar a e2 como ante-último elemento de la lista;*/

    public void agregarExtremos(E e1, E e2){
        DNodo<E> nodoE1= new DNodo<E> (null);
        DNodo<E> nodoE2= new DNodo<E>(e2);
        if (e1 !=null && e2!=null){
           if(this.isEmpty()){
                throw new EmptyListException("Lista vacia, no se puede poner a e1 como 2 elemento y e2 como anteultimo elemento");
           }else{
                if(this.size()==1){
                    throw new InvalidPositionException("No puedo poner a e2 como anteultimo elemento");
                }else{
                    DNodo<E> primero= (DNodo<E>)this.first();
                    DNodo<E> ultimo= (DNodo<E>)this.last();
                    this.addAfter(primero, e1);
                    this.addBefore(ultimo, e2);

                }
           }

        }

    }
 
// ejercicio 3a
/*Dada una PositionList<E> l y un elemento genérico e1, escriba un método tal que determine si e1 se
encuentra en la lista l. Compare los elementos por equivalencia. */
    public boolean estaEnLista(PositionList<E> l, E e1){
        boolean esta=false; 
        Iterator<E> lisIterator= l.iterator();
        while (lisIterator.hasNext() && !esta){
            E actual=lisIterator.next();
            if(e1.equals(actual)){
                esta=true;
            }
        }
        return esta;
    }

    // ejercicio 3b 
    /* Dada una PositionList<E> l y un elemento genérico e1, escriba un método tal que retorne la cantidad de
veces que e1 se encuentra en la lista l. Compare los elementos por equivalencia */
    public int cantEncontrado(PositionList<E> l, E e1){
        int vecesEncontrado=0;
        for (E elemento: l){
            if(elemento.equals(e1))
                    vecesEncontrado++;
        }
        return vecesEncontrado;
    }

    // ejercicio 3c
    /*Dada una PositionList<E> l, un elemento genérico x y un entero n, retorne verdadero si y sólo si el elemento x
se encuentra en la lista l al menos n veces. Compare los elementos por identidad. */
    public boolean estaAlmenosNVeces(PositionList<E> l, E x, int n){
        boolean cumple=false;
        Iterator<E> lisIterator= l.iterator();
        int veces=0;
        while (lisIterator.hasNext() && !cumple){
            E actual= lisIterator.next();
            if(x.equals(actual)){
                veces++;
            }
            if(veces>=n){
                cumple=true;
            }
        }
        return cumple;
     }


    // ejercicio 4 
    /*Escriba un método tal que dada una PositionList<E> l, retorne una nueva lista que tenga los elementos de l en el
    mismo orden pero repetidos. Por ejemplo:
        Si l=[a, b, c, d] el método deberá retornar lNueva=[a, a, b, b, c, c, d, d]
        Para resolver este ejercicio deberá utilizar la sentencia for-each */
    
    public PositionList<E> agregarRepetidos(PositionList<E> l){
        PositionList<E> result= new Lista<E>();
        for (E element : l){
            result. addFirst(element);
            result.addFirst(element);
        }
        return result;
    }

    // ejercicio 5 

    /*Escriba un método tal que dadas dos PositionList<Character> l1 y l2 elimine de l2 todos los elementos que también
    están en l1. Este método debe retornar un iterable con todos los elementos eliminados.*/

    public PositionList<E> eliminarL1del2(PositionList<E> l1, PositionList<E> l2){
        PositionList<E> iterableEliminados= new Lista<>();

        for (E elemtoL1: l1){
                for(E elementoL2: l2){
                    if(elemtoL1.equals(elementoL2)){
                        DNodo<E> eliminado= new DNodo<E> (elemtoL1);
                        l2.remove(eliminado);
                        iterableEliminados.addFirst(elementoL2);
                    }
                }
        }
        return iterableEliminados;
    }

    // ejerciciio 6a
    /*Escriba un método que tenga como entrada dos listas genéricas L1 y L2 y retorne una nueva lista resultante de la
intercalación de ambas.*/
    public PositionList<E> intercalarListas(PositionList<E> l1, PositionList<E> l2){ 
    Iterator<E> iterableL1= l1.iterator();
    Iterator<E> iterableL2=l2.iterator();
    PositionList<E> intercalada= new Lista<>();
    while(iterableL1.hasNext() && iterableL2.hasNext()) {
        intercalada.addLast(iterableL1.next());
        intercalada.addLast(iterableL2.next());
    }
    while (iterableL1.hasNext()) {
        intercalada.addLast(iterableL1.next());
    }

     while (iterableL2.hasNext()) {
        intercalada.addLast(iterableL2.next());
    }

    return intercalada;
   
 }

 // ejercicio 6b
 /*Dadas dos listas de enteros ordenadas L1 y L2, se desea obtener una tercera lista ordenada producto de la
intercalación de L1 y L2. En la lista resultante no debe haber elementos repetidos. */
    public PositionList<Integer> intercaladaSinRepes(PositionList<Integer> l1, PositionList<Integer> l2){
        PositionList<Integer> intercalada= new Lista<>();
        Iterator<Integer> ite1= l1.iterator();
        Iterator<Integer> ite2=l2.iterator();
        int n1;
        int n2;
        if(ite1.hasNext() && ite2.hasNext()){
             n1= ite1.next();
             n2= ite2.next();
        }else{
            throw new EmptyListException("Lista Vacia, no se puede intercalar");
        }    
        
        // agrego los primeros dos elementos a la lista 
        if(n1<n2){
            intercalada.addLast(n1);
            intercalada.addLast(n2);
        }else{
            if(n1>n2){
                intercalada.addFirst(n2);
                intercalada.addFirst(n1);
            }else{
                if(n1==n2){
                    intercalada.addFirst(n1);
                }
            }
        }
        while (ite1.hasNext() && ite2.hasNext()) {
            if(n1==intercalada.last().element()){
                n2= ite2.next();
                if(n2>intercalada.last().element()){
                    intercalada.addLast(n2);
                }else{
                    if(n2<intercalada.last().element()){
                        intercalada.addBefore(intercalada.last(),n2);
                    }
                }
            }else{
                if(n2==intercalada.last().element()){
                    n1= ite1.next();
                    if(n1>intercalada.last().element()){
                        intercalada.addLast(n1);
                    }else{
                        if(n1<intercalada.last().element()){
                            intercalada.addBefore(intercalada.last(), n1);
                        }
                    }
                }
            }    
        }
        while (ite1.hasNext()){
            n1=ite1.next();
            intercalada.addLast(n1);
        }
        while (ite2.hasNext()) {
            n2=ite2.next();
            intercalada.addLast(n2);
            
        }
        return intercalada;

    }

    // ejercicio 7
    /*Implemente un método eliminar(L1,L2), que modifique la lista L1 de la siguiente manera: primero deberá eliminar de
la misma todas las apariciones de los elementos contenidos en L2, luego deberá insertar al final de la misma todos
los elementos de L2 pero en orden inverso al que aparecen en L2. Puede considerar que L2 no tiene elementos
repetidos. No se debe modificar el estado interno de la lista L2.
 */
    public void eliminar(PositionList<E> l1, PositionList<E> l2){
        if (!l1.isEmpty() && l2.isEmpty()){
            for(E elementoLista2:l2){
                    for(E elementoLista1:l1){
                        if(elementoLista2.equals(elementoLista1)){
                                DNodo<E> eliminar= new DNodo<E>(elementoLista2);
                                l1.remove(eliminar);
                        }
                    }

            }

        }else{
                throw new EmptyListException("listas vacias capo");
        }
        for(E elementoL2:l2){
                l1.addFirst(elementoL2);
        }
    }
}


