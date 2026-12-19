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

import game.Final;
import java.awt.Color;
import javax.swing.JButton;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

/*
Clase Juego: Clase que se encarga de la mayoria de operaciones relacionadas con el llenado de los frascos y 
como el usuario interactua con ellos, ademas de efectuar la logica detras del videojuego
 */
public class Juego {

    //Arreglo de colores con los colores que tendran los frascos
    private Color[] colorList = new Color[]{Color.BLUE, Color.YELLOW, Color.RED, Color.GREEN, Color.CYAN, Color.ORANGE};
    private Viales<JButton>[] vialList; //Arreglo de viales que contiene los botones en los viales en cada nivel

    private int maxCapacity; //Cantidad maxima de colores que hay en un frasco. (5).
    private int numberVials; //Cantidad de frascos que hay. (Segun sea el nivel).
    int contMovs = 0; //Contador que registra la cantidad de movimientos realizados por el usuario
    private ArrayList<JButton> buttonList = new ArrayList<>(); //Lista de los botones que contiene el nivel
    private ColorTransition trans = new ColorTransition(); //Instancia a la clase ColorTransition.

    //Constructor de la clase
    public Juego(int maxCapacity, int numberColors) {
        this.maxCapacity = maxCapacity;
        this.numberVials = numberColors + 1;
        vialList = new Viales[numberVials];

        //Lista de los viales disponibles en el nivel
        for (int i = 0; i < numberVials; i++) {
            vialList[i] = new Viales<>(maxCapacity, i);
        }
    }

    //Constructor de la lista de botones
    public void setButtonList(ArrayList<JButton> buttonList) {
        this.buttonList = buttonList;
    }

    /*
    Metododo que "Llena" los frascos con el liquido. Realiza la operacion push() del stack. 
    Aleatoriamente obtiene un frasco y le manda un color a un boton de la lista de botones contenida en vialList, 
    que contiene la posicion de cada botones.
    Representa una Pila, debido a que identifica si la pila aun no ha superado su maxima capacidad, 
    que en ese caso, se le podra asignar un color del conjunto, siempre y cuando no este agotado, 
    color que es obtenido mediante la lista de colores.
     */
    public void fillVials() {
        int numberColors = numberVials - 1; //Cantidad de colores diferentes que hay en el nivel.

        //Asignar la posicion de la lista de los botones en la lista de los frascos, cuidando la capacidad maxima de cada frasco.
        int JButtonPosition = 0;
        for (int i = 0; i < numberVials; i++) {
            for (int j = 0; j < maxCapacity; j++) {
                //Insertar el boton en la lista de los frascos mediante el metodo fill(), que evalua la capacidad de cada frasco.
                vialList[i].fill(buttonList.get(JButtonPosition));
                JButtonPosition++;
            }
        }

        /*
        Asignar un color de la lista de colores a los botones en la lista, 
        mientras el color no se encuentre agotado y el frasco no este lleno.
         */
        for (int i = 0; i < numberColors; i++) { //3
            for (int j = 0; j < maxCapacity; j++) { //5
                int num = (int) (Math.random() * numberVials); //Seleccion de un frasco aleatorio
                if (!vialList[num].isFill()) {
                    /*
                    Llamada a la operacion "push()" (fillColors()). Evalua la capacidad del frasco para obtener un nuevo color
                    y se ingresa en la posicion marcada por la cima de la pila.
                     */
                    fillColors(vialList[num], colorList[i]);
                } else {
                    //Condicion que evita que avance el ciclo hasta que el color [i] se haya agotado por completo.
                    j--;
                }
            }
        }
        //Metodo que baraja los colores ingresados en los frascos.
        mixVials();
    }

    //Metodo push(). Evalua la capacidad del frasco e ingresa un color al boton de la posicion correspondiente a la cima de la pila.
    private void fillColors(Viales<JButton> vial, Color color) {
        if (!vial.isFill()) {
            JButton button = vial.getElement(vial.getPeak()); //Obtener boton.
            button.setBackground(color); //Cambiar color del boton.
            vial.incrementPeak(); //Metodo que incrementa la cima.
        }
    }

    //Metodo que baraja los colores en los frascos.
    public void mixVials() {
        //Ciclo que se recorre en funcion de la cantidad de frascos.
        for (int i = 0; i < numberVials; i++) {
            //Metodo que mezcla los colores.
            shuffle(vialList[i]);
        }
    }

    //Metodo que obtiene los colores, los mezcla y los vuelve a asignar.
    public void shuffle(Viales<JButton> array) {
        ArrayList<Color> colors = new ArrayList<>(); //Lista de los colores de los frascos.

        //Recorrer el frasco en funcion a su cima.
        for (int i = 0; i < array.getPeak(); i++) {
            //Añadir el color del boton en el frasco correspondiente a la lista de colores.
            colors.add(array.getElement(i).getBackground());
        }

        //Algoritmo que mezcla los elementos de la lista.
        Collections.shuffle(colors);

        //Ciclo que reescribe el color en los botones por el nuevo obtenido mediante suffle().
        for (int i = 0; i < colors.size(); i++) {
            array.getElement(i).setBackground(colors.get(i));
        }
    }

    //Metodo que realiza el movimiento de color entre los frascos seleccionados.
    public void transferLiquid(JButton topInitButton, JButton topFinalButton, JTextArea Consola1) {
        contMovs++; //Contador de movimientos aumentando cada que se realiza un movimiento.

        //Encontrar el frasco donde se encuentra el boton inicial y final.
        Viales<JButton> initVial = findVialByButton(topInitButton);
        Viales<JButton> finalVial = findVialByButton(topFinalButton);

        //Encontrar el boton inicial y final dentro de los frascos obtenidos mediante findVialByButton().
        topInitButton = initVial.getElement(initVial.getPeak() - 1);
        topFinalButton = finalVial.getElement(finalVial.getPeak());

        Color colorInicial = topInitButton.getBackground(); //Obtener el color del boton inicial.

        //Reducir la cima en el frasco inicial e incrementarla en el frasco final
        initVial.decreasePeak(); //Operacion pop() de la pila (Frasco).
        finalVial.incrementPeak(); //Operacion push() de la pila (Frasco).

        //Llamada al metodo que realiza el cambio de color entre los botones.
        trans.changeColor(topInitButton, topFinalButton);

        //Imprimir mensaje en la consola con el numero de movimiento, el frasco inicial y el final.
        Consola1.append("Movimiento " + contMovs + " : (pop)      Frasco " + (initVial.getNumberOfVial() + 1) + " ----> " + (finalVial.getNumberOfVial() + 1) + "     (push)\n");

        //Metodo que revisa el estado del juego y si este se considera una victoria.
        checkVictory(Consola1);

    }

    //Metodo que devuelve el vial en el que se encuentra un determinado boton.
    public Viales<JButton> findVialByButton(JButton button) {
        //Ciclo que recorre los frascos
        for (Viales<JButton> vial : vialList) {
            //Ciclo que recorre los elementos del frasco
            for (int i = 0; i < maxCapacity; i++) {
                //Si el boton buscado se encuentra en el frasco, este se devuelve.
                if (vial.getElement(i).equals(button)) {
                    return vial;
                }
            }
        }
        return null;
    }

    //Metodo que busca si en el frasco existe un boton valido que puede considerarse como boton inicial
    public boolean checkInitButton(JButton initButton) {
        Viales<JButton> vial = findVialByButton(initButton);
        return !vial.isEmpty();
    }

    /*
    Metodo que identifica si el boton seleccionado como boton final es valido 
    (Si no es el mismo frasco de origen o si no esta lleno el frasco que recibe el movimiento).
     */
    public boolean checkFinalButton(JButton initButton, JButton finalButton) {
        Viales<JButton> vial = findVialByButton(finalButton);
        Viales<JButton> initvial = findVialByButton(initButton);
        return !vial.equals(initvial) && !vial.isFill();
    }

    //Metodo que identifica en cada movimiento si se cumplen las codiciones de victoria.
    public boolean checkVictory(JTextArea Consola1) {
        boolean allVialsFilled = true; //Frascos llenos con al menos un color.
        boolean emptyVialFound = false; //1 frasco vacio.

        //Ciclo que recorre los frascos e identifica si alguno de ellos esta vacio.
        for (int i = 0; i < numberVials; i++) {
            if (vialList[i].isEmpty()) {
                emptyVialFound = true;
                continue;
            }

            //Se comprueba si los demas frascos estan totalmente llenos.
            if (!vialList[i].isFill()) {
                allVialsFilled = false;
                break;
            }

            //Se obtiene el color de los botones en cada frasco
            Color color = vialList[i].getElement(0).getBackground();
            //Ciclo que identifica que el color de todos los botones en un frasco sea el mismo.
            for (int j = 1; j < maxCapacity; j++) {
                if (j < vialList[i].getPeak() && !vialList[i].getElement(j).getBackground().equals(color)) {
                    allVialsFilled = false;
                    break;
                }
            }
        }

        //Se devuelve checkVictory = true si se encuentra un frasco vacio y los demas estan llenos correctamente.
        if (allVialsFilled && emptyVialFound) {

            //Se llama al JFrame Final como simbolo de victoria y se cierra el nivel actual.
            Final ffinal = new Final();
            ffinal.setVisible(true);
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(Consola1);
            if (currentFrame != null) {
                currentFrame.dispose();
            }

            //Victoria
            return true;
        } else {
            return false;
        }
    }
}
