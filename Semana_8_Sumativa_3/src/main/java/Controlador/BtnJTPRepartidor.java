/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Repartidor;
import Vista.Pestanias.JTPRepartidor;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author faxin
 */
public class BtnJTPRepartidor {
    private JTPRepartidor vista;
    private RepartidorControlador controlador;

    public BtnJTPRepartidor(JTPRepartidor vista, RepartidorControlador controlador) {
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
                    String nombre = vista.getNombreSeleccionado();
                    vista.setNombreEnCampo(nombre);
                }
            }
        });

        
        refrescarTabla();
    }

    private void agregar() {
        String nombre = vista.getNombre();
        if (nombre.isEmpty()) {
            vista.mostrarMensaje("El nombre no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (nombre.matches(".*\\d.*")) {
            vista.mostrarMensaje("El nombre no puede contener números", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean exito = controlador.registrarRepartidor(nombre);
        if (exito) {
            vista.limpiarCampoNombre();
            refrescarTabla();
            vista.mostrarMensaje("Repartidor agregado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al agregar repartidor (posible problema de base de datos)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione un repartidor de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nuevoNombre = vista.getNombre();
        if (nuevoNombre.isEmpty()) {
            vista.mostrarMensaje("El nombre no puede estar vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (nuevoNombre.matches(".*\\d.*")) {
            vista.mostrarMensaje("El nombre no puede contener números", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean exito = controlador.actualizarRepartidor(id, nuevoNombre);
        if (exito) {
            refrescarTabla();
            vista.limpiarCampoNombre();
            vista.mostrarMensaje("Repartidor actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            vista.mostrarMensaje("Error al actualizar repartidor (posible problema de base de datos)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        int id = vista.getIdSeleccionado();
        if (id == -1) {
            vista.mostrarMensaje("Seleccione un repartidor de la tabla", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nombre = vista.getNombreSeleccionado();
        int confirm = JOptionPane.showConfirmDialog(vista, "¿Eliminar a " + nombre + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean exito = controlador.eliminarRepartidor(id);
            if (exito) {
                refrescarTabla();
                vista.limpiarCampoNombre();
                vista.mostrarMensaje("Repartidor eliminado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                vista.mostrarMensaje("Error al eliminar repartidor (posible problema de base de datos)", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscar() {
        String criterio = vista.getTextoBusqueda();
        List<Repartidor> resultado;
        if (criterio.isEmpty()) {
            resultado = controlador.obtenerTodosRepartidores();
        } else {
            resultado = controlador.buscarPorNombre(criterio);
        }
        vista.cargarTabla(resultado);
    }

    private void listarTodos() {
        refrescarTabla();
    }

    private void refrescarTabla() {
        List<Repartidor> lista = controlador.obtenerTodosRepartidores();
        vista.cargarTabla(lista);
    }
}