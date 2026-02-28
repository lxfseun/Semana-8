/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista.Pestanias;

import Constantes.EstadoPedido;
import Constantes.TipoPedido;
import Modelo.Pedido;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
public class JTPPedido extends JPanel{
    public JTable tabla;
    public DefaultTableModel modeloTabla;
    public JTextField txtDireccion;
    public JComboBox<TipoPedido> comboTipo;
    public JComboBox<EstadoPedido> comboEstado;
    public JTextField txtBuscar;
    public JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListarTodos;

    public JTPPedido() {
        initGUI();
    }

    private void initGUI() {
        setLayout(new BorderLayout());

        
        JPanel panelFormulario = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFormulario.add(new JLabel("Dirección:"));
        txtDireccion = new JTextField(20);
        panelFormulario.add(txtDireccion);

        panelFormulario.add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(TipoPedido.values());
        panelFormulario.add(comboTipo);

        panelFormulario.add(new JLabel("Estado:"));
        comboEstado = new JComboBox<>(EstadoPedido.values());
        panelFormulario.add(comboEstado);

        
        panelFormulario.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(15);
        panelFormulario.add(txtBuscar);

        add(panelFormulario, BorderLayout.NORTH);

        
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Dirección", "Tipo", "Estado"}, 0) {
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

        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnBuscar = new JButton("Buscar");
        btnListarTodos = new JButton("Listar Todos");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnListarTodos);
        add(panelBotones, BorderLayout.SOUTH);
    }

    
    public void cargarTabla(List<Pedido> lista) {
        modeloTabla.setRowCount(0);
        for (Pedido p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getId(),
                p.getDireccion(),
                p.getTipoPedido(),
                p.getEstadoPedido()
            });
        }
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    public void limpiarCampos() {
        txtDireccion.setText("");
        comboTipo.setSelectedIndex(0);
        comboEstado.setSelectedIndex(0);
    }

    public String getDireccion() {
        return txtDireccion.getText().trim();
    }

    public TipoPedido getTipoSeleccionado() {
        return (TipoPedido) comboTipo.getSelectedItem();
    }

    public EstadoPedido getEstadoSeleccionado() {
        return (EstadoPedido) comboEstado.getSelectedItem();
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

    public void setCamposDesdeSeleccion(int fila) {
        if (fila != -1) {
            txtDireccion.setText((String) tabla.getValueAt(fila, 1));
            String tipoStr = tabla.getValueAt(fila, 2).toString();
            String estadoStr = tabla.getValueAt(fila, 3).toString();
            comboTipo.setSelectedItem(TipoPedido.valueOf(tipoStr));
            comboEstado.setSelectedItem(EstadoPedido.valueOf(estadoStr));
        }
    }
}
