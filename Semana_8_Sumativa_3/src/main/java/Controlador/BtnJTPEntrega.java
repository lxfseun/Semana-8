/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Entrega;
import Modelo.Pedido;
import Modelo.Repartidor;
import Vista.Pestanias.JTPEntrega;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author faxin
 */
public class BtnJTPEntrega {
    private JTPEntrega vista;
    private EntregaControlador controlador;
    private RepartidorControlador repartidorControlador;
    private PedidoControlador pedidoControlador;

    public BtnJTPEntrega(JTPEntrega vista, EntregaControlador controlador,
                         RepartidorControlador repartidorControlador,
                         PedidoControlador pedidoControlador) {
        this.vista = vista;
        this.controlador = controlador;
        this.repartidorControlador = repartidorControlador;
        this.pedidoControlador = pedidoControlador;

        
        this.vista.btnAgregar.addActionListener(e -> agregar());
        this.vista.btnActualizar.addActionListener(e -> actualizar());
        this.vista.btnEliminar.addActionListener(e -> eliminar());
        this.vista.btnBuscar.addActionListener(e -> buscar());
        this.vista.btnListarTodos.addActionListener(e -> listarTodos());

        
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = vista.getSelectedRow();
                if (fila != -1) {
                    int idPedido = (int) vista.tabla.getValueAt(fila, 1);
                    int idRepartidor = (int) vista.tabla.getValueAt(fila, 2);
                    LocalDate fecha = (LocalDate) vista.tabla.getValueAt(fila, 3);
                    LocalTime hora = (LocalTime) vista.tabla.getValueAt(fila, 4);
                    vista.setPedidoSeleccionado(idPedido);
                    vista.setRepartidorSeleccionado(idRepartidor);
                    vista.setFechaEnCampo(fecha);
                    vista.setHoraEnCampo(hora);
                }
            }
        });

        
        cargarCombos();
        refrescarTabla();
    }

    private void cargarCombos() {
        
        List<Repartidor> repartidores = repartidorControlador.obtenerTodosRepartidores();
        List<Pedido> pedidos = pedidoControlador.obtenerTodosPedidos();

        
        List<String> itemsRepartidores = new ArrayList<>();
        for (Repartidor r : repartidores) {
            itemsRepartidores.add(r.getId() + " - " + r.getNombre());
        }
        List<String> itemsPedidos = new ArrayList<>();
        for (Pedido p : pedidos) {
            itemsPedidos.add(p.getId() + " - " + p.getDireccion());
        }

        vista.cargarCombos(itemsPedidos, itemsRepartidores);
    }

    private void agregar() {
        int idPedido = vista.getPedidoIdSeleccionado();
        int idRepartidor = vista.getRepartidorIdSeleccionado();
        if (idPedido == -1 || idRepartidor == -1) {
            vista.mostrarMensaje("Debe seleccionar un pedido y un repartidor", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        LocalDate fecha = vista.getFecha();
        LocalTime hora = vista.getHora();
        if (fecha == null || hora == null) {
            vista.mostrarMensaje("Fecha u hora con formato inválido (use YYYY-MM-DD y HH:MM:SS)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean exito = controlador.registrarEntrega(idPedido, idRepartidor, fecha, hora);
        if (exito) {
            vista.limpiarCampos();
            
            cargarCombos();
            refrescarTabla();
            vista.mostrarMensaje("Entrega agregada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al agregar entrega", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione una entrega de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int idPedido = vista.getPedidoIdSeleccionado();
        int idRepartidor = vista.getRepartidorIdSeleccionado();
        if (idPedido == -1 || idRepartidor == -1) {
            vista.mostrarMensaje("Debe seleccionar un pedido y un repartidor", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        LocalDate fecha = vista.getFecha();
        LocalTime hora = vista.getHora();
        if (fecha == null || hora == null) {
            vista.mostrarMensaje("Fecha u hora con formato inválido (use YYYY-MM-DD y HH:MM:SS)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean exito = controlador.actualizarEntrega(id, idPedido, idRepartidor, fecha, hora);
        if (exito) {
            refrescarTabla();
            vista.limpiarCampos();
            vista.mostrarMensaje("Entrega actualizada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al actualizar entrega", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione una entrega de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar la entrega seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = controlador.eliminarEntrega(id);
            if (exito) {
                refrescarTabla();
                vista.limpiarCampos();
                vista.mostrarMensaje("Entrega eliminada correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                vista.mostrarMensaje("Error al eliminar entrega", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscar() {
        
        
        refrescarTabla();
    }

    private void listarTodos() {
        refrescarTabla();
    }

    private void refrescarTabla() {
        List<Entrega> lista = controlador.obtenerTodasEntregas();
        vista.cargarTabla(lista);
    }
}
