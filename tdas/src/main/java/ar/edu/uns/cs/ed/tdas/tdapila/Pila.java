package ar.edu.uns.cs.ed.tdas.tdapila;

public class Pila<E> implements Stack<E> {
    private int size;
    private E[] lista;
    private int capacity;
    public Pila(int capacidad){
        capacity = capacidad;
        lista = (E[]) new Object[capacity];
        size = 0;
    }
    @Override
    public int size() {
     return this.size;  
    }

    @Override
    public boolean isEmpty() {
        boolean empty = false;
        if (size==0)
            empty = true;
        return empty;
    }

    @Override
    public E top() {
        E top=null;
        if (!this.isEmpty()){
           top= lista[size-1]; // acordate que al ser un array empezamos desde 0 , entonces el tope esta en size-1 , 1-1=0
        }
        return top;
    }

    @Override
    public void push(Object element) {
        E[] Lista_Mas_Grande = (E[]) new Object[capacity*2];
         if (element != null){
            if (this.size< this.capacity){
               this.lista[size] = (E) element;
               this.size++; 
            }else {
                expandirCapacidad();
                this.lista[size] = (E) element;
                this.size++;
            }
         }
    }
    private void expandirCapacidad() {
        E[] Lista_Mas_Grande = (E[]) new Object[capacity*2];
        for (int i = 0; i < this.size; i++) {
            Lista_Mas_Grande[i] = this.lista[i];
        }
        this.lista = Lista_Mas_Grande;
        this.capacity = capacity * 2;
    }

    @Override
    public E pop() {
        E elemento_Borrado = null;
         if(!this.isEmpty()){
             elemento_Borrado= this.lista[size-1];
            this.lista[size-1]=null;
            this.size--;
         }else{
             System.out.println("La pila esta vacia, no se puede eliminar ningun elemento");
         }
        return elemento_Borrado;
    }

    public void get(){ //metodo propio para ver los elementos que hay
    for(int j=0; j<size; j++){
      System.out.println("Elemento de la pila: " + lista[j].toString() + ", ?????");
    }
  }
}
