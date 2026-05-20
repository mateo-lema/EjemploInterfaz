/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemplointerfaz.Clases;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

/**
 *
 * @author mateo
 */
public class InterrupcionesDeVentana implements WindowListener{

    @Override
    public void windowOpened(WindowEvent e) {
        System.out.println("Ventana"+e.getWindow().getName()+"Abierta");
    }

    @Override
    public void windowClosing(WindowEvent e) {
        System.out.println("Si pulsas aqui se cierra la ventana");
        System.exit(0);
       
    }

    @Override
    public void windowClosed(WindowEvent e) {
        System.out.println(" Ventana"+ e.getWindow().getName()+"Cerrada ");
        
    }

    @Override
    public void windowIconified(WindowEvent e) {
        System.out.println("Ventana " + e.getWindow().getName() + " minimizada");
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        System.out.println("Ventana " + e.getWindow().getName()+ " restaurada");   
    }

    @Override
    public void windowActivated(WindowEvent e) {
        System.out.println(" Ventana"+ e.getWindow().getName());
        
        
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        System.out.println("ventana"+ e.getWindow().getName()+"Desactivada fuera de uso");
        
    }
    
    
    
}
