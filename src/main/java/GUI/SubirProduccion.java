package GUI;
import javax.swing.*;

/**
 *
 * @author AlanP
 */
public class SubirProduccion extends JFrame{
    public SubirProduccion(){
       setTitle("Subir Producción ");
       setSize(1080,720);
       componentes();
       this.setVisible(true);
       setLocationRelativeTo(null); // Posiciona la ventana en el centro
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
       setJMenuBar(Menu.createMenuBar(this)); // Usar el menú de la clase Menu   
    }
    public void componentes(){
    
}
}
