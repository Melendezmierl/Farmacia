/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import fuente.Tipografias;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class Inicio extends JFrame{
    JPanel bgPanel;
    JPanel menuLateral;
    JPanel pnlContenido;
    JPanel pnlEmpleado;
    
    JLabel lblLogo;
    
    JButton btnVenta;
    JButton btnInventario;
    JButton btnPersonal;
    Tipografias f=new Tipografias();
    
    CardLayout lytCard=new CardLayout();
    
    pnlVentas ventas=new pnlVentas();
    Inventario inventario=new Inventario();
    Personal personal=new Personal();
    
    private static Empleados usuario=null;
    static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    public static int ancho=(int) screenSize.getWidth();
    public static int alto=(int) screenSize.getHeight();
    public static Color dodgerBlue=new Color(30,144,255);
    public static Color crimson=new Color(220, 20, 60);
    
    public Inicio(Empleados e){
        usuario=e;
        initComponents();
        
    }
    
    public void initComponents(){
        setLayout(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        
        bg();
        eventos();
    }
    public void bg(){
        bgPanel=new JPanel();
        bgPanel.setSize(screenSize);
        bgPanel.setLayout(null);
        
        
        lateral();
        contenido();
        
        bgPanel.add(menuLateral);
        bgPanel.add(pnlContenido);
        setContentPane(bgPanel);
    }
    public void lateral(){
        menuLateral =new JPanel();
        menuLateral.setLayout(null);
        menuLateral.setBackground(Color.WHITE);
        menuLateral.setBorder(new MatteBorder(0,0,0,10,dodgerBlue));
        menuLateral.setBounds(0, 0, ancho/4, alto);

        lblLogo=new JLabel();
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/Logo.png");
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        
        
        lblLogo.setBackground(Color.GREEN);
        
        lblLogo.setBounds(0, 0, (ancho/4)-10, alto/3);
        int altura = lblLogo.getHeight();
        int largo= (int) (altura * ((double) 585 / 773));
        lblLogo.setIcon(new ImageIcon(icon.getImage().getScaledInstance(largo, altura, Image.SCALE_SMOOTH)));
        
        btnVenta=new JButton("Venta");
        btnVenta.setFont(f.getFont(f.monserrat, 1, 25));
        btnVenta.setBounds(0, alto/3, (ancho/4)-10, 75);
        btnVenta.setForeground(Color.WHITE);
        btnVenta.setBackground(dodgerBlue);
        btnVenta.setBorder(new MatteBorder(5,5,5,0,dodgerBlue));
        
        btnInventario=new JButton("Inventario");
        btnInventario.setFont(f.getFont(f.monserrat, 1, 25));
        btnInventario.setBounds(0, (alto/3)+75, (ancho/4)-10, 75);
        btnInventario.setForeground(Color.WHITE);
        btnInventario.setBackground(dodgerBlue);
        btnInventario.setBorder(new MatteBorder(5,5,5,0,dodgerBlue));
        
        
        btnPersonal=new JButton("Personal");
        btnPersonal.setFont(f.getFont(f.monserrat, 1, 25));
        btnPersonal.setBounds(0, (alto/3)+150, (ancho/4)-10, 75);
        btnPersonal.setForeground(Color.WHITE);
        btnPersonal.setBackground(dodgerBlue);
        btnPersonal.setBorder(new MatteBorder(5,5,5,0,dodgerBlue));
        
        pnlEmpleado=new JPanel();
        pnlEmpleado.setLayout(new BorderLayout());
        pnlEmpleado.setBounds(0, alto-(alto/3), (ancho/4)-10, alto/3);
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/"+usuario.foto);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        JPanel pnlInfo=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel pnlNombre=new JPanel();
        pnlNombre.setLayout(new BoxLayout(pnlNombre,BoxLayout.Y_AXIS));
        JLabel lblImagen= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH)));
        JLabel lblApellido=new JLabel(usuario.apellidos,JLabel.LEFT);
        lblApellido.setFont(f.getFont(f.roboto, 1, 16));
        JLabel lblNombre=new JLabel(usuario.nombre,JLabel.LEFT);
        lblNombre.setFont(f.getFont(f.roboto, 1, 16));
        pnlNombre.add(lblApellido);
        pnlNombre.add(lblNombre);
        pnlNombre.setBackground(Color.WHITE);
        
        pnlInfo.add(lblImagen);
        pnlInfo.add(pnlNombre);
        pnlInfo.setBackground(Color.WHITE);
        
        pnlEmpleado.setBackground(Color.WHITE);
        pnlEmpleado.add(pnlInfo,BorderLayout.CENTER);

        
        menuLateral.add(lblLogo);
        menuLateral.add(btnVenta);
        menuLateral.add(btnInventario);
        menuLateral.add(btnPersonal);
        menuLateral.add(pnlEmpleado);
    }
    public void contenido(){
        pnlContenido=new JPanel();
        pnlContenido.setBackground(Color.RED);
        pnlContenido.setBounds(ancho/4,0,ancho*3/4,alto);
        pnlContenido.setLayout(lytCard);
        
        pnlContenido.add(ventas,"ventas");
        pnlContenido.add(inventario,"inventario");
        pnlContenido.add(personal,"personal");
    }
    public void eventos(){
        btnVenta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(realizarVenta.vendiendo){
                    cuadroDialogo.mostrarMensaje(null, "Venta en curso.","Advertencia",cuadroDialogo.advertencia);
                    realizarVenta.ventanaCarrito.toFront();
                }else{
                    lytCard.show(pnlContenido,"ventas");
                    ventas.disHistorial.imprimir();
                    ventas.disRVenta.cargarProductos();
                }
            }
        });
        btnInventario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(realizarVenta.vendiendo){
                    cuadroDialogo.mostrarMensaje(null, "Venta en curso.","Advertencia",cuadroDialogo.advertencia);
                    realizarVenta.ventanaCarrito.toFront();
                }else{
                    lytCard.show(pnlContenido,"inventario");
                    inventario.disInventario.imprimir();
                }
            }
        });
        btnPersonal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(realizarVenta.vendiendo){
                    cuadroDialogo.mostrarMensaje(null, "Venta en curso.","Advertencia",cuadroDialogo.advertencia);
                    realizarVenta.ventanaCarrito.toFront();
                }else{
                    lytCard.show(pnlContenido,"personal");
                    personal.disEmpleados.cargarEmpleados();
                }
            }
        });
        btnVenta.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnVenta.setBackground(Color.WHITE);
                btnVenta.setForeground(dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnVenta.setBackground(dodgerBlue);
                btnVenta.setForeground( Color.WHITE);
            }
        });
        btnInventario.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnInventario.setBackground(Color.WHITE);
                btnInventario.setForeground(dodgerBlue);
            }
             @Override
            public void mouseExited(MouseEvent e){
                btnInventario.setBackground(dodgerBlue);
                btnInventario.setForeground( Color.WHITE);
            }
        });
        btnPersonal.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnPersonal.setBackground(Color.WHITE);
                btnPersonal.setForeground(dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnPersonal.setBackground(dodgerBlue);
                btnPersonal.setForeground( Color.WHITE);
            }
        });
        this.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de salir?", "Advertencia", cuadroDialogo.advertencia);
                if(opcion==0){
                    System.exit(0);
                }
            }
        });
    }

    public static Empleados getUsuario() {
        return usuario;
    }
    

    
}
