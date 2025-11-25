import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.InputMismatchException;

public class Ventana {
    private JPanel principa;
    private JTabbedPane tabbedPane1;
    private JSpinner spnId;
    private JTextField txtNombre;
    private JComboBox cbocategoria;
    private JTextField txtcantidad;
    private JList lstListar;
    private JList lstGuardad;
    private JButton btnGuardar;
    private JButton btneditar;
    private JButton btnOrdenarMM;
    private JComboBox cboListar;
    private JButton btinOrdenarId;
    private JButton btnBuscarporStock;
    private InventarioProductos inventario =new InventarioProductos();
    public void llenarjlist(){

        DefaultListModel<Producto> dlm = new DefaultListModel<>();
        for(Producto m : inventario.getTienda()){
            dlm.addElement(m);
        }
        lstGuardad.setModel(dlm);
    }
    public void llenarjlist2(){

        DefaultListModel<Producto> dlm = new DefaultListModel<>();
        for(Producto m : inventario.getTienda()){
            dlm.addElement(m);
        }
        lstListar.setModel(dlm);
    }
    public void llenarjlistOrdenada(){
        DefaultListModel<Producto> z = new DefaultListModel<>();
        for(Producto m : inventario.getTiendaOrdenada()){
            z.addElement(m);

        }
        lstListar.setModel(z);
    }

    public Ventana() {
        llenarjlist();
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int id = (int) spnId.getValue();
                    String nombre = txtNombre.getText();
                    String categoria = cbocategoria.getSelectedItem().toString();
                    int cantidad = Integer.parseInt(txtcantidad.getText());
                    Producto p = new Producto(id, categoria, nombre , cantidad);
                    inventario.agregar(p);
                    llenarjlist();
                }catch (NumberFormatException | InputMismatchException exception){
                    JOptionPane.showMessageDialog(null, "Error al ingresar la cantidad ");
                }

            }
        });
        btneditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = (int) spnId.getValue();
                String nombre = txtNombre.getText();
                String categoria = cbocategoria.getSelectedItem().toString();
                int cantidad = Integer.parseInt(txtcantidad.getText());
                Producto p = new Producto(id, categoria, nombre , cantidad);
                inventario.editar(id,cantidad, nombre, categoria);
                llenarjlist();
            }
        });
        btnOrdenarMM.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = cboListar.getSelectedItem().toString();
                inventario.ordenarCantdad(categoria);
                llenarjlistOrdenada();

            }
        });
        btinOrdenarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenarId();
                llenarjlist2();
            }
        });
        btnBuscarporStock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.buscar();
                DefaultListModel<Producto> a = new DefaultListModel<Producto>();
                a.addElement(inventario.buscar());
                lstListar.setModel(a);
            }
        });
    }


//Escriba los nombres de los Autores
    //Autor1: Apellido Nombre
    //Autor2: Apellido Nombre

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principa);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
