package GUI;
import java.awt.Dimension;
import javax.swing.*;
/**
 *
 * @author AlanP
 */
public class ConsultarProduccion extends JFrame{
    private JPanel panelPrincipal;
    private JLabel orden;
    public ConsultarProduccion(){
       setTitle("Consultar Producción ");
       setSize(1080,720);
       componentes();
       this.setVisible(true);
       setLocationRelativeTo(null); // Posiciona la ventana en el centro
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Operación que se va a realizar cuando se cierre la ventana
       setJMenuBar(Menu.createMenuBar(this)); // Usar el menú de la clase Menu
       panelPrincipal=new JPanel();
       panelPrincipal.setLayout(null);
       
    }
    public void componentes(){
        //Todo las caracteristicas del PanelPrincipal
       panelPrincipal=new JPanel();
       panelPrincipal.setLayout(null);
       panelPrincipal.setBackground(new java.awt.Color(255, 224, 230));
       panelPrincipal.setPreferredSize(new Dimension(1080, 720)); // Fija el tamaño para asegurarse de que se vea
       
       //Panel secundario
       
       
       //Labels
       
       
    }
    public static void main(String[] args) {
        new ConsultarProduccion();
    }

}
