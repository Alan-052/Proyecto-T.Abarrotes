package GUI;

import Control.UserControl;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu {

    private static final String ICO_HOME = "/casa.png";
    private static final String ICO_PRODUCTS = "/products.png";
    private static final String ICO_SUPPLIERS = "/supplier.png";
    private static final String ICO_INVENTORY = "/warehouse.png";
    private static final String ICO_GOINVENTORY = "/Inv.png";
    private static final String ICO_PUNTODEVENTA = "/pv.png";
    private static final String ICO_UP = "/subir.png";
    private static final String ICO_CONS = "/consulta.png";
    private static final String ICO_CORTE = "/inf.png";
    private static final String ICO_VENTAS = "/ventas.png";
    private static final String ICO_CAJA = "/dinero.png";
    private static final String ICO_USER = "/user.png";
    private static final String ICO_ENDSESSION = "/close.png";
    private static final String ICO_ADDUSER = "/nuevoU.png";
    private static final String ICO_HU = "/HU.png"; 
    private static final String ICO_EDITAR = "/editar.png"; 

    private static UserControl userControl = new UserControl();
    private static String currentUser = UserControl.getCurrentUser();  // Obtener el usuario actual desde UserControl

    public static JMenuBar createMenuBar(JFrame currentFrame) {
        JMenuBar menubar = new JMenuBar();

        // Crear menús con iconos
        JMenu homeMenu = new JMenu("Inicio");
        homeMenu.setIcon(getIcono(ICO_HOME));
        JMenu productosMenu = new JMenu("Productos");
        productosMenu.setIcon(getIcono(ICO_PRODUCTS));
        JMenu proveedoresMenu = new JMenu("Proveedores");
        proveedoresMenu.setIcon(getIcono(ICO_SUPPLIERS));
        JMenu inventarioMenu = new JMenu("Inventario");
        inventarioMenu.setIcon(getIcono(ICO_INVENTORY));
        JMenu corteCajaMenu = new JMenu("Corte de caja");
        corteCajaMenu.setIcon(getIcono(ICO_CORTE));
        JMenu VentasMenu = new JMenu("Punto de Venta");
        VentasMenu.setIcon(getIcono(ICO_PUNTODEVENTA));
        JMenu UserMenu = new JMenu("Usuario");
        UserMenu.setIcon(getIcono(ICO_USER));

        // Crea items de menú con iconos
        JMenuItem consultarProd = new JMenuItem("Consultar Productos", getIcono(ICO_CONS));
        consultarProd.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem subirProd = new JMenuItem("Subir Productos", getIcono(ICO_UP));
        subirProd.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem editarProd = new JMenuItem("Editar Producto", getIcono(ICO_EDITAR));
        editarProd.setFont(new java.awt.Font("Lucida Sans", 0, 12)); // Nuevo ítem de menú
        JMenuItem consultarProv = new JMenuItem("Consultar Proveedores", getIcono(ICO_CONS));
        consultarProv.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem subirProv = new JMenuItem("Subir Proveedores", getIcono(ICO_UP));
        subirProv.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem inventario = new JMenuItem("Ir al Inventario", getIcono(ICO_GOINVENTORY));
        inventario.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem corteCaja = new JMenuItem("Ir al Corte de Caja", getIcono(ICO_CAJA));
        corteCaja.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem home = new JMenuItem("Ir a la página principal", getIcono(ICO_HOME));
        home.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem IrV = new JMenuItem("Ventas", getIcono(ICO_VENTAS));
        JMenuItem addUser = new JMenuItem("Agregar Usuario", getIcono(ICO_ADDUSER));
        addUser.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem endSession = new JMenuItem("Cerrar Sesión", getIcono(ICO_ENDSESSION));
        endSession.setFont(new java.awt.Font("Lucida Sans", 0, 12));
        JMenuItem historialSesiones = new JMenuItem("Historial de Sesiones", getIcono(ICO_HU)); // Nuevo ítem de menú

        // Acciones de los Menú
        IrV.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame puntoVenta = new PuntoVenta();
                puntoVenta.setVisible(true);
                currentFrame.dispose();
            }
        });

        consultarProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame consultarProduccion = new ConsultarProduccion();
                consultarProduccion.setVisible(true);
                currentFrame.dispose();
            }
        });

        subirProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame subirProduccion = new SubirProduccion();
                subirProduccion.setVisible(true);
                currentFrame.dispose();
            }
        });

        editarProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame editarProductos = new EditarProductos();
                editarProductos.setVisible(true);
                currentFrame.dispose();
            }
        });

        consultarProv.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame consultarProveedores = new ConsultarProveedores();
                consultarProveedores.setVisible(true);
                currentFrame.dispose();
            }
        });

        subirProv.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame subirProveedores = new SubirProveedores();
                subirProveedores.setVisible(true);
                currentFrame.dispose();
            }
        });

        home.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame homeFrame = new Home();
                homeFrame.setVisible(true);
                currentFrame.dispose();
            }
        });

        corteCaja.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CorteCaja();
                currentFrame.dispose();
            }
        });

        inventario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new InventarioJ();
                currentFrame.dispose();
            }
        });

        endSession.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int confirmed = JOptionPane.showConfirmDialog(null,
                        "¿Estás seguro de que quieres cerrar sesión?", "Cerrar Sesión",
                        JOptionPane.OK_CANCEL_OPTION);

                if (confirmed == JOptionPane.OK_OPTION) {
                    userControl.registrarCierreSesion(currentUser); // Registrar evento de cierre de sesión
                     System.exit(0);
                    currentFrame.dispose();
                }
            }
        });

        addUser.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new NuevoUsuario();
                currentFrame.dispose();
            }
        });

        historialSesiones.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new HistorialSesiones();
                currentFrame.dispose();
            }
        });

        // Agregar items al menú
        productosMenu.add(consultarProd);
        productosMenu.add(subirProd);
        productosMenu.add(editarProd); 
        proveedoresMenu.add(consultarProv);
        proveedoresMenu.add(subirProv);
        homeMenu.add(home);
        inventarioMenu.add(inventario);
        corteCajaMenu.add(corteCaja);
        VentasMenu.add(IrV);
        UserMenu.add(historialSesiones);
        UserMenu.add(endSession);
        UserMenu.add(addUser);

        // Habilita o deshabilita menús según el usuario
        boolean esAdmin = currentUser.equals("Admin") && userControl.validarUsuario("Admin", "123");
        productosMenu.setEnabled(esAdmin);
        proveedoresMenu.setEnabled(esAdmin);
        corteCajaMenu.setEnabled(esAdmin);
        
        // Permitir acceso a "Usuario" para cualquier usuario
        UserMenu.setEnabled(true); 

        // Deshabilita ítems de menú para usuarios que no son Admin
        if (!esAdmin) {
            consultarProd.setEnabled(false);
            subirProd.setEnabled(false);
            editarProd.setEnabled(false);
            consultarProv.setEnabled(false);
            subirProv.setEnabled(false);
            corteCaja.setEnabled(false);
            historialSesiones.setEnabled(false);
            addUser.setEnabled(false);
        }

        // Agrega menús a la barra de menú
        menubar.add(homeMenu);
        menubar.add(productosMenu);
        menubar.add(proveedoresMenu);
        menubar.add(inventarioMenu);
        menubar.add(corteCajaMenu);
        menubar.add(VentasMenu);
        menubar.add(UserMenu);
        
        return menubar;
    }

    private static Icon getIcono(String ruta) {
        java.net.URL imgURL = Menu.class.getResource(ruta);
        if (imgURL != null) {
            return new ImageIcon(
                    new ImageIcon(imgURL).getImage().getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)
            );
        } else {
            System.err.println("No se encontró el recurso: " + ruta);
            return null;
        }
    }

    public static void setCurrentUser(String user) {
        currentUser = user;
    }
}
