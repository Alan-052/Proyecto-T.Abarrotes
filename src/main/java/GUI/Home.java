package GUI;

import Control.UserControl;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana Inicio de la aplicación
 * Autor: Alan Salinas Pascual
 */
public class Home extends JFrame {
    private JLabel labelUser, labelLoginInfo;
    private JPanel panelogo, mainPanel, fondoPanel, panelFooter;
    private JTextArea ventas;

    public Home() { // Constructor de Home
        setTitle("Inicio");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
        setLocationRelativeTo(null); // Posiciona la ventana en el centro
        setJMenuBar(Menu.createMenuBar(this));

        // Inicializar componentes
        componentes();
        
        this.setResizable(true); // Permite cambiar el tamaño del marco
        this.setVisible(true); // Hace visible la ventana
    }

    public void componentes() { // Componentes De Home (Botones, JFields, JTextfield, etc.)
        mainPanel = new JPanel(new BorderLayout());

        ventas = new JTextArea();
        ventas.setBounds(500, 500, 100, 100);

        // Crea el panel con la imagen de fondo
        panelogo = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon img = new ImageIcon(getClass().getResource("/imagen.png"));
                g.drawImage(img.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        // Crear el panel de fondo
        fondoPanel = new JPanel();
        fondoPanel.setBackground(new java.awt.Color(255, 224, 230));
        fondoPanel.setPreferredSize(new Dimension(1080, 100));

        // Footer panel para los labels de información de usuario
        panelFooter = new JPanel(new BorderLayout());

        // Label para el usuario actual
        labelUser = new JLabel(UserControl.getCurrentUser());
        labelUser.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelUser.setOpaque(true);
        labelUser.setBackground(new Color(255, 224, 230));
        labelUser.setHorizontalAlignment(JLabel.LEFT);

        // Label para la información de inicio de sesión
        labelLoginInfo = new JLabel("Has iniciado sesión como:");
        labelLoginInfo.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        labelLoginInfo.setOpaque(true);
        labelLoginInfo.setBackground(new Color(255, 224, 230));
        labelLoginInfo.setHorizontalAlignment(JLabel.LEFT);

        // Agregar labels al panelFooter
        panelFooter.add(labelLoginInfo, BorderLayout.WEST);
        panelFooter.add(labelUser, BorderLayout.CENTER);

        // Añadir panelFooter al fondoPanel
        fondoPanel.setLayout(new BorderLayout());
        fondoPanel.add(panelFooter, BorderLayout.CENTER);

        // Agregar panelogo y fondoPanel al mainPanel
        mainPanel.add(panelogo, BorderLayout.CENTER);
        mainPanel.add(fondoPanel, BorderLayout.SOUTH);

        // Agrega el panel principal a la ventana
        this.add(mainPanel);
    }
/*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Home());
    }*/
}
