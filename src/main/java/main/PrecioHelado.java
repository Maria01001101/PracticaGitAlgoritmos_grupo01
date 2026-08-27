/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JOptionPane;

/**
 *
 * @author jose0
 */
public class PrecioHelado 
{
    private int tamaño;
    
    public void mostrarTamaños()
    {
        tamaño = Integer.parseInt(JOptionPane.showInputDialog("Ingrese 1 para tamaño pequeño. \n Ingrese 2 para tamaño mediano. \n Ingrese 3 para tamaño grande."));
        
        switch(tamaño)
        {
            case 1:
                JOptionPane.showMessageDialog(null, "Precio Helado Pequeño: ₡800");
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "Precio Helado Mediano: ₡1 200");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Precio Helado Grande: ₡1 600");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Numero Incorrecto, pruebe del 1 al 3");
        }
        
    }
}
