package ar.edu.uns.cs.ed.tdas.tdacolaconprioridad;

import java.util.Comparator;

public class comparador<K> implements Comparator<K> {

    @Override
    public int compare(K o1, K o2) {
      return ((Comparable<K> )o1).compareTo(o2);
    }
    
}
