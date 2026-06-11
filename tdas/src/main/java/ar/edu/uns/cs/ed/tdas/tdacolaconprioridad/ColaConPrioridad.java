package ar.edu.uns.cs.ed.tdas.tdacolaconprioridad;

import java.security.InvalidKeyException;
import java.util.Comparator;

import ar.edu.uns.cs.ed.tdas.Entry;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyPriorityQueueException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidEntryException;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Entrada;

public class ColaConPrioridad<K,V> implements PriorityQueue<K,V> {
    private Entry<K,V> array[];
    private Comparator comparador;
    private int size;
    public ColaConPrioridad (comparador<K> compa){
        this.array= (Entrada<K,V> []) new Entrada[100];
        this.comparador=compa;
        size=0;
    }
    @Override
    public int size() {
        return this.size;
    }
    @Override
    public boolean isEmpty() {
       return this.size()<=0;
    }
    @Override
    public Entry<K, V> min() {
        Entry<K,V> minimo= new Entrada<K,V>(null, null);
       if(this.isEmpty()){
            throw new EmptyPriorityQueueException("Cola vacia master");
       }else{
            minimo= array[0];
       }
    return minimo;
    }
    @Override
    public Entry<K, V> insert(K key, V value) throws InvalidKeyException {
      Entry<K,V> nueva= new Entrada<K,V>(key, value);
      if(key==null ){
            throw new InvalidKeyException("Clave invalida");
      }
      this.array[size]=nueva;
      this.size++;
      acomodarInserccion();
    return nueva;
    }
    private void acomodarInserccion(){
        int i= this.size();
        boolean esta=false;
        Entry <K,V> aux;
       while(i>0 && !esta){
            if(comparador.compare(this.array[i].getKey(), this.array[(i-1)/2].getKey())<0){
                    aux= this.array[(i-1)/2];
                    this.array[(i-1)/2]=this.array[i];
                    this.array[i]=aux;
                    i=(i-1)/2;
            }else{
                    esta=true;
            }
       }
    }
    @Override
    public Entry<K, V> removeMin() {
      Entry<K,V> eliminado= new Entrada(null, null);
      eliminado= this.array[0];
      this.array[0]=this.array[this.size()-1];
      this.array[size-1]=null;
      this.size--;
      acomodarEliminacion();
      return eliminado;
    }

    private void acomodarEliminacion(){
        boolean esta=false;
        int i=0;
        Entry<K,V> aux;
        // mientras exista almenos el hijo izquierdo.
        while (i*2+1<this.size() && !esta) {
                int hijoDerecho= 2*i+2;
                int hijoIzquierdo= 2*i+1;
                int hijoMenor= i;
                if(hijoDerecho<this.size() && comparador.compare(this.array[hijoDerecho].getKey(),this.array[hijoIzquierdo].getKey())<0){
                    hijoMenor=hijoDerecho;
                }

                if(comparador.compare(this.array[hijoMenor].getKey(),this.array[i].getKey())<0){
                    aux=this.array[i];
                    this.array[i]=this.array[hijoMenor];
                    this.array[hijoMenor]=aux;
                    i=hijoMenor;
                }else{
                    esta=true;
                }
        }
    }
    
}
