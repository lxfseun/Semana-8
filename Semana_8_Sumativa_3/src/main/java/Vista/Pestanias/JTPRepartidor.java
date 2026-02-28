/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista.Pestanias;

import Modelo.Repartidor;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author faxin
 */
public class JTPRepartidor extends JPanel{

    public JTable tabla;
    public DefaultTableModel modeloTabla;
    public JTextField txtNombre;
    public JTextField txtBuscar;
    public JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListarTodos;

    public JTPRepartidor() {
        initGUI();
    }

    private void initGUI() {
        setLayout(new BorderLayout());

        
        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNorte.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(20);
        panelNorte.add(txtNombre);

        panelNorte.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(15);
        panelNorte.add(txtBuscar);

        add(panelNorte, BorderLayout.NORTH);

        
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setResizingAllowed(false);  // No permite redimensionar columnas
        tabla.getTableHeader().setReorderingAllowed(false);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnListarTodos = new JButton("Listar Todos");

        panelSur.add(btnAgregar);
        panelSur.add(btnActualizar);
        panelSur.add(btnEliminar);
        panelSur.add(btnBuscar);
        panelSur.add(btnListarTodos);

        add(panelSur, BorderLayout.SOUTH);
    }

    
    public void cargarTabla(List<Repartidor> lista) {
        modeloTabla.setRowCount(0);
        for (Repartidor r : lista) {
            modeloTabla.addRow(new Object[]{r.getId(), r.getNombre()});
        }
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    public void limpiarCampoNombre() {
        txtNombre.setText("");
    }

    public String getNombre() {
        return txtNombre.getText().trim();
    }

    public String getTextoBusqueda() {
        return txtBuscar.getText().trim();
    }

    public int getSelectedRow() {
        return tabla.getSelectedRow();
    }

    public int getIdSeleccionado() {
        int fila = getSelectedRow();
        if (fila != -1) {
            return (int) tabla.getValueAt(fila, 0);
        }
        return -1;
    }

    public String getNombreSeleccionado() {
        int fila = getSelectedRow();
        if (fila != -1) {
            return (String) tabla.getValueAt(fila, 1);
        }
        return null;
    }

    public void setNombreEnCampo(String nombre) {
        txtNombre.setText(nombre);
    }
}
