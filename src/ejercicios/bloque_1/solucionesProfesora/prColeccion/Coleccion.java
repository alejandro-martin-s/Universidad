package ejercicios.bloque_1.solucionesProfesora.prColeccion;

public interface Coleccion<T> extends Iterable<T>{
    /**
     *
     * @return número de elementos de la colección
     */
    public int size();

    /**
     *
     * @param elem
     * @return si elem está en la colección
     */
    public boolean contains(T elem);

    /**
     *
     * @param elem
     * @return el número de veces que elem está en la colección
     */
    public int count(T elem);

    /**
     *
     * @param elem
     * añade elem a la colección
     */
    public void add(T elem);

    /**
     *
     * @param elems
     * añade elems a la colección
     */
    public default void add(T... elems){
        for (T elem:elems){
            add(elem);
        }
    }
    /**
     * @param c
     * añade todos los elementos de c a la colección
     */
    public  void addAll(Coleccion<T> c);

    /**
     *
     * @param elem
     * elimina una aparición de elem de la colección
     */
    public void remove(T elem);

    /**
     *
     * @param c
     * elimina de this todos los elementos de c (teniendo en cuenta las repeticiones)
     */
    public  void removeAll(Coleccion<T> c);

    /**
     * vacía la colección
     */
    public void clear();

    /**
     *
     * @return un elemento de la coleccion
     */
    public T get();

    /**
     *
     * @return un array con los elementos de la colección
     */
    public Object[] toArray();
}
