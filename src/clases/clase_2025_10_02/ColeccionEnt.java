package clases.clase_2025_10_02;

public interface ColeccionEnt {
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
    public boolean contains(int elem);

    /**
     *
     * @param elem
     * @return el número de veces que elem está en la colección
     */
    public int count(int elem);

    /**
     *
     * @param elem
     * añade elem a la colección
     */
    public void add(int elem);

    /**
     * @param c
     * añade todos los elementos de c a la colección
     */
    public  void addAll(ColeccionEnt c);

    /**
     *
     * @param elem
     * elimina una aparición de elem de la colección
     */
    public void remove(int elem);

    /**
     *
     * @param c
     * elimina de this todos los elementos de c (teniendo en cuenta las repeticiones)
     */
    public  void removeAll(ColeccionEnt c);

    /**
     * vacía la colección
     */
    public void clear();

    /**
     *
     * @return un elemento de la coleccion
     */
    public int get();

}