/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author Arl-UCR
 */
public class NumMenor {

    private int num1, num2;

    public void Solicitar() {
        num1 = Integer.parseInt(JOptionPane.showInputDialog("Digite el primer numero"));
        num2 = Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo numero"));
    }//fin solicitar

    public void Mostrar() {
        if (num1 < num2) {
            JOptionPane.showMessageDialog(null, "El primer numero es menor");
        }//fin if
        else if (num1 > num2) {
            JOptionPane.showMessageDialog(null, "El segundo numero es menor");
        }//fin else if
        else {
            JOptionPane.showMessageDialog(null, "Ambos numeros son iguales");
        }//fin else
    }//fin mostrar
}
