package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class LoginV2 extends JFrame {
    private JButton ingresar,nuevo;
    private JLabel usuario, contraseña, titulo;
    private JTextField usuarioT;
    private JPasswordField contraseñaT;
    private JPanel paneldat, panelimg, mainPanel;
    private HashMap<String, String> usuarios;


    public LoginV2() {
        setTitle("Inicio de sesión");//Establece el titulo de la ventana
        setSize(1080, 720);//Establece el tamaño a la ventana
        componentes(); //Se mandan llamar a los componentes
        this.setResizable(true); // Permite cambiar el tamaño del marco
        setLocationRelativeTo(null); // Posiciona la ventana en el centro
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana

        // Crea el panel principal y agrega subpaneles
        mainPanel = new JPanel(null);
        mainPanel.add(paneldat);
        mainPanel.add(panelimg);

        // Agrega el panel principal a la ventana
        this.add(mainPanel);
        this.setVisible(true); // Hace visible la ventana
    }

      // Método para validar usuario y contraseña
    private boolean validarUsuario(String usuario, String contraseña) {
        if (usuarios.containsKey(usuario)) {
            return usuarios.get(usuario).equals(contraseña);
        }
        return false;
    }

    // Método para agregar nuevos usuarios
    private void agregarUsuario(String usuario, String contraseña) {
        if (!usuarios.containsKey(usuario)) {
            usuarios.put(usuario, contraseña);
            JOptionPane.showMessageDialog(paneldat, "Usuario Registrado con éxito.", "", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(paneldat, "El usuario ya existe.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
    public void componentes() { // Componentes De Login (Botones, JFields, JTextfield, etc.)

        //HashMap, se crea el Hashmap
        usuarios= new HashMap <>();
        
        //Usuarios predefinidos(los admins)
        
        usuarios.put("Admin","123");
        usuarios.put("ElJeiloVerde","123");
        
        //labels
        usuario = new JLabel("Usuario:");
        usuario.setBounds(100, 200, 100, 20);
        usuario.setFont(new java.awt.Font("Lucida Sans", 0, 16));

        contraseña = new JLabel("Contraseña:");
        contraseña.setBounds(100, 350, 100, 20);
        contraseña.setFont(new java.awt.Font("Lucida Sans", 0, 16));
        
        //TextFields
        
        usuarioT = new JTextField(60);
        usuarioT.setBounds(100, 250, 350, 25);
        usuarioT.setBackground(new java.awt.Color(255, 224, 230));

        contraseñaT = new JPasswordField(80); // Aquí se coloca la contraseña
        contraseñaT.setBounds(100, 400, 350, 25);
        contraseñaT.setBackground(new java.awt.Color(255, 224, 230));
        
        //Botones
        
        ingresar = new JButton("Acceder");
        ingresar.setBounds(100, 500, 150, 30); // Botón de Siguiente
        ingresar.setBackground(new java.awt.Color(255, 204, 204));
        ingresar.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        
        // ActionListener para cambiar a la ventana Home
        //Se usa el HashMap para guardar y validar usuarios
        
        ingresar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuarioIngresado = usuarioT.getText();
                String contraseñaIngresada = new String(contraseñaT.getPassword());
                if (validarUsuario(usuarioIngresado, contraseñaIngresada)) {
                    new Home(); // Abre la ventana Home
                    dispose(); // Cierra la ventana actual
                } else {
                    JOptionPane.showMessageDialog(paneldat, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
          });
 
        nuevo = new JButton("Crear Nuevo");
        nuevo.setBounds(300, 500, 150, 30); // Botón de Siguiente
        nuevo.setBackground(new java.awt.Color(255, 204, 204));
        nuevo.setFont(new java.awt.Font("Lucida Sans", 0, 14));
        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nuevoUsuario = usuarioT.getText();
                String nuevaContraseña = new String(contraseñaT.getPassword());
                agregarUsuario(nuevoUsuario, nuevaContraseña);
            }
        });

        // Se agregan los componentes al panel de datos
        paneldat = new JPanel();
        paneldat.setBounds(200, 200, 500, 300);
        paneldat.setLayout(null);
        paneldat.setBackground(new java.awt.Color(255, 224, 230));
        paneldat.add(ingresar);
        paneldat.add(nuevo);
        paneldat.add(usuario);
        paneldat.add(contraseña);
        paneldat.add(usuarioT);
        paneldat.add(contraseñaT);

        // Panel para colocar el logo
        panelimg = new JPanel();
        panelimg.setBounds(200, 700, 300, 300);
        panelimg.setLayout(null);
        panelimg.setBackground(new java.awt.Color(110, 84, 108));
        

        // Añadir el título al panelimg
        titulo = new JLabel("Tienda de Abarrotes");
        titulo.setBounds(70, 200, 200, 30); // Ajustar la posición para que se vea bien dentro de panelimg
        titulo.setFont(new java.awt.Font("Harlow Solid Italic", 0, 20)); // Cambié el tamaño de fuente para mayor visibilidad
        titulo.setForeground(Color.WHITE); // Ajustar color de texto para mejor contraste
        panelimg.add(titulo);
    }
       public static void main(String[] args) {//Solo para probar esta ventana por individual, borrar al final de las pruebas
        new LoginV2(); 
       }
}