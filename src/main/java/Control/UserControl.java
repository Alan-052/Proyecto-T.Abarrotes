package Control;

import javax.swing.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UserControl {
    private static final String USERS_FILE_PATH = "src/main/java/BD/usersR.txt";
    private static final String SESSIONS_FILE_PATH = "src/main/java/BD/sesiones.txt";
    private HashMap<String, String> usuarios;
    private HashMap<String, String> correos;
    private static String currentUser; // Usuario actual

    public UserControl() {
        usuarios = new HashMap<>();
        correos = new HashMap<>();
        cargarUsuarios();
    }

    public boolean validarUsuario(String usuario, String contraseña) {
        if (usuarios.containsKey(usuario)) {
            return usuarios.get(usuario).equals(contraseña);
        }
        return false;
    }

    public boolean validarCorreo(String correo, String contraseña) {
        if (correos.containsKey(correo)) {
            return correos.get(correo).equals(contraseña);
        }
        return false;
    }

    public void agregarUsuario(String usuario, String contraseña, JPanel paneldat) {
        if (!usuarios.containsKey(usuario)) {
            usuarios.put(usuario, contraseña);
            guardarUsuarios();
            JOptionPane.showMessageDialog(paneldat, "Usuario registrado con éxito.", "", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(paneldat, "El usuario ya existe.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void agregarCorreo(String correo, String contraseña, JPanel paneldat) {
        if (validarCorreoFormato(correo)) {
            if (!correos.containsKey(correo)) {
                correos.put(correo, contraseña);
                guardarCorreos();
                JOptionPane.showMessageDialog(paneldat, "Correo registrado con éxito.", "", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(paneldat, "El correo ya existe.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(paneldat, "El formato del correo es inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validarCorreoFormato(String correo) {
    //Se usó expresiones regulares para evaluar los correos
    //cualquier letra o numero de entre  5 a 40 caracteres seguido de arroba y despues gmail ó outlook ó empresa y al final .com o.mx
    String regex = "^[a-zA-Z0-9]{5,40}@(gmail|outlook|empresa)\\.(com|mx)$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(correo);
    return matcher.matches();
}


    private void cargarUsuarios() { //Se usa el UsersR .txt 
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    usuarios.put(parts[0], parts[1]);
                } else if (parts.length == 3) {
                    correos.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarUsuarios() { //Se guardan en el .txt
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE_PATH))) {
            for (Map.Entry<String, String> entry : usuarios.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void guardarCorreos() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE_PATH, true))) {
            for (Map.Entry<String, String> entry : correos.entrySet()) {
                bw.write(entry.getKey() + ":" + entry.getValue() + ":correo");
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void registrarInicioSesion(String nombreUsuario) {
        setCurrentUser(nombreUsuario); // Actualizar el usuario actual para mostrarse en home y tambien en el historial
        registrarEvento(nombreUsuario, "inicio");
    }

    public void registrarCierreSesion(String nombreUsuario) { //Se usa en el hisorial
        registrarEvento(nombreUsuario, "cierre");
    }

    private void registrarEvento(String nombreUsuario, String tipoEvento) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SESSIONS_FILE_PATH, true))) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            writer.write(nombreUsuario + " " + tipoEvento + " " + timestamp);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getContraseña(String usuario) {
        return usuarios.get(usuario);
    }

    public static String getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(String user) {
        currentUser = user;
    }
}
