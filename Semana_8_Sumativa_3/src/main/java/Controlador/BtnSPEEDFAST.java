/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Vista.App;
import Vista.SPEEDFAST;
import javax.swing.JButton;

/**
 *
 * @author faxin
 */
public class BtnSPEEDFAST extends JButton {
    public BtnSPEEDFAST(SPEEDFAST ventanaBienvenida){
        
        super("Ingresar");
        addActionListener(e -> {

            App ventanaApp = new App();
            ventanaApp.setVisible(true);

            ventanaBienvenida.dispose();
        });
    }
}
