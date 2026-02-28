/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Constantes.EstadoPedido;
import Constantes.TipoPedido;
import DAO.Queries.PedidoDAOImpl;
import Modelo.Pedido;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class PedidoControlador {
    private PedidoDAOImpl pedidoDAO;

    public PedidoControlador() {
        this.pedidoDAO = new PedidoDAOImpl();
    }

    public boolean registrarPedido(String direccion, TipoPedido tipo, EstadoPedido estado) {
        if (direccion == null || direccion.trim().isEmpty()) {
            return false;
        }
        try {
            Pedido p = new Pedido(direccion, tipo, estado);
            pedidoDAO.create(p);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Pedido> obtenerTodosPedidos() {
        try {
            return pedidoDAO.readAll();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean actualizarPedido(int id, String direccion, TipoPedido tipo, EstadoPedido estado) {
        if (direccion == null || direccion.trim().isEmpty()) {
            return false;
        }
        try {
            Pedido p = new Pedido(id, direccion, tipo, estado);
            pedidoDAO.update(p);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarPedido(int id) {
        try {
            pedidoDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public List<Pedido> buscarPorDireccion(String texto) {
        List<Pedido> todos = obtenerTodosPedidos();
        List<Pedido> filtrados = new ArrayList<>();
        for (Pedido p : todos) {
            if (p.getDireccion().toLowerCase().contains(texto.toLowerCase())) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }
}
    
