/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.ejemplointerfaz;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 * @author mateo
 */
public class interrupcionesDeTeclado implements KeyListener {

    @Override
    public void keyTyped(KeyEvent e) {
       System.out.print(e.getKeyChar());

        if (e.getKeyChar() == '!') {
            System.exit(0);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
       
    }

    @Override
    public void keyReleased(KeyEvent e) {
      
    }

   
    
}
