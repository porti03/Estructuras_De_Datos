package ar.edu.uns.cs.ed.tdas.tdamapeo;

import java.security.InvalidKeyException;
import java.util.Iterator;

import ar.edu.uns.cs.ed.tdas.Entry;
import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.tdalista.Lista;
import ar.edu.uns.cs.ed.tdas.tdalista.PositionList;

public class MapHashAbierto<K,V> implements Map<K,V>{
   protected int cubetas;
    protected int size ;
    protected PositionList<Entry<K,V>> [] arreglo;

    public MapHashAbierto(){
        this.size=0;
        this.cubetas= 13;
        arreglo= (PositionList<Entry<K, V>>[])new PositionList[cubetas];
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
      boolean vacia=true;
      if(this.size>0){
            vacia=false;
      }
      return vacia;
    }

    @Override
    public V get(K key) throws InvalidKeyException {
        V valorEncontrado=null;
        int bucket= hash(key);
        boolean encontre=false;
        Iterator<Entry<K,V>> ite=this.arreglo[bucket].iterator();
        if (key==null) {
            throw new InvalidKeyException("Key es invalida en get");
        }else{
            while(ite.hasNext() && !encontre){
                Entry<K,V> Actual= ite.next();
                if(Actual.getKey().equals(key)){
                    valorEncontrado=Actual.getValue();
                    encontre=true;
                }
            }
        }
        return valorEncontrado;
    }


    @Override
    public V put(K key, V value) throws InvalidKeyException {
       V valorRetornado=null;
       boolean encontrada=false;
       int cubeta= hash(key);
       Iterator<Entry<K,V>> ite= this.arreglo[cubeta].iterator();
       if(key ==null){
            throw new InvalidKeyException("Key invalida en put");
       }else{
             while(ite.hasNext() && !encontrada){
                Entrada<K,V> actual= (Entrada<K, V>) ite.next();
                if(actual.getKey().equals(key)){
                    encontrada=true;
                    valorRetornado=actual.getValue();
                    actual.setValue(value);
                }
            }
            if(!encontrada){
                Entrada<K,V> nuEntrada= new Entrada<K,V>(key, value);
                arreglo[cubeta].addLast(nuEntrada);
                size++;
            }
        }
       return valorRetornado;
    }

    @Override
    public V remove(K key) throws InvalidKeyException {
        V valorEncontrado=null;
        boolean encontrada=false;
        int cubeta= hash(key);
        Iterator<Position<Entry<K,V>>> ite=this.arreglo[cubeta].positions().iterator();
        if(key!=null){
            while (ite.hasNext() && !encontrada) {
                    Position<Entry<K,V>> actual= ite.next();
                    if(actual.element().getKey().equals(key)){
                        encontrada=true;
                        valorEncontrado=actual.element().getValue();
                        arreglo[cubeta].remove(actual);
                        size--;
                    }
            }
        }else{
                throw new InvalidKeyException("key invalida en remove");
        }
        return valorEncontrado;
    }

    @Override
    public Iterable keys() {
       PositionList<K> key= new Lista<K>();
		for(int i=0;i<cubetas;i++) {
			for(Entry<K, V> elem:arreglo[i]) {
				if(elem!=null)
					key.addLast(elem.getKey());
			}
		}
		return key;
    }

    @Override
    public Iterable values() {
       PositionList<V> value= new Lista<V>();
		for(int i=0;i<cubetas;i++) {
			for(Entry<K, V> elem:arreglo[i]) {
				if(elem!=null)
					value.addLast(elem.getValue());
			}
		}
		return value;
    }

    @Override
    public Iterable entries() {
       PositionList<Entry<K,V>> entrada= new Lista<Entry<K,V>>();
       for(int i=0; i<cubetas;i++){
            for(Entry<K,V> ent: arreglo[i]){
                if(ent!=null){
                    entrada.addLast(ent);
                }
            }
       }
       return entrada;
    }
    private int hash(K clave){

        return Math.abs(clave.hashCode())%cubetas;
    }   
}
