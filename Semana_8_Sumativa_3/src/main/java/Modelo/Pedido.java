/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Constantes.EstadoPedido;
import Constantes.TipoPedido;

/**
 *
 * @author faxin
 */
public class Pedido {
    private Integer id;
    private String direccion;    
    private TipoPedido tipoPedido;
    private EstadoPedido estadoPedido;

    public Pedido(String direccion, TipoPedido tipoPedido, EstadoPedido estadoPedido) {
        this.direccion = direccion;        
        this.tipoPedido = tipoPedido;
        this.estadoPedido = estadoPedido;
    }
    
    public Pedido(Integer id, String direccion, TipoPedido tipoPedido, EstadoPedido estadoPedido) {
        this.id = id;
        this.direccion = direccion;
        this.estadoPedido = estadoPedido;
        this.tipoPedido = tipoPedido;
    }

    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;    
    }
    
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public TipoPedido getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(TipoPedido tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    @Override
    public String toString() {
        return "Pedido{" + "id=" + id + ", direccion=" + direccion + ", estadoPedido=" + estadoPedido + ", tipoPedido=" + tipoPedido + '}';
    }
    
}
