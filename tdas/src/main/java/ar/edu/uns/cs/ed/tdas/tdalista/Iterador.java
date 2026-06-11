package ar.edu.uns.cs.ed.tdas.tdalista;
import java.util.Iterator;

import ar.edu.uns.cs.ed.tdas.Position;
import ar.edu.uns.cs.ed.tdas.excepciones.BoundaryViolationException;
import ar.edu.uns.cs.ed.tdas.excepciones.EmptyListException;
import ar.edu.uns.cs.ed.tdas.excepciones.InvalidPositionException;
public class Iterador<E> implements Iterator<E> {

	protected PositionList<E> lista;
	protected Position<E> cursor;
	
	public Iterador(PositionList<E> lista) {
		this.lista=lista;
		cursor=null;
		if(!lista.isEmpty()) {
			try {
				cursor=lista.first();
			} catch (EmptyListException e) {
				e.printStackTrace();
			}
		}
	}
	
	public boolean hasNext() {
		return cursor!=null;
	}

	public E next() {
        E elemento = cursor.element();
        try {
        	if(cursor!=lista.last())
			   cursor=lista.next(cursor);
        	else cursor=null;
		} catch (EmptyListException | InvalidPositionException | BoundaryViolationException e) {
			e.printStackTrace();
		}
        return elemento;
	}

}
