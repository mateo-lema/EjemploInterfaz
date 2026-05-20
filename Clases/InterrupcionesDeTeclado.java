/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemplointerfaz.Clases;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 *
 * @author mateo
 */
public class InterrupcionesDeTeclado extends KeyAdapter {
    
    public void KeyTyped(KeyEvent e){
        System.out.print(e.getKeyChar());
        if(e.getKeyChar()=='*'){
            System.exit(0);
        }         
    }
    
}
