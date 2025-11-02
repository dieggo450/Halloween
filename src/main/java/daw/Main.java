package daw;

import java.util.Random;
import java.util.Scanner;

import javax.swing.JOptionPane;
//Prueba para modificar
//Segunda prueba
//Tercera prueba.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random numAleatorio = new Random();
        JOptionPane.showMessageDialog(null, "Bienvenido a la casa del terror:  ");
        int num = numAleatorio.nextInt(1, 3);
        String respuesta = "";
        final String respuesta1 = "si";
        final String respuesta2 = "no";
        final String respuesta3 = "biblioteca";
        final String respuesta4 = "salon";
        final String respuesta5 = "despensa";
        final String respuesta6 = "pasillo";
        int num2 = numAleatorio.nextInt(1, 21);
        int numAcertado = 0;
        boolean salir = false;
        do {
            switch (num) {
                case 1:// Esta es la ventana

                    JOptionPane.showMessageDialog(null, "Estas a punto de cruzar la ventana embrujada: ");
                    // Le decimos al usuario si desea entrar o prefiere salir
                    do {
                        respuesta = JOptionPane.showInputDialog("¿Quieres seguir jugando, o tienes miedo?: (si/no)");

                    } while (!respuesta.equalsIgnoreCase(respuesta1) && !respuesta.equalsIgnoreCase(respuesta2));
                    if (respuesta.equalsIgnoreCase(respuesta1)) {
                        JOptionPane.showMessageDialog(null, "Estás a punto de adentrarte a la ventana taaaal: ");
                        do {
                            JOptionPane.showInputDialog(
                                    "¿Qué dirección quieres tomar puerta de despensa o puerta al pasillo?");
                        } while (!respuesta.equalsIgnoreCase(respuesta5) && !respuesta.equalsIgnoreCase(respuesta6));
                        // Teniendo en cuenta lo que elija el usuario será una cosa u otra.
                        if (respuesta.equalsIgnoreCase(respuesta5)) {
                            JOptionPane.showInputDialog("En la despensa te espera la muerte.");
                            break;// Aqui sales del switch y vuelves al inicio del juego.
                        }
                        JOptionPane.showInputDialog(
                                "Hay una puerta al final del pasillo. Qué suerte estás teniendo, por ahora...");
                        JOptionPane.showInputDialog(
                                "Abres la puerta al final del pasillo y aparece un demonio que te obliga a jugar con él: ");
                        // Creammos el random del demonio.
                        num2 = numAleatorio.nextInt(1, 21);
                        for (int i = 0; i < 3; i++) {
                            String numDemonio = JOptionPane.showInputDialog("Adivina el numero o muere: ");
                            numAcertado = Integer.parseInt(numDemonio);
                            if (numAcertado == num2) {
                                JOptionPane.showInputDialog("Enhorabuena has derrotado al demonio y bla bla bla:");
                                return;
                            }
                        }
                    }
                    break;// Se sale porque ha elegido no.

                case 2:// Esta es la puerta

                    JOptionPane.showMessageDialog(null, "Estas a punto de cruzar la puerta maldita:");
                    do {
                        respuesta = JOptionPane.showInputDialog("¿Quieres seguir jugando, o tienes miedo?: (si/no)");

                    } while (!respuesta.equalsIgnoreCase(respuesta1) && !respuesta.equalsIgnoreCase(respuesta2));
                    if (respuesta == "si") {
                        JOptionPane.showMessageDialog(null, "Estás a punto de adentrarte por la puerta: ");
                        do {
                            JOptionPane.showInputDialog("¿Qué dirección quieres tomar biblioteca o salon?");
                        } while (!respuesta.equalsIgnoreCase(respuesta3) && !respuesta.equalsIgnoreCase(respuesta4));
                        // Teniendo en cuenta lo que elija el usuario será una cosa u otra.
                        if (respuesta == respuesta3) {
                            JOptionPane
                                    .showInputDialog("Te tropiezas con la alfonbra y te partes la nuca, estás muerto");
                            break;// Aqui sales del switch y vuelves al inicio del juego.
                        }
                        JOptionPane.showInputDialog(
                                "Has encontrado una llave en el salón. Qué suerte estás teniendo, por ahora...");
                        // Esto se muestra si continua. Es decir respuesta == respuesta4.
                        // Creammos el random del demonio.
                        JOptionPane
                                .showInputDialog("Te encuentras al demonio con el que tienes que jugar a su juego: ");
                        num2 = numAleatorio.nextInt(1, 21);
                        for (int i = 0; i < 3; i++) {
                            String numDemonio = JOptionPane.showInputDialog("Adivina el numero o muere: ");
                            numAcertado = Integer.parseInt(numDemonio);
                            if (numAcertado == num2) {
                                JOptionPane.showInputDialog("Enhorabuena has derrotado al demonio y bla bla bla:");
                                return;
                            }
                        }

                    }

            }
        } while (!salir);

    }
}