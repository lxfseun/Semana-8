/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Constantes.Parametros;
import Controlador.BtnSPEEDFAST;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.*;


/**
 *
 * @author faxin
 */
public class SPEEDFAST extends JFrame{
    
    private final BtnSPEEDFAST btnIngresar;
    
    
    
    public SPEEDFAST(){
        setTitle("SPEEDFAST");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(Parametros.WIDTH_BIENVENIDA,Parametros.HEIGHT_BIENVENIDA);
        setLocationRelativeTo(null);
        setResizable(false);
        
        btnIngresar = new BtnSPEEDFAST(this);
        
        add(UI());
    }
    
    public JPanel UI (){
        JPanel body = new JPanel(new BorderLayout(Parametros.LAYOUT_HORIZONTAL_GAP, Parametros.LAYOUT_VERTICAL_GAP));
        body.setBorder(BorderFactory.createEmptyBorder(Parametros.MARGIN_TOP, Parametros.MARGIN_LEFT, Parametros.MARGIN_BOTTOM, Parametros.MARGIN_RIGHT));
        
        
        JLabel lblBienvenida = new JLabel("Bienvenido a SpeedFast",SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Arial",Font.BOLD,Parametros.TAMANIO_TITULO));
      
        
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER));
        actions.add(btnIngresar);
        
        body.add(lblBienvenida,BorderLayout.CENTER);
        body.add(actions,BorderLayout.SOUTH);
        
        return body;
    }

}
