/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.ejemplointerfaz;
import ec.edu.ups.ejemplointerfaz.Clases.EsquemaRaton;
import ec.edu.ups.ejemplointerfaz.Clases.InterrupcionesDeAccion;
import ec.edu.ups.ejemplointerfaz.Clases.InterrupcionesDeElemento;
import ec.edu.ups.ejemplointerfaz.Clases.InterrupcionesDeEnfoque;
import ec.edu.ups.ejemplointerfaz.Clases.InterrupcionesDeRaton;
import ec.edu.ups.ejemplointerfaz.Clases.InterrupcionesDeVentana;
import ec.edu.ups.ejemplointerfaz.Clases.MiVentana;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.Point;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author mateo
 */
public class EjemploInterfaz{

    public static void main(String[] args) {
//        MiVentana v1 = new MiVentana();
//        MiVentana v2 = new MiVentana("Ventana2");
//        MiVentana v3 = new MiVentana("Ventana3", 400, 200,200,500);

//=================================================================================

//      Frame miVentana= new Frame();
//        FlowLayout posicionamientoSecuencial=new FlowLayout(FlowLayout.CENTER);
//        Panel miPanel=new Panel();
//        Button boton1=new Button("boton 1");
//        Button boton2=new Button("boton 2");
//        Button boton3=new Button("boton 3");
//        Button boton4=new Button("boton 4");
//        
//        miPanel.setLayout(posicionamientoSecuencial);
//        
//        miVentana.setSize(600, 400);
//        
//        miVentana.setTitle("Ventana con botones");
//        miVentana.setLocation(new Point(300, 250));
//        miVentana.setVisible(true);
//        miVentana.add(miPanel);
//        miPanel.add(boton1);
//        miPanel.add(boton2);
//        miPanel.add(boton3);
//        miPanel.add(boton4);
        


//=================================================================================

//   Frame miVentana=new Frame();
//   Panel miPanel=new Panel();
//   GridLayout matriz=new GridLayout(2,3);
//   Button[] botones=new Button[6];
//   for(int i=0;i<6;i++){
//       botones[i]=new Button("Boton"+i);
//   }
//   Button botonArriba=new Button("Arriba");
//   Button botonAbajo=new Button("Abajo");
//   Button botonCentro=new Button("Centro");
//   
//   Panel borderLayoutPanel=new Panel();
//   borderLayoutPanel.setLayout(new BorderLayout());
//   
//   borderLayoutPanel.add(botonArriba,BorderLayout.NORTH);
//   borderLayoutPanel.add(botonAbajo,BorderLayout.SOUTH);
//   borderLayoutPanel.add(botonCentro,BorderLayout.CENTER);
//   
//   miPanel.setLayout(matriz);
//   
//   miPanel.add(borderLayoutPanel);
//   
//   for(int i=0;i<6;i++){
//       miPanel.add(botones[i]);
//   }
//   
//   miVentana.add(miPanel);  
//   miVentana.setSize(400,200);
//   miVentana.setTitle("GridLayout");
//   miVentana.setVisible(true);
        
//=================================================================================


//        Frame miVentana= new Frame();
//        Panel panelNorte=new Panel();
//        Panel panelGeneral=new Panel();
//        BorderLayout puntosCardinales=new BorderLayout();
//        FlowLayout opciones=new FlowLayout();
//        
//        
//        Button boton1=new Button("boton 1");
//        Button boton2=new Button("boton 2");
//        Button boton3=new Button("boton 3");
//        Button boton4=new Button("boton 4");
//        Button opcion1=new Button("NORTE");
//        Button opcion2=new Button("SUR");
//        Button opcion3=new Button("ESTE");
//        Button opcion4=new Button("OESTE");
//        
//        panelGeneral.setLayout(puntosCardinales);
//        panelNorte.setLayout(opciones);
//        miVentana.add(panelGeneral);
//        
//        
//        panelGeneral.add(panelNorte,BorderLayout.NORTH);
//        panelNorte.add(boton1);
//        panelNorte.add(boton2);
//        panelNorte.add(boton3);
//        panelNorte.add(boton4);
//        panelGeneral.add(opcion1,BorderLayout.SOUTH);
//        panelGeneral.add(opcion2,BorderLayout.EAST);
//        panelGeneral.add(opcion3,BorderLayout.WEST);
//        panelGeneral.add(opcion4,BorderLayout.CENTER);
          
        
//        miVentana.setSize(600, 400); 
//        miVentana.setTitle("Ventana con border layout");
//        miVentana.setLocation(new Point(300, 250));
//        miVentana.setVisible(true);
  

//=================================================================================   
        
        
//        Frame miMarco= new Frame();
//        Label Titulo=new Label("Mateo");
//        miMarco.add(Titulo);
//        
//        
//        miMarco.setSize(200,100);
//        miMarco.setTitle("mi nombre");
//        miMarco.setVisible(true);
//        
        
//        Frame MiMarco = new Frame();
//        Panel EntradaDeDatos = new Panel(new BorderLayout());
//        Panel principal = new Panel(new FlowLayout());
//        
//        TextField Nombre = new TextField(15);
//        TextField Apellidos = new TextField(60);
//        TextField Nacionalidad = new TextField("Española", 15);
//        
//        
//        Button boton1=new Button("boton 1");
//        Button boton2=new Button("boton 2");
//        Button boton3=new Button("boton 3");
//        Button boton4=new Button("boton 4");
//
//        EntradaDeDatos.add(Nombre,BorderLayout.NORTH);
//        EntradaDeDatos.add(Apellidos,BorderLayout.EAST);
//        EntradaDeDatos.add(Nacionalidad,BorderLayout.SOUTH);
//        
//        principal.add(boton1);
//        principal.add(boton2);
//        principal.add(boton3);
//        principal.add(boton4);
//
//        principal.add(EntradaDeDatos);
//        MiMarco.add(principal);
//        MiMarco.setSize(500, 130);
//        MiMarco.setTitle("Ventana con campos de texto");
//        MiMarco.setVisible(true);


//=================================================================================


//    Frame miVentana = new Frame("Ejemplo Mouse Listener");
//
//        Panel miPanel = new Panel();
//
//        Button botonRojo = new Button("Rojo");
//        Button botonAzul = new Button("Azul");
//        Button salida = new Button("X");
//
//        miPanel.add(botonRojo);
//        miPanel.add(botonAzul);
//
//
//        salida.addActionListener(e -> {
//            miVentana.dispose();
//        });
//
//        miVentana.add(salida, BorderLayout.NORTH);
//        miVentana.add(miPanel, BorderLayout.CENTER);
//
//        miVentana.setSize(300, 400);
//        miVentana.setVisible(true);
//
//        botonRojo.addMouseListener(new EsquemaRaton());
//        botonAzul.addMouseListener(new EsquemaRaton());
    
    
//=================================================================================

//        final int NUM_OPCIONES = 12;
//        Label mensaje = new Label("Mensaje asociado al boton pulsado");
//        Button[] botones = new Button[NUM_OPCIONES];
//
//        for (int i = 0; i < NUM_OPCIONES; i++) {
//            botones[i] = new Button("opcion " + i);
//            if (i < 10) {
//                botones[i].setName("0" + i);
//            } else {
//                botones[i].setName(String.valueOf(i));
//            }
//
//        }
//        Frame miVentana = new Frame("Prueba Mouse Events");
//        Panel panelPrincipal = new Panel(new GridLayout(NUM_OPCIONES + 1, 1));
//        panelPrincipal.add(mensaje);
//
//        for (int i = 0; i < NUM_OPCIONES; i++) {
//            panelPrincipal.add(botones[i]);
//        }
//
//        miVentana.add(panelPrincipal);
//        miVentana.setSize(400, 600);
//        miVentana.setVisible(true);
//
//        for (int i = 0; i < NUM_OPCIONES; i++) {
//            botones[i].addMouseListener(new InterrupcionesDeRaton(mensaje));
//        }


//=================================================================================

//Frame miVentana=new Frame("Prueba eventos de Raton");
//Panel miPanel=new Panel();
//Button boton1=new Button("Silencio");
//Button boton2=new Button("Maquina de escribir");
//miPanel.add(boton1);
//miPanel.add(boton2);
//
//miVentana.add(miPanel);
//miVentana.setSize(400,400);
//miVentana.setVisible(true);
//
//boton2.addKeyListener(new interrupcionesDeTeclado());



//=================================================================================

//Frame miVentana=new Frame("Prueba eventos de ventana");
//miVentana.setSize(200,100);
//miVentana.setVisible(true);
//
//Frame otraVentana=new Frame("Prueba eventos de ventana");
//otraVentana.setSize(100,50);
//otraVentana.setLocation(200,0);
//otraVentana.setVisible(true);
//
//miVentana.addWindowListener(new InterrupcionesDeVentana());
//otraVentana.addWindowListener(new InterrupcionesDeVentana());
//    


//=================================================================================

//        Frame miVentana = new Frame("Prueba eventos de acción");
//        Panel miPanel = new Panel(new GridLayout(3, 1));
//        Button boton = new Button("Etiqueta del boton");
//        TextField campoDeTexto = new TextField("Texto del campo 8");
//        List lista = new List(3);
//        lista.add("Opcion 1 de la lista");
//        lista.add("Opcion 2 de la lista");
//        lista.add("Opcion 3 de la lista");
//        lista.add("Opcion 4 de la lista");
//        miPanel.add(boton);
//        miPanel.add(campoDeTexto);
//        miPanel.add(lista);
//        boton.addActionListener(new InterrupcionesDeAccion());
//        campoDeTexto.addActionListener(new InterrupcionesDeAccion());
//        lista.addActionListener(new InterrupcionesDeAccion());
//        miVentana.add(miPanel);
//        miVentana.setSize(400, 200);
//        miVentana.setVisible(true);


//=================================================================================

//        Frame miVentana = new Frame("Prueba eventos de enfoque");
//        Panel miPanel = new Panel();
//        Button boton1 = new Button("Componente 1");
//        Button boton2 = new Button("Componente 2");
//        miPanel.add(boton1);
//        miPanel.add(boton2);
//        miVentana.add(miPanel);
//        miVentana.setSize(300, 200);
//        miVentana.setVisible(true);
//        boton2.addFocusListener(new InterrupcionesDeEnfoque());

//=================================================================================

        Frame miVentana = new Frame("Prueba eventos de elemento");
        Panel miPanel = new Panel(new GridLayout(4, 1));
        Checkbox diesel = new Checkbox("Diesel", false);
        Checkbox farosXenon = new Checkbox("Faros de Xenon", false);
        Checkbox llantasAleacion = new Checkbox("Llantas de aleacion", false);
        Checkbox pinturaMetalizada = new Checkbox("Pintura Metalizada", false);
        miPanel.add(diesel);
        miPanel.add(farosXenon);
        miPanel.add(llantasAleacion);
        miPanel.add(pinturaMetalizada);
        diesel.addItemListener(new InterrupcionesDeElemento());
        farosXenon.addItemListener(new InterrupcionesDeElemento());
        llantasAleacion.addItemListener(new InterrupcionesDeElemento());
        pinturaMetalizada.addItemListener(new InterrupcionesDeElemento());
        miVentana.add(miPanel);
        miVentana.setSize(400, 200);
        miVentana.setVisible(true);

    }

}
