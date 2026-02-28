/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import DAO.Queries.RepartidorDAOImpl;
import Modelo.Repartidor;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class RepartidorControlador {
    private RepartidorDAOImpl repartidorDAO;

    public RepartidorControlador() {
        this.repartidorDAO = new RepartidorDAOImpl();
    }

    public boolean registrarRepartidor(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        try {
            Repartidor r = new Repartidor(nombre);
            repartidorDAO.create(r);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Repartidor> obtenerTodosRepartidores() {
        try {
            return repartidorDAO.readAll();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public boolean actualizarRepartidor(int id, String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        try {
            Repartidor r = new Repartidor(id, nombre);
            repartidorDAO.update(r);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarRepartidor(int id) {
        try {
            repartidorDAO.delete(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public List<Repartidor> buscarPorNombre(String nombre) {
        List<Repartidor> todos = obtenerTodosRepartidores();
        List<Repartidor> filtrados = new ArrayList<>();
        for (Repartidor r : todos) {
            if (r.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                filtrados.add(r);
            }
        }
        return filtrados;
    }
}
