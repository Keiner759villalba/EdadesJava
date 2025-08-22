/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package edades;

import javax.swing.JOptionPane;

/**
 *
 * @author cristiancrakl
 */
public class Edades {

    int[] edades;
    
    public static void main(String[] args) {
       
        
        

    }
    public void agregar(int n) {
        edades = new int[n];
        for (int i = 0; i < edades.length; i++) {
            String edadIngresada = JOptionPane.showInputDialog("Ingrese la edad " + (i + 1));
            try{
               edades[i] = Integer.parseInt(edadIngresada); 
            }catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }



        }
        
    }
    
    public void editar(){
            if (edades == null || edades.length == 0) {
                JOptionPane.showMessageDialog(null, 
                    "Primero debe agregar edades antes de renombrar", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
            String iS = JOptionPane.showInputDialog("Ingrese el índice del array");
            int i = Integer.parseInt(iS)-1;


            if (i >= 0 && i < edades.length) {
                String nuevaEdadStr = JOptionPane.showInputDialog("Ingrese la nueva edad para la posición " + (i+1));
                int nuevaEdad = Integer.parseInt(nuevaEdadStr);

                edades[i] = nuevaEdad;

                

            
            
            } else {
                JOptionPane.showMessageDialog(null, "Índice fuera de rango", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void leer(){
        if (edades == null || edades.length == 0) {
                JOptionPane.showMessageDialog(null, 
                    "Primero debe agregar edades antes de eliminar", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
        }
        StringBuilder sb = new StringBuilder("Las edades registradas son:\n");
            for (int edad : edades) {
                sb.append(edad).append("\n");
        }
            
        JOptionPane.showMessageDialog(null, sb.toString(), "Edades Registradas", JOptionPane.INFORMATION_MESSAGE);
    }
    public void eliminar(){
        if (edades == null || edades.length == 0) {
                JOptionPane.showMessageDialog(null, 
                    "Primero debe agregar edades antes de eliminar", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
        }
        try {
            String iS = JOptionPane.showInputDialog("Ingrese el índice del array");
            int i = Integer.parseInt(iS)-1;


            if (i >= 0 && i < edades.length) {
                

                edades[i] = 0;
                

                

            
            
            } else {
                JOptionPane.showMessageDialog(null, "Índice fuera de rango", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }  

    }

    
}
