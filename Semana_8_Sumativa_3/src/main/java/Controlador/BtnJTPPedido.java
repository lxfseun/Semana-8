/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Constantes.EstadoPedido;
import Constantes.TipoPedido;
import Modelo.Pedido;
import Vista.Pestanias.JTPPedido;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author faxin
 */
public class BtnJTPPedido {
    private JTPPedido vista;
    private PedidoControlador controlador;

    public BtnJTPPedido(JTPPedido vista, PedidoControlador controlador) {
        this.vista = vista;
        this.controlador = controlador;

        
        this.vista.btnAgregar.addActionListener(e -> agregar());
        this.vista.btnActualizar.addActionListener(e -> actualizar());
        this.vista.btnEliminar.addActionListener(e -> eliminar());
        this.vista.btnBuscar.addActionListener(e -> buscar());
        this.vista.btnListarTodos.addActionListener(e -> listarTodos());

        
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = vista.getSelectedRow();
                if (fila != -1) {
                    vista.setCamposDesdeSeleccion(fila);
                }
            }
        });

        
        refrescarTabla();
    }

    private void agregar() {
        String direccion = vista.getDireccion();
        if (direccion.isEmpty()) {
            vista.mostrarMensaje("La dirección no puede estar vacía", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        TipoPedido tipo = vista.getTipoSeleccionado();
        EstadoPedido estado = vista.getEstadoSeleccionado();

        boolean exito = controlador.registrarPedido(direccion, tipo, estado);
        if (exito) {
            vista.limpiarCampos();
            refrescarTabla();
            vista.mostrarMensaje("Pedido agregado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al agregar pedido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione un pedido de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String direccion = vista.getDireccion();
        if (direccion.isEmpty()) {
            vista.mostrarMensaje("La dirección no puede estar vacía", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        TipoPedido tipo = vista.getTipoSeleccionado();
        EstadoPedido estado = vista.getEstadoSeleccionado();

        boolean exito = controlador.actualizarPedido(id, direccion, tipo, estado);
        if (exito) {
            refrescarTabla();
            vista.limpiarCampos();
            vista.mostrarMensaje("Pedido actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al actualizar pedido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione un pedido de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar el pedido seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = controlador.eliminarPedido(id);
            if (exito) {
                refrescarTabla();
                vista.limpiarCampos();
                vista.mostrarMensaje("Pedido eliminado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                vista.mostrarMensaje("Error al eliminar pedido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscar() {
        String criterio = vista.getTextoBusqueda();
        List<Pedido> resultado;
        if (criterio.isEmpty()) {
            resultado = controlador.obtenerTodosPedidos();
        } else {
            resultado = controlador.buscarPorDireccion(criterio);
        }
        vista.cargarTabla(resultado);
    }

    private void listarTodos() {
        refrescarTabla();
    }

    private void refrescarTabla() {
        List<Pedido> lista = controlador.obtenerTodosPedidos();
        vista.cargarTabla(lista);
    }

}
