 package GUI;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

/**
 * Ventana Inicio de la aplicación
 * Autor: Alan Salinas Pascual
 */
public class Home extends JFrame {
    private JLabel abarrotes;
    private JPanel panelogo, mainPanel;
    private JTextArea ventas;
    public Home() { // Constructor de Home
        setTitle("Inicio");
        setSize(1080, 720);
        componentes();
        this.setResizable(true); // Permite cambiar el tamaño del marco
        setLocationRelativeTo(null); // Posiciona la ventana en el centro
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
        setJMenuBar(Menu.createMenuBar(this));


        // Crear el panel principal y agregar subpaneles
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panelogo, BorderLayout.EAST);
        mainPanel.add(ventas,BorderLayout.WEST);
        // Agregar el panel principal a la ventana
        this.add(mainPanel);
        this.setVisible(true); // Hace visible la ventana
    }

    public void componentes() { // Componentes De Home (Botones, JFields, JTextfield, etc.)
        
        ventas = new JTextArea();
        ventas.setBounds(500,500,100,100);
        
        abarrotes = new JLabel("AQUI SERA POSIBLE HACER LAS VENTAS"); // Inicializa el JLabel
        abarrotes.setBounds(400, 300, 400, 30); // Ajusta la posición para que se vea bien dentro del panel
        abarrotes.setFont(new java.awt.Font("Harlow Solid Italic", 0, 20)); // Cambia el tamaño de fuente para mayor visibilidad
        abarrotes.setForeground(Color.BLACK); // Ajustar color de texto para mejor contraste

        panelogo = new JPanel();
        panelogo.setLayout(null);
        panelogo.setBackground(new java.awt.Color(255, 224, 230));
        panelogo.setPreferredSize(new Dimension(1080, 720)); // Fija el tamaño para asegurarse de que se vea
        panelogo.add(abarrotes);
        
    }
}
