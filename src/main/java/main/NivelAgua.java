/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author aaron
 */
import javax.swing.JOptionPane;
public class NivelAgua 
{
    //Inicialización
    private int porcentajeAgua;
    
    //Metodo de solicitud
    public void solicitarPorcentaje()
    {
        porcentajeAgua=Integer.parseInt(JOptionPane.showInputDialog("=========================================\n                            TANQUE DE AGUA\nDigite el porcetaje de agua que el tanque necesita\n========================================="));
        
        if(porcentajeAgua<30)
        {
            JOptionPane.showMessageDialog(null,"El nivel de agua que ha depositado es bajo");
        }
        else if (porcentajeAgua>30 && porcentajeAgua<69)
                {
                    JOptionPane.showMessageDialog(null, "El nivel de agua que ha depositado es medio");
                }
        else
        {
            JOptionPane.showMessageDialog(null,"El nivel de agua que ha depositado es alto");
        }
    }
}
