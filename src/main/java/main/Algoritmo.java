/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author blood
 */
public class Algoritmo {
    private int horas;
    private int extra;
    
    public void Solicitar(){
        horas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese las horas de trabajo: "));
        
        if(horas > 40){
            extra=horas-40;
            JOptionPane.showMessageDialog(null, "Su horario supera las 40 horas. \n Hotas extra: "+extra);
        }
    }
    
}
