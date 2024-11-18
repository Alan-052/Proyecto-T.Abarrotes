package GUI;

import Control.UserControl;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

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
        userControl = new UserControl(); // Crea instancia de UserControl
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
        usuario = new JLabel("Usuario/Correo:");
        usuario.setBounds(100, 200, 150, 20);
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

                boolean esCorreo = usuarioIngresado.contains("@");
                boolean esValido = esCorreo ?
                        userControl.validarCorreo(usuarioIngresado, contraseñaIngresada) :
                        userControl.validarUsuario(usuarioIngresado, contraseñaIngresada);

                if (esValido) {
                    userControl.registrarInicioSesion(usuarioIngresado); // Registra evento de inicio de sesión
                    UserControl.setCurrentUser(usuarioIngresado); // Actualiza currentUser o usuarioactual
                    new Home().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(paneldat, "Usuario, correo o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        nuevo = new JButton("Crear Nuevo");
        nuevo.setBounds(300, 500, 150, 30);
        nuevo.setBackground(new java.awt.Color(255, 204, 204));
        nuevo.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new NuevoUsuario().setVisible(true);
                dispose();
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

        panelimg = new JPanel(new BorderLayout());
        panelimg.setBackground(new java.awt.Color(110, 84, 108));
        panelimg.setPreferredSize(new Dimension(320, 420));

        ImageIcon icon = new ImageIcon(getClass().getResource("/logo.png"));
        titulo = new JLabel(icon);
        titulo.setHorizontalAlignment(JLabel.CENTER);
        titulo.setVerticalAlignment(JLabel.CENTER);
        panelimg.add(titulo, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        new Login();
    }
}
