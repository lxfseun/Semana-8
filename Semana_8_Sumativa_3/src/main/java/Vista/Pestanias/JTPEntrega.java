/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista.Pestanias;

import Modelo.Entrega;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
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
public class JTPEntrega extends JPanel{
    public JTable tabla;
    public DefaultTableModel modeloTabla;
    public JComboBox<String> comboPedido;      
    public JComboBox<String> comboRepartidor;  
    public JTextField txtFecha;                
    public JTextField txtHora;                   
    public JTextField txtBuscar;
    public JButton btnAgregar, btnActualizar, btnEliminar, btnBuscar, btnListarTodos;

    public JTPEntrega() {
        initGUI();
    }

    private void initGUI() {
        setLayout(new BorderLayout());

        
        JPanel panelFormulario = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelFormulario.add(new JLabel("Pedido:"));
        comboPedido = new JComboBox<>();
        comboPedido.setPreferredSize(new Dimension(150, 25));
        panelFormulario.add(comboPedido);

        panelFormulario.add(new JLabel("Repartidor:"));
        comboRepartidor = new JComboBox<>();
        comboRepartidor.setPreferredSize(new Dimension(150, 25));
        panelFormulario.add(comboRepartidor);

        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField(10);
        panelFormulario.add(txtFecha);

        panelFormulario.add(new JLabel("Hora (HH:MM:SS):"));
        txtHora = new JTextField(8);
        panelFormulario.add(txtHora);

        
        panelFormulario.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(15);
        panelFormulario.add(txtBuscar);

        add(panelFormulario, BorderLayout.NORTH);

        
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Pedido ID", "Repartidor ID", "Fecha", "Hora"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setResizingAllowed(false);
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

    
    public void cargarTabla(List<Entrega> lista) {
        modeloTabla.setRowCount(0);
        for (Entrega e : lista) {
            modeloTabla.addRow(new Object[]{
                e.getId(),
                e.getIdPedido(),
                e.getIdRepartidor(),
                e.getFecha(),
                e.getHora()
            });
        }
    }

    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }

    public void limpiarCampos() {
        comboPedido.setSelectedIndex(-1);
        comboRepartidor.setSelectedIndex(-1);
        txtFecha.setText("");
        txtHora.setText("");
    }

    
    public int getPedidoIdSeleccionado() {
        if (comboPedido.getSelectedItem() == null) return -1;
        String selected = (String) comboPedido.getSelectedItem();
        
        String[] parts = selected.split(" - ");
        return Integer.parseInt(parts[0]);
    }

    public int getRepartidorIdSeleccionado() {
        if (comboRepartidor.getSelectedItem() == null) return -1;
        String selected = (String) comboRepartidor.getSelectedItem();
        String[] parts = selected.split(" - ");
        return Integer.parseInt(parts[0]);
    }

    public String getFechaTexto() {
        return txtFecha.getText().trim();
    }

    public String getHoraTexto() {
        return txtHora.getText().trim();
    }

    public LocalDate getFecha() {
        try {
            return LocalDate.parse(getFechaTexto());
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public LocalTime getHora() {
        try {
            return LocalTime.parse(getHoraTexto());
        } catch (DateTimeParseException e) {
            return null;
        }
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

    
    public void cargarCombos(List<String> pedidos, List<String> repartidores) {
        comboPedido.removeAllItems();
        for (String p : pedidos) {
            comboPedido.addItem(p);
        }
        comboRepartidor.removeAllItems();
        for (String r : repartidores) {
            comboRepartidor.addItem(r);
        }
    }

    
    public void setPedidoSeleccionado(int id) {
        for (int i = 0; i < comboPedido.getItemCount(); i++) {
            String item = comboPedido.getItemAt(i);
            if (item.startsWith(id + " - ")) {
                comboPedido.setSelectedIndex(i);
                break;
            }
        }
    }

    public void setRepartidorSeleccionado(int id) {
        for (int i = 0; i < comboRepartidor.getItemCount(); i++) {
            String item = comboRepartidor.getItemAt(i);
            if (item.startsWith(id + " - ")) {
                comboRepartidor.setSelectedIndex(i);
                break;
            }
        }
    }

    public void setFechaEnCampo(LocalDate fecha) {
        txtFecha.setText(fecha.toString());
    }

    public void setHoraEnCampo(LocalTime hora) {
        txtHora.setText(hora.toString());
    }

}
