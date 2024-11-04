package GUI;
import javax.swing.*;
import java.awt.*; // Import necesario para BorderLayout

/**
 *
 * @author AlanP
 */
public class Corte_de_Caja extends JFrame {
    public Corte_de_Caja() {
        setTitle("Corte de Caja");
        setSize(1080, 720);
        componentes();
        this.setVisible(true);
        setLocationRelativeTo(null); // Posiciona la ventana en el centro
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
    }

    public void componentes() {
        // Crear la barra de menú y se agregaa la ventana
        setJMenuBar(Menu.createMenuBar(this));


        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Corte_de_Caja();
            }
        });
    }
}
