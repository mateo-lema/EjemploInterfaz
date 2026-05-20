/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemplointerfaz.Clases;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author mateo
 */
public class InterrupcionesDeAccion implements ActionListener{

    @Override
    public void actionPerformed(ActionEvent e) {
        Component componente = (Component) e.getSource();
        String accionRealizada = e.getActionCommand();
        System.out.println("Componente: " + componente.getName());
        System.out.println("Suceso: " + accionRealizada);
        System.out.println();
    }

    
}
