package ar.edu.uns.cs.ed.tdas.tdamapeo;

import ar.edu.uns.cs.ed.tdas.Entry;

public class Entrada<K,V> implements Entry<K,V>{
    protected K key;
    protected V value;
    public Entrada(K clave, V valor){
        this.key= clave;
        this.value=valor;
    }
    @Override
    public K getKey() {
       return this.key;
    }

    @Override
    public V getValue() {
        return this.value;
    }
    
    public void setKey(K claveNueva){
        this.key=claveNueva;
    }

    public void setValue(V valorNuevo){
        this.value=valorNuevo;

    }
    
}
