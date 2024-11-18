package GUI;

import Control.UserControl;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class NuevoUsuario extends JFrame {
    private JLabel NU, NC, titulo, correoLabel;
    private JPanel panel, mainPanel, panelimg;
    private UserControl userControl;
    private JButton nuevo;
    private JTextField user, correoT;
    private JPasswordField contraseñaT;

    public NuevoUsuario() {
        setTitle("Crear Nuevo Usuario");
        setSize(1080, 720);
        userControl = new UserControl(); // Crear instancia de UserControl
        componentes();
        this.setResizable(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panel, BorderLayout.CENTER);
        mainPanel.add(panelimg, BorderLayout.EAST);

        this.add(mainPanel);
        this.setVisible(true);
    }

    public void componentes() {
        NU = new JLabel("Usuario:");
        NU.setBounds(100, 150, 100, 20);
        NU.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        NC = new JLabel("Contraseña:");
        NC.setBounds(100, 350, 100, 20);
        NC.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        
        correoLabel = new JLabel("Correo:");
        correoLabel.setBounds(100, 250, 100, 20);
        correoLabel.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        // TextFields
        user = new JTextField(60);
        user.setBounds(100, 200, 350, 25);
        user.setBackground(new java.awt.Color(255, 224, 230));
        
        correoT = new JTextField(60);
        correoT.setBounds(100, 300, 350, 25);
        correoT.setBackground(new java.awt.Color(255, 224, 230));

        contraseñaT = new JPasswordField(80);
        contraseñaT.setBounds(100, 400, 350, 25);
        contraseñaT.setBackground(new java.awt.Color(255, 224, 230));

        nuevo = new JButton("Listo");
        nuevo.setBounds(300, 500, 150, 30);
        nuevo.setBackground(new java.awt.Color(255, 204, 204));
        nuevo.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nuevoUsuario = user.getText();
                String nuevaContraseña = new String(contraseñaT.getPassword());
                String correo = correoT.getText();
                if (!nuevoUsuario.isEmpty()) {
                    userControl.agregarUsuario(nuevoUsuario, nuevaContraseña, panel);
                }
                if (!correo.isEmpty()) {
                    userControl.agregarCorreo(correo, nuevaContraseña, panel);
                }
                new Login();
                dispose(); // Cierra la ventana actual después de agregar el usuario
            }
        });

        panel = new JPanel();
        panel.setBackground(new java.awt.Color(255, 224, 230));
        panel.setLayout(null);
        panel.add(NU);
        panel.add(NC);
        panel.add(correoLabel);
        panel.add(user);
        panel.add(contraseñaT);
        panel.add(correoT);
        panel.add(nuevo);

        panelimg = new JPanel(new BorderLayout());
        panelimg.setBackground(new java.awt.Color(110, 84, 108));
        panelimg.setPreferredSize(new Dimension(320, 420));
        
        ImageIcon icon = new ImageIcon(getClass().getResource("/imagen.png"));
        titulo = new JLabel(icon);
        titulo.setHorizontalAlignment(JLabel.CENTER);
        titulo.setVerticalAlignment(JLabel.CENTER);
        panelimg.add(titulo, BorderLayout.CENTER);
    }

   /* public static void main(String[] args) {
        new NuevoUsuario();
    }*/
}
