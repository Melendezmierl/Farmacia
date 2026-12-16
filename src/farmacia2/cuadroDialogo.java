/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import fuente.Tipografias;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.MatteBorder;
/**
 *
 * @author PC
 */
public class cuadroDialogo {
    static final String informacion="info.png";
    static final String error="error.png";
    static final String advertencia="warning.png";
    static final String pregunta="question.png";
    public static void mostrarMensaje(Component parent, String mensaje, String titulo,String icono) {
        Tipografias f=new Tipografias();
        JPanel bgPanel=new JPanel(new BorderLayout());
        Frame owner = parent instanceof Frame ? (Frame) parent : null;
        JDialog dialogo = new JDialog(owner, titulo, true);
        dialogo.setLayout(new BorderLayout());
        dialogo.setMinimumSize(new Dimension(350,150));
        bgPanel.setBackground(Color.WHITE);
        
        JLabel etiqueta = new JLabel(mensaje,JLabel.CENTER);
        etiqueta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bgPanel.add(etiqueta, BorderLayout.CENTER);
        etiqueta.setFont(f.getFont(f.roboto, 1, 14));
        
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/"+icono);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/info.png");
        }
        JLabel lblIcono= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH)));
        
        bgPanel.add(lblIcono,BorderLayout.WEST);

        JButton botonOK = new JButton("Aceptar");
        botonOK.addActionListener(e -> dialogo.dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonOK);
        panelBoton.setBackground(Color.WHITE);
        bgPanel.add(panelBoton, BorderLayout.SOUTH);
        botonOK.setFont(f.getFont(f.roboto, 1, 14));
        botonOK.setBackground(Inicio.dodgerBlue);
        botonOK.setForeground(Color.WHITE);
        botonOK.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonOK.setPreferredSize(new Dimension(100,30));
        
        
        botonOK.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonOK.setBackground(Color.WHITE);
                botonOK.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonOK.setBackground(Inicio.dodgerBlue);
                botonOK.setForeground(Color.WHITE);
            }
        });

        dialogo.add(bgPanel);
        dialogo.pack();
        dialogo.setLocationRelativeTo(parent);
        dialogo.setVisible(true);
    }
    public static String pedirEntrada(Component parent, String mensaje, String titulo, String icono) {
        final String[] resultado = {null};
        Tipografias f=new Tipografias();
        JPanel bgPanel=new JPanel(new BorderLayout());
        Frame owner = parent instanceof Frame ? (Frame) parent : null;
        JDialog dialogo = new JDialog(owner, titulo, true);
        bgPanel.setLayout(new BorderLayout());

        JLabel etiqueta = new JLabel(mensaje);
        JTextField campoTexto = new JTextField(15);

        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelCentral.add(etiqueta, BorderLayout.NORTH);
        panelCentral.add(campoTexto, BorderLayout.CENTER);
        panelCentral.setBackground(Color.WHITE);
        bgPanel.add(panelCentral, BorderLayout.CENTER);
        bgPanel.setBackground(Color.WHITE);
        campoTexto.setFont(f.getFont(f.roboto, 1, 14));
        etiqueta.setFont(f.getFont(f.roboto, 1, 14));
        
        dialogo.setMinimumSize(new Dimension(350,150));
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/"+icono);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/info.png");
        }
        JLabel lblIcono= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH)));
        
        bgPanel.add(lblIcono,BorderLayout.WEST);

        JButton botonOK = new JButton("Aceptar");
        botonOK.setFont(f.getFont(f.roboto, 1, 14));
        botonOK.setBackground(Inicio.dodgerBlue);
        botonOK.setForeground(Color.WHITE);
        botonOK.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonOK.setPreferredSize(new Dimension(100,30));
        
        
        botonOK.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonOK.setBackground(Color.WHITE);
                botonOK.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonOK.setBackground(Inicio.dodgerBlue);
                botonOK.setForeground(Color.WHITE);
            }
        });
        botonOK.addActionListener(e -> {
            resultado[0] = campoTexto.getText();
            dialogo.dispose();
        });

        JButton botonCancelar = new JButton("Cancelar");
        botonCancelar.setFont(f.getFont(f.roboto, 1, 14));
        botonCancelar.setBackground(Inicio.dodgerBlue);
        botonCancelar.setForeground(Color.WHITE);
        botonCancelar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonCancelar.setPreferredSize(new Dimension(100,30));
        
        
        botonCancelar.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonCancelar.setBackground(Color.WHITE);
                botonCancelar.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonCancelar.setBackground(Inicio.dodgerBlue);
                botonCancelar.setForeground(Color.WHITE);
            }
        });
        botonCancelar.addActionListener(e -> dialogo.dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonOK);
        panelBoton.add(botonCancelar);
        panelBoton.setBackground(Color.WHITE);
        bgPanel.add(panelBoton, BorderLayout.SOUTH);

        
        dialogo.add(bgPanel,BorderLayout.CENTER);
        dialogo.pack();
        dialogo.setLocationRelativeTo(parent);
        dialogo.setVisible(true);

        return resultado[0];
    }
    public static int mostrarConfirmacion(Component parent, String mensaje, String titulo,String icono) {
        final int[] resultado = {-1};
        Tipografias f=new Tipografias();

        JPanel bgPanel=new JPanel(new BorderLayout());
        Frame owner = parent instanceof Frame ? (Frame) parent : null;
        JDialog dialogo = new JDialog(owner, titulo, true);
        dialogo.setLayout(new BorderLayout());

        JLabel etiqueta = new JLabel(mensaje);
        etiqueta.setFont(f.getFont(f.roboto, 1, 14));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bgPanel.add(etiqueta, BorderLayout.CENTER);
        
        bgPanel.setBackground(Color.WHITE);
        dialogo.setMinimumSize(new Dimension(350,150));
        ImageIcon icon;
        try {
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/"+icono);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/info.png");
        }
        JLabel lblIcono= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH)));
        
        bgPanel.add(lblIcono,BorderLayout.WEST);

        JButton botonSi = new JButton("Si");
        botonSi.setFont(f.getFont(f.roboto, 1, 14));
        botonSi.setBackground(Inicio.dodgerBlue);
        botonSi.setForeground(Color.WHITE);
        botonSi.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonSi.setPreferredSize(new Dimension(100,30));
        
        
        botonSi.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonSi.setBackground(Color.WHITE);
                botonSi.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonSi.setBackground(Inicio.dodgerBlue);
                botonSi.setForeground(Color.WHITE);
            }
        });
        botonSi.addActionListener(e -> {
            resultado[0] = 0;
            dialogo.dispose();
        });

        JButton botonNo = new JButton("No");
        botonNo.setFont(f.getFont(f.roboto, 1, 14));
        botonNo.setBackground(Inicio.dodgerBlue);
        botonNo.setForeground(Color.WHITE);
        botonNo.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonNo.setPreferredSize(new Dimension(100,30));
        
        
        botonNo.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonNo.setBackground(Color.WHITE);
                botonNo.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonNo.setBackground(Inicio.dodgerBlue);
                botonNo.setForeground(Color.WHITE);
            }
        });
        botonNo.addActionListener(e -> {
            resultado[0] = 1;
            dialogo.dispose();
        });
        

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonSi);
        panelBoton.add(botonNo);
        panelBoton.setBackground(Color.WHITE);
        bgPanel.add(panelBoton, BorderLayout.SOUTH);

        dialogo.add(bgPanel,BorderLayout.CENTER);
        dialogo.pack();
        dialogo.setLocationRelativeTo(parent);
        dialogo.setVisible(true);

        return resultado[0];
    }
    public static int mostrarDetalles(Component parent, Producto p) {
        final int[] resultado = {-1};
        Tipografias f=new Tipografias();

        JPanel bgPanel=new JPanel(new BorderLayout());
        Frame owner = parent instanceof Frame ? (Frame) parent : null;
        JDialog dialogo = new JDialog(owner, "Detalles", true);
        dialogo.setLayout(new BorderLayout());

        JLabel etiqueta = new JLabel();
        String detalles="<html>Código de baarras: "+p.codigoBarras
                +"<br>Nombre comercial: "+p.nombreComercial
                +"<br>Presentacion: "+p.presentacion
                +"<br>Sustancia activa: "+p.sustanciaActiva
                +"<br>Tipo: "+p.tipo
                +"<br>Controlado: "+p.controlado
                +"<br>Precio: "+p.precio
                +"<br>Stock: "+p.cantidad
                +"</html>";
        etiqueta.setText(detalles);
        etiqueta.setFont(f.getFont(f.roboto, 1, 14));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bgPanel.add(etiqueta, BorderLayout.CENTER);
        
        bgPanel.setBackground(Color.WHITE);
        dialogo.setMinimumSize(new Dimension(350,150));
        ImageIcon icon;
        try {
            icon = new ImageIcon("src/farmacia2/Imagenes/"+p.ruta);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/info.png");
        }
        JLabel lblIcono= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        
        bgPanel.add(lblIcono,BorderLayout.WEST);

        JButton botonSi = new JButton("Añadir existencias");
        botonSi.setFont(f.getFont(f.roboto, 1, 14));
        botonSi.setBackground(Inicio.dodgerBlue);
        botonSi.setForeground(Color.WHITE);
        botonSi.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonSi.setPreferredSize(new Dimension(150,30));
        
        
        botonSi.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonSi.setBackground(Color.WHITE);
                botonSi.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonSi.setBackground(Inicio.dodgerBlue);
                botonSi.setForeground(Color.WHITE);
            }
        });
        botonSi.addActionListener(e -> {
            resultado[0] = 0;
            dialogo.dispose();
        });

        JButton botonNo = new JButton("Cerrar");
        botonNo.setFont(f.getFont(f.roboto, 1, 14));
        botonNo.setBackground(Inicio.dodgerBlue);
        botonNo.setForeground(Color.WHITE);
        botonNo.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonNo.setPreferredSize(new Dimension(150,30));
        
        
        botonNo.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonNo.setBackground(Color.WHITE);
                botonNo.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonNo.setBackground(Inicio.dodgerBlue);
                botonNo.setForeground(Color.WHITE);
            }
        });
        botonNo.addActionListener(e -> {
            resultado[0] = 1;
            dialogo.dispose();
        });
        

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonSi);
        panelBoton.add(botonNo);
        panelBoton.setBackground(Color.WHITE);
        bgPanel.add(panelBoton, BorderLayout.SOUTH);

        dialogo.add(bgPanel,BorderLayout.CENTER);
        dialogo.pack();
        dialogo.setLocationRelativeTo(parent);
        dialogo.setVisible(true);

        return resultado[0];
    }
    public static void mostrarDetalles(Component parent, Empleados e){
        Tipografias f=new Tipografias();
        JPanel bgPanel=new JPanel(new BorderLayout());
        Frame owner = parent instanceof Frame ? (Frame) parent : null;
        JDialog dialogo = new JDialog(owner, "Detalles", true);
        dialogo.setLayout(new BorderLayout());
        dialogo.setMinimumSize(new Dimension(350,150));
        bgPanel.setBackground(Color.WHITE);
        
        JLabel etiqueta = new JLabel();
        String detalles="<html>Apellidos: "+e.apellidos
                +"<br>Nombre: "+e.nombre
                +"<br>Número de empleado: "+e.numero
                +"<br>CURP: "+e.curp
                +"</html>";
        etiqueta.setText(detalles);
        etiqueta.setFont(f.getFont(f.roboto, 1, 14));
        etiqueta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bgPanel.add(etiqueta, BorderLayout.CENTER);
        
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/"+e.foto);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/info.png");
        }
        JLabel lblIcono= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        
        bgPanel.add(lblIcono,BorderLayout.WEST);

        JButton botonOK = new JButton("Aceptar");
        botonOK.addActionListener(evt -> dialogo.dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonOK);
        panelBoton.setBackground(Color.WHITE);
        bgPanel.add(panelBoton, BorderLayout.SOUTH);
        botonOK.setFont(f.getFont(f.roboto, 1, 14));
        botonOK.setBackground(Inicio.dodgerBlue);
        botonOK.setForeground(Color.WHITE);
        botonOK.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        botonOK.setPreferredSize(new Dimension(100,30));
        
        
        botonOK.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                botonOK.setBackground(Color.WHITE);
                botonOK.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                botonOK.setBackground(Inicio.dodgerBlue);
                botonOK.setForeground(Color.WHITE);
            }
        });

        dialogo.add(bgPanel);
        dialogo.pack();
        dialogo.setLocationRelativeTo(parent);
        dialogo.setVisible(true);
    }
}
