/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.Queries;

import Conexion.DatabaseConnection;
import Constantes.Parametros;
import DAO.CrudDAO;
import Modelo.Repartidor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class RepartidorDAOImpl implements CrudDAO<Repartidor>{

    @Override
    public void create(Repartidor r) {
        String sql = "INSERT INTO repartidores (nombre) VALUES (?)";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            
            
            st.setString(Parametros.PRIMER_PARAMETRO_INDEX, r.getNombre());
            st.executeUpdate();
            
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    r.setId(rs.getInt(Parametros.PRIMER_PARAMETRO_COLUMNA));
                }
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al insertar repartidor", ex);
        }      
                
    }

    @Override
    public Repartidor read(int id) {
        String sql = "SELECT id, nombre FROM repartidores WHERE id = ?";
        Repartidor consultaRepartidor = null;
        
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);
            
            
            try (ResultSet rs = st.executeQuery()){        
                if(rs.next()){
                    int idConsulta = rs.getInt("id");
                    String nombre = rs.getString("nombre");
                    consultaRepartidor = new Repartidor(idConsulta,nombre);
                }
            }
        
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer repartidor", ex);               
        }
        
        return consultaRepartidor;
    }

    
    
    @Override
    public List<Repartidor> readAll() {
        String sql = "SELECT id, nombre FROM repartidores";
        List<Repartidor> listaRepartidores = new ArrayList<>();
        
        try (Connection conx = DatabaseConnection.connect();                                                
        PreparedStatement st = conx.prepareStatement(sql)){
            
        try (ResultSet rs = st.executeQuery()){
        
            while(rs.next()){
                int idConsulta = rs.getInt("id");
                String nombre = rs.getString("nombre");
                Repartidor r = new Repartidor(idConsulta,nombre);
                listaRepartidores.add(r);
            }
        }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer repartidores", ex);               
        }
        
        return listaRepartidores;
    }

    @Override
    public void update(Repartidor r) {
        String sql = "UPDATE repartidores SET nombre = ? WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
            
            st.setString(Parametros.PRIMER_PARAMETRO_INDEX, r.getNombre());
            st.setInt(Parametros.SEGUNDO_PARAMETRO_INDEX, r.getId());
            st.executeUpdate();
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al actualizar repartidor", ex);
        }      
                               
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM repartidores WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);
            st.executeUpdate();
                   
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al eliminar repartidor", ex);               
        }      
                
    }
}
