/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author Kevin
 */
public class ConversionMoneda {
    private double tipoCambioEU, tipoCambioUSD, colones;

    public ConversionMoneda (){
        tipoCambioEU=528.90;
        tipoCambioUSD=454.40;
        colones=0.0;
        Banco ();
    }
    
    public void Banco (){
        int caja =0;
        caja=Integer.parseInt(JOptionPane.showInputDialog("Conversion de Divisas"+"\n1.A DOLARES"+"\n2.A EUROS"+"\n0. SALIR"));
        switch (caja){
            case 1 -> {
                colones=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto en colones a convertir: "));
                double cambio=0.0;
                cambio=colones/tipoCambioUSD;
                JOptionPane.showMessageDialog(null,"El monto en dolares es de: "+cambio);
            }
            case 2 -> {
                colones=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el monto en colones a convertir: "));
                double cambio=0.0;
                cambio=colones/tipoCambioEU;
                JOptionPane.showMessageDialog(null,"El monto en dolares es de: "+cambio);
            }
            case 0 -> JOptionPane.showMessageDialog(null,"TEN UN LINDO DIA");
            default -> JOptionPane.showMessageDialog(null,"OPCION NO DISPONIBLE");
        }
    }
    
}
