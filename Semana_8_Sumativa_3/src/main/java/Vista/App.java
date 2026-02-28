/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Constantes.Parametros;
import Controlador.BtnJTPEntrega;
import Controlador.BtnJTPPedido;
import Controlador.BtnJTPRepartidor;
import Controlador.EntregaControlador;
import Controlador.PedidoControlador;
import Controlador.RepartidorControlador;
import Vista.Pestanias.JTPEntrega;
import Vista.Pestanias.JTPPedido;
import Vista.Pestanias.JTPRepartidor;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;


/**
 *
 * @author faxin
 */
public class App extends JFrame{
    private JTabbedPane tabbedPane;
    private RepartidorControlador repartidorControlador = new RepartidorControlador();
    private PedidoControlador pedidoControlador = new PedidoControlador();
    private EntregaControlador entregaControlador = new EntregaControlador();
    
    public App() {
        setTitle("SpeedFast - Gestión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(Parametros.WIDTH, Parametros.HEIGHT);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        // Repartidores
        JTPRepartidor vistaRepartidor = new JTPRepartidor();
        new BtnJTPRepartidor(vistaRepartidor, repartidorControlador);
        tabbedPane.addTab("Repartidores", vistaRepartidor);

        // Pedidos
        JTPPedido vistaPedido = new JTPPedido();
        new BtnJTPPedido(vistaPedido, pedidoControlador);
        tabbedPane.addTab("Pedidos", vistaPedido);

        // Entregas (aún sin implementar)
        JTPEntrega vistaEntrega = new JTPEntrega();
        new BtnJTPEntrega(vistaEntrega, entregaControlador, repartidorControlador, pedidoControlador);
        tabbedPane.addTab("Entregas", vistaEntrega);

        add(tabbedPane);

    }
}