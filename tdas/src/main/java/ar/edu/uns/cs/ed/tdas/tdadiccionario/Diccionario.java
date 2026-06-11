package ar.edu.uns.cs.ed.tdas.tdadiccionario;
import java.util.Iterator;

import javax.management.openmbean.InvalidKeyException;

import org.w3c.dom.Entity;

import ar.edu.uns.cs.ed.tdas.Entry;
import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidEntryException;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;
import ar.edu.uns.cs.ed.tdas.tdamapeo.Entrada;
public class Diccionario<K,V> implements Dictionary<K,V>{
    protected int size; 
    protected int cubetas;
    protected PositionList<Entry<K,V>> [] arreglo;
    public Diccionario(){
        size=0;
        cubetas=13;
        arreglo= (PositionList<Entry<K, V>>[]) new PositionList[cubetas];
        for(int i=0; i<arreglo.length;i++){
            arreglo[i]=new Lista<>();
        }
    }
    @Override
    public int size() {
       return this.size;
    }

    @Override
    public boolean isEmpty() {
        boolean vacia=false;
        if(this.size==0){
            vacia=true;
        }
    return vacia;
    }

    @Override
    public Entry<K, V> find(K key) {
        Entry<K,V> resuEntrada=null;
        boolean encontrada=false;
        if(key!=null){
            int cubeta= hash(key);
            Iterator<Entry<K,V>> ite=this.arreglo[cubeta].iterator();
            while(ite.hasNext() && !encontrada){
                Entry<K,V> actual = ite.next();
                if(actual.getKey().equals(key)){
                    encontrada=true;
                    resuEntrada= actual;
                }
            }
        }else{
            throw new InvalidKeyException("Key invalida en find");
        }
    return resuEntrada;
    }

    @Override
    public Iterable<Entry<K, V>> findAll(K key) {
        PositionList<Entry<K,V>> iterable= new Lista<>();
        if(key!=null){
            int cubeta= hash(key);
            for(Entry<K,V> entrada: this.arreglo[cubeta]){
                    if(entrada.getKey().equals(key)){
                            iterable.addLast(entrada);
                    }
            }
        }else{
            throw new InvalidKeyException("Key invalida en findAll");
        }
    return iterable;
    }

    @Override
    public Entry<K, V> insert(K key, V value) {
        Entry<K,V> nueva=null;
       if(key!=null){
            int cubeta= hash(key);
            nueva= new Entrada<K,V>(key, value);
            arreglo[cubeta].addLast(nueva);
            size++;
       }
    return nueva;
    }

    @Override
    public Entry<K, V> remove(Entry<K, V> e) {
        Entry<K,V> result=null;
        if(e!=null){
            K eK= e.getKey();
            int cubeta= hash(eK);
            boolean encontre=false;
            Iterator<Position<Entry<K,V>>> it= this.arreglo[cubeta].positions().iterator();
            while(it.hasNext() && !encontre){
                Position<Entry<K,V>> actual= it.next();
                if(actual.element().getValue().equals(e.getValue()) && actual.element().getKey().equals(e.getKey())){
                    encontre=true;
                    result=actual.element();
                    arreglo[cubeta].remove(actual);
                    size--;
                }
            }

        }else{
            throw new InvalidEntryException("Entry invalida en remove");
        }
    return result;
    }

    @Override
    public Iterable<Entry<K, V>> entries() {
       PositionList<Entry<K,V>> iterable= new Lista<>();
       for(int i=0; i<cubetas; i++){
            for(Entry<K,V> entrada : arreglo[i]){
                iterable.addLast(entrada);
            }
       }
    return iterable;
    }
    
    private int hash(K clave){
        return Math.abs(clave.hashCode())%cubetas;
    }

    // ejercicio 5 
    /*Agregue una operación a la clase Diccionario<K,V> programada en el ejercicio 3 con la siguiente signatura:
    Iterable<Entry<K,V>> eliminarTodas(K c,V v) throws InvalidKeyException. Este método debe eliminar del
    diccionario todas aquellas entradas con clave c y valor v. Retorna un iterable con todas las entradas
    eliminadas */

    // el tiempo de ejecuccion es O(N) porque el escenario mas malo es que el diccionario tenga todas entradas con c y v y deba eliminar N entradas
    public Iterable<Entry<K,V>> eliminarTodas(K c, V v) throws InvalidKeyException{
            PositionList<Entry<K,V>> eliminadas= new Lista<>();
            if(c!=null){
                for(Entry<K,V> entrada: this.entries()){
                    if(entrada.getValue().equals(v) && entrada.getKey().equals(c)){
                        this.remove(entrada);
                        eliminadas.addLast(entrada);
                    }
                }
            }else{
                throw new InvalidKeyException("Key invalida en eliminartODAS");
            }
    
    return eliminadas;
    }
}
