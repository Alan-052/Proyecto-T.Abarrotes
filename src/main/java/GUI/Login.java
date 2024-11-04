package GUI;

import Control.UserControl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame {
    private JButton ingresar, nuevo;
    private JLabel usuario, contraseña, titulo;
    private JTextField usuarioT;
    private JPasswordField contraseñaT;
    private JPanel paneldat, panelimg, mainPanel;
    private UserControl userControl;

    public Login() {
        setTitle("Inicio de sesión");
        setSize(1080, 720);
        userControl = new UserControl(); // Crear instancia de UserControl
        componentes();
        this.setResizable(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(paneldat, BorderLayout.CENTER);
        mainPanel.add(panelimg, BorderLayout.EAST);

        this.add(mainPanel);
        this.setVisible(true);
    }

    public void componentes() {
        // Labels
        usuario = new JLabel("Usuario:");
        usuario.setBounds(100, 200, 100, 20);
        usuario.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        contraseña = new JLabel("Contraseña:");
        contraseña.setBounds(100, 350, 100, 20);
        contraseña.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        // TextFields
        usuarioT = new JTextField(60);
        usuarioT.setBounds(100, 250, 350, 25);
        usuarioT.setBackground(new java.awt.Color(255, 224, 230));

        contraseñaT = new JPasswordField(80);
        contraseñaT.setBounds(100, 400, 350, 25);
        contraseñaT.setBackground(new java.awt.Color(255, 224, 230));

        // Botones
        ingresar = new JButton("Acceder");
        ingresar.setBounds(100, 500, 150, 30);
        ingresar.setBackground(new java.awt.Color(255, 204, 204));
        ingresar.setFont(new java.awt.Font("Lucida Sans", 0, 14));

        ingresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuarioIngresado = usuarioT.getText();
                String contraseñaIngresada = new String(contraseñaT.getPassword());
                if (userControl.validarUsuario(usuarioIngresado, contraseñaIngresada)) {
                    new Home();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(paneldat, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        nuevo = new JButton("Crear Nuevo");
        nuevo.setBounds(300, 500, 150, 30);
        nuevo.setBackground(new java.awt.Color(255, 204, 204));
        nuevo.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nuevoUsuario = usuarioT.getText();
                String nuevaContraseña = new String(contraseñaT.getPassword());
                userControl.agregarUsuario(nuevoUsuario, nuevaContraseña, paneldat);
            }
        });

        // Paneles
        paneldat = new JPanel();
        paneldat.setLayout(null);
        paneldat.setBackground(new java.awt.Color(255, 224, 230));
        paneldat.add(ingresar);
        paneldat.add(nuevo);
        paneldat.add(usuario);
        paneldat.add(contraseña);
        paneldat.add(usuarioT);
        paneldat.add(contraseñaT);

        panelimg = new JPanel();
        panelimg.setLayout(null);
        panelimg.setBackground(new java.awt.Color(110, 84, 108));
        panelimg.setPreferredSize(new Dimension(320, 420));

        titulo = new JLabel("Tienda de Abarrotes");
        titulo.setBounds(70, 200, 200, 30);
        titulo.setFont(new java.awt.Font("Harlow Solid Italic", 0, 20));
        titulo.setForeground(Color.WHITE);
        panelimg.add(titulo);
    }

    public static void main(String[] args) {
        new Login();
    }
}