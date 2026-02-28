/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.Queries;

import Conexion.DatabaseConnection;
import Constantes.Parametros;
import DAO.CrudDAO;
import Modelo.Entrega;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class EntregaDAOImpl implements CrudDAO<Entrega>{

    @Override
    public void create(Entrega e) {
      String sql = "INSERT INTO entregas (id_pedido, id_repartidor, fecha, hora) VALUES (?,?,?,?)";
        
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            
            
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, e.getIdPedido());
            st.setInt(Parametros.SEGUNDO_PARAMETRO_INDEX, e.getIdRepartidor());
            st.setDate(Parametros.TERCER_PARAMETRO_INDEX,java.sql.Date.valueOf(e.getFecha()));
            st.setTime(Parametros.CUARTO_PARAMETRO_INDEX, java.sql.Time.valueOf(e.getHora()));
            st.executeUpdate();
            
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setId(rs.getInt(Parametros.PRIMER_PARAMETRO_COLUMNA));
                }
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al insertar Entrega", ex);
        }      
    }

    @Override
    public Entrega read(int id) {
        String sql = "SELECT id, id_pedido, id_repartidor, fecha, hora FROM entregas WHERE id = ?";
        Entrega consultaEntrega = null;
        
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);           
            
            try (ResultSet rs = st.executeQuery()){        
                if(rs.next()){
                    int idConsulta = rs.getInt("id");
                    int idConsultaPedido = rs.getInt("id_pedido");
                    int idConsultaRepartidor = rs.getInt("id_repartidor");
                    LocalDate fecha = rs.getDate("fecha").toLocalDate();
                    LocalTime hora = rs.getTime("hora").toLocalTime();
                    
                    consultaEntrega = new Entrega(idConsulta,idConsultaPedido,idConsultaRepartidor,fecha,hora);
                }
            }
        
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer Entrega", ex);               
        }
        
        return consultaEntrega;
    }

    @Override
    public List<Entrega> readAll() {
        String sql = "SELECT id, id_pedido, id_repartidor, fecha, hora FROM entregas";
        List<Entrega> listaEntrega = new ArrayList<>();
        
        try (Connection conx = DatabaseConnection.connect();                                                
        PreparedStatement st = conx.prepareStatement(sql)){
            
        try (ResultSet rs = st.executeQuery()){
        
            while(rs.next()){
                int idConsulta = rs.getInt("id");
                int idConsultaPedido = rs.getInt("id_pedido");
                int idConsultaRepartidor = rs.getInt("id_repartidor");
                LocalDate fecha = rs.getDate("fecha").toLocalDate();
                LocalTime hora = rs.getTime("hora").toLocalTime();
      
                Entrega e = new Entrega(idConsulta,idConsultaPedido,idConsultaRepartidor,fecha,hora);
                listaEntrega.add(e);
            }
        }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer Entregas", ex);               
        }
        
        return listaEntrega;
    }

    @Override
    public void update(Entrega e) {
        String sql = "UPDATE entregas SET id_pedido = ?, id_repartidor = ?, fecha = ?, hora = ? WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
            
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, e.getIdPedido());
            st.setInt(Parametros.SEGUNDO_PARAMETRO_INDEX, e.getIdRepartidor());
            st.setDate(Parametros.TERCER_PARAMETRO_INDEX,java.sql.Date.valueOf(e.getFecha()));
            st.setTime(Parametros.CUARTO_PARAMETRO_INDEX, java.sql.Time.valueOf(e.getHora()));
            st.setInt(Parametros.QUINTO_PARAMETRO_INDEX, e.getId());
            st.executeUpdate();
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al actualizar Entrega", ex);
        }      
    }
    

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM entregas WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);
            st.executeUpdate();
                   
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al eliminar Entrega", ex);               
        }                     
    }     
}
