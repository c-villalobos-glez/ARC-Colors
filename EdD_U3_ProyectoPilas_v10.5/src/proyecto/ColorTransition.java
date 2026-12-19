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

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
Clase ColorTransition: Clase que proporciona una trancision al cambio de colores que hay entre los botones.
 */

public class ColorTransition {

    private static final int STEPS = 35; //Numero de milisegundos que tarda en completarse la animacion.
    private static final int DELAY = 10; //Retraso en milisegundos que tarda en ejecutarse el temporizador.
    private Timer colorTransitionTimer, whiteTransitionTimer;

    //Llama a los metodos para realizar el cambio de color en el boton inicial y final.
    public void changeColor(JButton startButton, JButton endButton) {
        Color startColor = startButton.getBackground(); //Guardar el color del boton inicial
        Color finalColor = endButton.getBackground(); //Guardar el color del boton final
        transitionToWhite(startButton, finalColor);
        transitionFromWhiteToColor(startButton, endButton, startColor);

    }

    //Metodo de transicion a color blanco del boton inicial.
    private void transitionToWhite(JButton startButton, Color finalColor) {
        Color currentColor = startButton.getBackground(); //Gurdar color en el boton inicial
        // Separar los parametros RGB.
        int red = currentColor.getRed();
        int green = currentColor.getGreen();
        int blue = currentColor.getBlue();

        //Se inicializa un temporizador de delay 10.
        colorTransitionTimer = new Timer(DELAY, new ActionListener() {
            int step = 0;

            //Caambio de color durante el tiempo de animacion. Se resta en pequeños intervalos el color del boton original. Desvanecimiento.
            public void actionPerformed(ActionEvent e) {
                if (step < STEPS) {
                    float ratio = step / (float) STEPS;
                    int newRed = (int) (red + (255 - red) * ratio);
                    int newGreen = (int) (green + (255 - green) * ratio);
                    int newBlue = (int) (blue + (255 - blue) * ratio);
                    startButton.setBackground(new Color(newRed, newGreen, newBlue));
                    step++;
                } else {
                    startButton.setBackground(finalColor); //Final color es WHITE.
                    colorTransitionTimer.stop();
                }
            }
        });
        colorTransitionTimer.start();
        startButton.setBackground(currentColor);
    }

    //Metodo de transicion del boton final al color del boton inical.
    private void transitionFromWhiteToColor(JButton startButton, JButton endButton, Color startColor) {
        Color targetColor = startButton.getBackground(); //Gurdar color en el boton inicial
        // Separar los parametros RGB.
        int targetRed = targetColor.getRed();
        int targetGreen = targetColor.getGreen();
        int targetBlue = targetColor.getBlue();

        //Se inicializa un temporizador de delay 10.
        whiteTransitionTimer = new Timer(DELAY, new ActionListener() {
            int step = 0;

            //Caambio de color durante el tiempo de animacion. Se resta en pequeños intervalos el color del boton original. Desvanecimiento.
            public void actionPerformed(ActionEvent e) {
                if (step < STEPS) {
                    float ratio = step / (float) STEPS;
                    int newRed = (int) (255 - (255 - targetRed) * ratio);
                    int newGreen = (int) (255 - (255 - targetGreen) * ratio);
                    int newBlue = (int) (255 - (255 - targetBlue) * ratio);
                    endButton.setBackground(new Color(newRed, newGreen, newBlue));
                    step++;
                } else {
                    endButton.setBackground(startColor); //Color del boton final = color del boton inicial.
                    whiteTransitionTimer.stop();
                }
            }
        });

        whiteTransitionTimer.start();
        endButton.setBackground(targetColor);
    }
}
