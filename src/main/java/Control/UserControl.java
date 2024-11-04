package Control;

import javax.swing.*;
import java.util.HashMap;

public class UserControl {
    private HashMap<String, String> usuarios = new HashMap<>();

    public UserControl() {
        // Usuarios predefinidos (los admins)
        usuarios.put("Admin", "123");
        usuarios.put("ElJeiloVerde", "123");
    }

    public boolean validarUsuario(String usuario, String contraseña) {
        if (usuarios.containsKey(usuario)) {
            return usuarios.get(usuario).equals(contraseña);
        }
        return false;
    }

    public void agregarUsuario(String usuario, String contraseña, JPanel paneldat) {
        if (!usuarios.containsKey(usuario)) {
            usuarios.put(usuario, contraseña);
            JOptionPane.showMessageDialog(paneldat, "Usuario Registrado con éxito.", "", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(paneldat, "El usuario ya existe.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
}

