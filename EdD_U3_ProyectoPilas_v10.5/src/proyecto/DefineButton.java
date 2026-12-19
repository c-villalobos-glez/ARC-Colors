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

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/*
Clase DefineButton: Clase que se encarga de localizar y efectuar los metodos relacionados con la interaccion que hay entre 
el usuario y los botones. En esta clase se definen tambien otras operaciones para la interfaz.
 */
public class DefineButton {

    private ArrayList<JButton> buttonList; //Definir la lista de botones que hay en la interfaz
    private Juego juego; //Instanciar la clase juego
    private JButton initButton; //Boton inicial (pop)
    private JButton finalButton; //Boton final (push)
    private JTextArea consola1; //JTextArea de las operaciones.

    //Constructor para los parametros de la clase.
    public DefineButton(Juego juego, JTextArea Consola1) {
        this.juego = juego;
        this.buttonList = new ArrayList<>();
        this.initButton = null;
        this.finalButton = null;
        this.consola1 = Consola1;
    }

    //Metodo que recorre, localiza e inserta los botones en un ArrayList de botones.
    public void setButtonList(JPanel[] panels) {
        for (JPanel panel : panels) {
            for (Component component : panel.getComponents()) {
                if (component instanceof JButton) {
                    JButton button = (JButton) component;
                    buttonList.add(button); //Agregar el boton a la lista.
                    button.setBackground(Color.WHITE); //Configurar los botones en la lista con el color WHITE.
                    button.addActionListener(new ButtonClickListener()); //Agregar evento para la accion de presionar el boton.
                }
            }
        }
        juego.setButtonList(buttonList); //Pasar la lista de botones a la clase juego (Setter).
    }

    //Metodo que reestablece el valor del boton inicial seleccionado y el boton final seleccionado a nulo
    public void clearButtons() {
        initButton = null;
        finalButton = null;
    }

    //Metodo que detecta el click de un boton
    private class ButtonClickListener implements ActionListener {

        @Override
        //Metodo que asigna hace operaciones en funcion al boton inical presionado y a boton final.
        public void actionPerformed(ActionEvent e) {
            JButton clickedButton = (JButton) e.getSource(); //Variable que detecta el boton presionado

            // Si initButton es null, asignamos el primer boton presionado.
            if (initButton == null) {
                initButton = clickedButton;
                //Verifica si el boton inicial es valido (Si no esta vacio dentro del frasco correspondiente).
                if (!juego.checkInitButton(initButton)) {
                    initButton = null;
                }
            } // Si initButton ya tiene un valor, asignamos finalButton.
            else if (finalButton == null) {
                finalButton = clickedButton;
                //Verifica que el boton final sea valido (Que no sea el mismo fraso y que no este lleno).
                if (juego.checkFinalButton(initButton, finalButton)) {
                    juego.transferLiquid(initButton, finalButton, consola1); //Mueve el liquido (color) entre los frascos seleccionados.
                    juego.checkVictory(consola1); //Verifica si se cumplen las condiciones de victoria.
                    clearButtons();
                } else {
                    imprimirError(consola1);
                    finalButton = null; //Si el boton final no es valido, se reestablece el estado del boton final para que se pueda seleccionar uno nuevo.
                }
            }
        }
    }

    //Metodo que imprime en el JTextArea
    public void imprimirAyuda(JTextArea Consola1) {
        Consola1.append("Colores Mezclados!!!\n");
    }

    //Metodo que imprime en el JTextArea cuando se detecta un error al analizar los frascos y el movimiento del usuario.
    public void imprimirError(JTextArea Consola1) {
        Viales<JButton> vial = juego.findVialByButton(finalButton); //Se instancia el frasco que contiene el boton seleccionado
        //Identifica si el frasco esta lleno.
        if (vial.isFill()) {
            Consola1.append("El frasco esta lleno         ˇ-ˇ \n");
            //Devuelve un error generico.
        } else {
            Consola1.append("El frasco es el mismo      '-' \n");
        }
    }
}
