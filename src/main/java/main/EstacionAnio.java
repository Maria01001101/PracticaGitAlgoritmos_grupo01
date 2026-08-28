/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author TI-IN
 */
public class EstacionAnio {
    private int estacion;
    
    public void verEstaciones(){
    estacion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numéro: "));
    
    switch (estacion){
        case 1:
            JOptionPane.showMessageDialog(null,"Estamos en verano, tiempo de ir a la playa!");
            break;
        case 2:
            JOptionPane.showMessageDialog(null,"Estamos en otoño, es hora de jugar con las hojas!");
            break;
        case 3: 
            JOptionPane.showMessageDialog(null,"Estamos en invierno, a descansar en casa!");
        case 4:
            JOptionPane.showMessageDialog(null,"Estamos en primavera, perfecto para un picnic!");
        default:
            JOptionPane.showMessageDialog(null,"Has ingresado un número incorrecto");
    }
    }
}
