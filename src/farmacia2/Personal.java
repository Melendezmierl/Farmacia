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

/**
 *
 * @author PC 
 */
public class Personal extends JPanel {
    JTabbedPane tabs=new JTabbedPane();
    pnlEmpleados disEmpleados=new pnlEmpleados();
    public Personal(){
        initComponents();
    }
    public void initComponents(){
        Tipografias f=new Tipografias();
        this.setBackground(new Color(197,221,248));
        this.setLayout(new BorderLayout());
        tabs.addTab("Empleado",disEmpleados);
        this.add(tabs,BorderLayout.CENTER);
        tabs.setFont(f.getFont(f.monserrat, 1, 16));
    }
}
