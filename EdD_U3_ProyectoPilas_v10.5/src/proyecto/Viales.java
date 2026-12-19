/*
Equipo ARC:
    Fernando Ivan Delgado Jimenez - 23550321
    Carlos Villalobos Gonzalez - 23550322    
    Edwin David Morales Guevara - 23550323
    
--- Grupo: C
--- Fecha: 08/10/2024
--- Estructura de Datos: Proyecto - Pilas
 */
package proyecto;

import java.util.ArrayList;

/*
Clase generica Viales (Pila): en la se definen las operaciones de la pila (Los frascos/viales) y 
los elementos que puede almacenar (Botones en este caso).
 */
class Viales<T> {

    private ArrayList<T> vial; //Lista de frascos
    private int peak; //Capacidad actual del frasco
    private int maxCapacity; //Capacidad maxima de elementos por frasco
    private int numberOfVial; //Index del frasco.

    //Constructor de la clase
    public Viales(int size, int number) {
        vial = new ArrayList<>();
        peak = 0; //La capacidad inicial de cada frasco es 0
        maxCapacity = size;
        numberOfVial = number;
    }

    //Metodo que regresa el elemento del frasco en determinado index.
    public T getElement(int index) {
        return vial.get(index);
    }

    //Metodo que regresa el numero de frasco.
    public int getNumberOfVial() {
        return numberOfVial;
    }

    //Operacion de la pila que devuelve el elemento en la cima sin eleminiarlo.
    public int getPeak() {
        return peak;
    }

    //Operacion de la pila que incrementa la cima.
    public void incrementPeak() {
        peak++;
    }

    //Operacion de la pila que disminuye la cima.
    public void decreasePeak() {
        if (!isEmpty()) {
            peak--;
        }
    }

    //Operacion push() en los frascos no-llenos, en los que se ingresa un elemento.
    public void fill(T liquid) {
        if (!isFill()) {
            vial.add(liquid);
        }
    }

    //Operacion pop() que remueve el elemento en la cima de la pila, siempre y cuando la pila no este vacia.
    public void remove() {
        if (!isEmpty()) {
            vial.removeLast();
        }
    }

    //Metodo que obtiene un booleano true si la cima de la pila se encuentra en la capacidad maxima de la misma.
    public boolean isFill() {
        return peak == maxCapacity;
    }

    //Metodo que obtiene un booleano true cuando la pila esta vacia.
    public boolean isEmpty() {
        return peak == 0;
    }

}
