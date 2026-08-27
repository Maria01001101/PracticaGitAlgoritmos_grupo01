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
public class ConversionMoneda {
    private double tipoCambioEU, tipoCambioUSD, colones;
    
    public ConversionMoneda(){
        tipoCambioEU=528.90;
        tipoCambioUSD=454.40;
        colones=0.0;
        Banco ();
    }
    }
    public void Banco(){
       int caja=0;
       caja=Integer.parseInt(JOptionPane.showInternalInputDialog("Conversion de Divisas"+"\n1. A DOLARES"+"\n2. A EUROS"+"\n0. SALIR"));
       switch(caja){
           case 1:
           break;
           case 2:
           break;
           case 0:
           break;
           default:
       }
    }
}
