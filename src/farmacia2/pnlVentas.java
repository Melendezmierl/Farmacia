/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import fuente.Tipografias;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 *
 * @author PC
 */
public class pnlVentas extends JPanel {
    JTabbedPane tabs=new JTabbedPane();
    realizarVenta disRVenta=new realizarVenta();
    pnlHistorial disHistorial=new pnlHistorial();
    public pnlVentas(){
        initComponents();
    }
    public void initComponents(){
        Tipografias f=new Tipografias();
        this.setBackground(new Color(197,221,248));
        this.setLayout(new BorderLayout());
        tabs.addTab("Realizar venta",disRVenta);
        tabs.addTab("Historial",disHistorial);
        tabs.setFont(f.getFont(f.monserrat, 1, 16));
        this.add(tabs,BorderLayout.CENTER);
        
        tabs.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int index = tabs.getSelectedIndex();
                if(index==1){
                    disHistorial.imprimir();
                    disHistorial.calcularTotal();
                    disHistorial.bloquearCeldas();
                }
                
            }
         });
    }
}
