/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.Queries;

import Conexion.DatabaseConnection;
import Constantes.EstadoPedido;
import Constantes.Parametros;
import Constantes.TipoPedido;
import DAO.CrudDAO;
import Modelo.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author faxin
 */
public class PedidoDAOImpl implements CrudDAO<Pedido>{

    @Override
    public void create(Pedido p) {
        String sql = "INSERT INTO pedidos (direccion, tipo, estado) VALUES (?,?,?)";
        
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            
            
            st.setString(Parametros.PRIMER_PARAMETRO_INDEX, p.getDireccion());
            st.setString(Parametros.SEGUNDO_PARAMETRO_INDEX, p.getTipoPedido().name());
            st.setString(Parametros.TERCER_PARAMETRO_INDEX, p.getEstadoPedido().name());
            st.executeUpdate();
            
            try (ResultSet rs = st.getGeneratedKeys()) {
                if (rs.next()) {
                    p.setId(rs.getInt(Parametros.PRIMER_PARAMETRO_COLUMNA));
                }
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al insertar Pedido", ex);
        }      
    }

    @Override
    public Pedido read(int id) {
        String sql = "SELECT id, direccion, tipo, estado FROM pedidos WHERE id = ?";
        Pedido consultaPedido = null;
        
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);           
            
            try (ResultSet rs = st.executeQuery()){        
                if(rs.next()){
                    int idConsulta = rs.getInt("id");
                    String direccion = rs.getString("direccion");
                    String tipoStr = rs.getString("tipo");
                    String estadoStr = rs.getString("estado");
                    
                    TipoPedido tipo = TipoPedido.valueOf(tipoStr);
                    EstadoPedido estado = EstadoPedido.valueOf(estadoStr);                   
                    consultaPedido = new Pedido(idConsulta,direccion,tipo,estado);
                }
            }
        
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer Pedido", ex);               
        }
        
        return consultaPedido;
    }

    @Override
    public List<Pedido> readAll() {
        String sql = "SELECT id, direccion, tipo, estado FROM pedidos";
        List<Pedido> listaPedidos = new ArrayList<>();
        
        try (Connection conx = DatabaseConnection.connect();                                                
        PreparedStatement st = conx.prepareStatement(sql)){
            
        try (ResultSet rs = st.executeQuery()){
        
            while(rs.next()){
                int idConsulta = rs.getInt("id");
                String direccion = rs.getString("direccion");
                String tipoStr = rs.getString("tipo");
                String estadoStr = rs.getString("estado");

                TipoPedido tipo = TipoPedido.valueOf(tipoStr);
                EstadoPedido estado = EstadoPedido.valueOf(estadoStr); 
                Pedido p = new Pedido(idConsulta, direccion,tipo, estado);
                listaPedidos.add(p);
            }
        }
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al leer Pedidos", ex);               
        }
        
        return listaPedidos;
    }

    @Override
    public void update(Pedido p) {
        String sql = "UPDATE pedidos SET direccion = ?, tipo = ?, estado = ? WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
            
            st.setString(Parametros.PRIMER_PARAMETRO_INDEX, p.getDireccion());
            st.setString(Parametros.SEGUNDO_PARAMETRO_INDEX, p.getTipoPedido().name());
            st.setString(Parametros.TERCER_PARAMETRO_INDEX, p.getEstadoPedido().name());
            st.setInt(Parametros.CUARTO_PARAMETRO_INDEX, p.getId());
            st.executeUpdate();
            
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al actualizar Pedido", ex);
        }      
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pedidos WHERE id = ?";
        
        try (Connection conx = DatabaseConnection.connect();                                                
            PreparedStatement st = conx.prepareStatement(sql)){
        
            st.setInt(Parametros.PRIMER_PARAMETRO_INDEX, id);
            st.executeUpdate();
                   
        }catch(SQLException ex){
            ex.printStackTrace();
            throw new RuntimeException("Error al eliminar Pedido", ex);               
        }                     
    }   
}
