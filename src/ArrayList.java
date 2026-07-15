import java.util.Iterator;

// Clase ArrayList generica.   //Recuerden implementar todos los métodos en ArrayList.
// E representa el tipo de dato que guardara la lista.
// Implementa la interfaz Lista<E>.
public class ArrayList<E> implements Lista<E> {
    // Tamanio maximo inicial por defecto del arreglo
    private static final int MAX = 5;
    private int indice = 0;
    private Object[] datos = null; 


    public ArrayList() {
        this(MAX);
    }

    public ArrayList(int tam) {

        if (tam < 0) {
            throw new IllegalArgumentException();
        }

        datos = new Object[tam];
    }

    private void asegurarGC() {
        for (int i = 0; i < datos.length; i++) {
            datos[i] = null;
        }
    }

    @Override
    public void agregarFinal(E e) {
        Object[] aux = null;
        if (!(indice < datos.length - 1)) {
            aux = new Object[datos.length + datos.length / 2];
            System.arraycopy(datos, 0, aux, 0, datos.length);
            asegurarGC();
            datos = aux;
        }
        datos[indice] = e;
        indice++;
    }
    @Override
    public void agregarElemento(E e){
        agregarFinal(e);
    }
    @Override
    public void agregarInicio(E e) {

        Object[] auxobj = null;

        System.out.println(indice);

        if (indice < datos.length - 1) {
            System.arraycopy(datos, 0, datos, 1, indice + 1);
        } else {
            auxobj = new Object[datos.length + datos.length / 2];
            System.arraycopy(datos, 0, auxobj, 1, datos.length);
            asegurarGC();
            datos = auxobj;
        }
        datos[0] = e;
        indice++;
    }

    // Agrega un elemento en una determinada posicion.
    @Override
    public void agregarPosicion(E e, int posicion) {
        if (posicion < 0 || posicion > indice) {
            throw new IndexOutOfBoundsException("Posicion invalida: " + posicion);
        }

        Object[] aux = null;

        if (indice < datos.length - 1) {
            System.arraycopy(datos, posicion, datos, posicion + 1, indice - posicion);
        } else {
            aux = new Object[datos.length + datos.length / 2];
            System.arraycopy(datos, 0, aux, 0, posicion);
            System.arraycopy(datos, posicion, aux, posicion + 1, indice - posicion);
            asegurarGC();
            datos = aux;
        }

        datos[posicion] = e;
        indice++;
    }

    // Indica si la lista esta vacia.
    @Override
    public boolean esVacia() {
        return indice == 0;
    }

    // Devuelve cuantos elementos tiene la lista.
    @Override
    public int numElementos() {
        return indice;
    }

    // Limpia la lista.
    @Override
    public void limpiarLista() {

        // Reinicia el contador de elementos.
        indice = 0;

        // Borra las referencias de los objetos almacenados.
        asegurarGC();
    }

    @Override
    public Iterator<E> iterator() {

        return new Iterator<E>() {
            int i = 0;

            // Este método pregunta si todavía quedan elementos
            // por recorrer en la lista.
            @Override
            public boolean hasNext() {
                return i < indice;
            }

            // Este método devuelve el siguiente elemento de la lista.
            @Override
            public E next() {
                @SuppressWarnings("unchecked")
                E aux = (E) datos[i];
                return aux;
            }
        };
    }
    //Elimina el ultimo elemento agregado a la lista
    @Override
    public E eliminarElemento(){
        if (esVacia()){
            System.out.println("La lista ya esta vacia.");
            return null;
        }

        @SuppressWarnings("unchecked")
        E elementoEliminado = (E) datos[indice-1];
    //Guardamos una copia de el dato a eliminar
        datos[indice-1]=null;
        indice--;
        System.out.println(".(Se elimino el ultimo elemento agregado)");
        return elementoEliminado;
    }

    @Override
    public E eliminarElementoInicio(){
        if (esVacia()){
            System.out.println(".(La lista esta vacia)");
            return null;
        }
        @SuppressWarnings("unchecked")
        E elementoEliminado=(E) datos[0];
        System.arraycopy(datos, 1, datos, 0, indice-1);
        indice--;
        datos[indice]=null;
        return elementoEliminado;
    }

    @Override
    public E eliminarElementoFinal(){
        return eliminarElemento();
    }

    @Override
    public E eliminarElementoPosicion(int posicion){
        if (posicion>=indice || posicion<0){
            throw new IndexOutOfBoundsException("Posicion invalida: "+ posicion);
        }
        @SuppressWarnings("unchecked")
        E elementoEliminado= (E) datos[posicion];
            System.arraycopy(datos, posicion+1, datos, posicion, indice-posicion-1);
        indice--;
        datos[indice]=null;
        return elementoEliminado;
    }

    @Override
    public E consultar(int posicion){
        if(posicion>=indice || posicion<0){
            throw new IndexOutOfBoundsException("Posicion invalida: "+ posicion);
        }
        @SuppressWarnings("unchecked")
        E elemento= (E) datos[posicion];
        return elemento;
    }
    
    @Override
    public Object[] convertirArreglo(){
        Object[] arregloLimpio=new Object[indice];
        System.arraycopy(datos, 0, arregloLimpio, 0, indice);
        return arregloLimpio;
    }

}