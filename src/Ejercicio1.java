import javax.swing.*;

public class Ejercicio1 {
    static void main(String[] args) {


        int [] puntos = new int[3];
        puntos[0] = Integer.parseInt(JOptionPane.showInputDialog("ingrese sus puntos del nivel"));
        puntos[1] = Integer.parseInt(JOptionPane.showInputDialog("ingrese los puntos del nivel"));
        puntos[2] = Integer.parseInt(JOptionPane.showInputDialog("ingrese los puntos del nivel"));

        for ( int i = 0; i < 3; i++) {

            if ( puntos[i] >= 80) {

                JOptionPane.showMessageDialog(null, "el numero de puntos = " + puntos[i] + " puede avanzar de mundo");

            }else{
                JOptionPane.showMessageDialog(null, "el nuemero de puntos = " + puntos[i] + " es insuficiente no puede avanzar de mundo");
            }
        }
    }
}



