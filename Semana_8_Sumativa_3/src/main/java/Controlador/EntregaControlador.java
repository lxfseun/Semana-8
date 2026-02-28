/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DAO.Queries.EntregaDAOImpl;
import Modelo.Entrega;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class EntregaControlador {
    private EntregaDAOImpl entregaDAO;

    public EntregaControlador() {
        this.entregaDAO = new EntregaDAOImpl();
    }

    public boolean registrarEntrega(int idPedido, int idRepartidor, LocalDate fecha, LocalTime hora) {
        if (idPedido <= 0 || idRepartidor <= 0 || fecha == null || hora == null) {
            return false;
        }
        try {
            Entrega e = new Entrega(idPedido, idRepartidor, fecha, hora);
            entregaDAO.create(e);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Entrega> obtenerTodasEntregas() {
        try {
            return entregaDAO.readAll();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean actualizarEntrega(int id, int idPedido, int idRepartidor, LocalDate fecha, LocalTime hora) {
        if (id <= 0 || idPedido <= 0 || idRepartidor <= 0 || fecha == null || hora == null) {
            return false;
        }
        try {
            Entrega e = new Entrega(id, idPedido, idRepartidor, fecha, hora);
            entregaDAO.update(e);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarEntrega(int id) {
        try {
            entregaDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public List<Entrega> buscarPorPedido(int idPedido) {
        
        return obtenerTodasEntregas();
    }
}
