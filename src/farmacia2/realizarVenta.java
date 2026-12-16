/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import fuente.Tipografias;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class realizarVenta extends JPanel {
    JScrollPane scroll;
    JPanel bg;
    public static Carrito ventanaCarrito;
    public static ArrayList <productoCarrito> carrito=new ArrayList<>();
    public static boolean vendiendo=false;
    public realizarVenta(){
        initComponents();
    }
    public void initComponents(){

        bg=new JPanel(new GridLayout(0, 5, 10, 10));
        setLayout(new BorderLayout());
        bg.setBackground(new Color(255,255,255));
        setBackground(new Color(255,255,255));
        
        bg.setBorder(null);
        
        cargarProductos();
        int cantidad = bg.getComponentCount();
        int filas = (int) Math.ceil(cantidad / 5.0);
        bg.setPreferredSize(new Dimension(1000, filas * 220));
        scroll=new JScrollPane(bg);
        scroll.setBorder(null);
        add(scroll,BorderLayout.CENTER);
        JPanel padding=new JPanel();
        padding.setPreferredSize(new Dimension (Inicio.ancho*3/4,75));
        padding.setBackground(new Color(255,255,255));
        add(padding,BorderLayout.SOUTH);
    }
    
    public void cargarProductos(){
        bg.removeAll();
        try{
           FileReader archivo=new FileReader("src/farmacia2/Ficheros/Inventario.csv");
           BufferedReader bufer=new BufferedReader(archivo);
           String linea;
           boolean primeraLinea=true;
           String[] aux;
           
           while((linea=bufer.readLine())!=null){
               aux=linea.split(",");

               if(primeraLinea){
                   primeraLinea=false;
               }else{
                   bg.add(new productos(aux));
               }
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
        bg.revalidate();
        bg.repaint();
    }
}
class productos extends JPanel{
    public productos(String[] arreglo){
        Tipografias f=new Tipografias();
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension((Inicio.ancho*3/4)/5, 200));
        setBackground(Color.WHITE);

        ImageIcon icon;
        try {
            icon = new ImageIcon("src/farmacia2/Imagenes/"+arreglo[8]);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception e){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        };
        JLabel imagenLabel = new JLabel(new ImageIcon(icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH)));
        add(imagenLabel, BorderLayout.NORTH);

        JLabel nombreLabel = new JLabel(arreglo[1], SwingConstants.CENTER);
        add(nombreLabel, BorderLayout.CENTER);
        nombreLabel.setFont(f.getFont(f.roboto, 1, 18));

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
        JLabel precioLabel = new JLabel("$" + arreglo[6], SwingConstants.CENTER);
        precioLabel.setFont(f.getFont(f.roboto, 0, 16));
        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setFont(f.getFont(f.roboto, 1, 14));
        btnAgregar.setPreferredSize(new Dimension(this.getWidth(),30));
        
        if(Integer.parseInt(arreglo[7])==0){
            btnAgregar.setEnabled(false);
        }
        if(arreglo[5].equals("Si")){
            
        }
        bottomPanel.add(precioLabel);
        bottomPanel.add(btnAgregar);
        bottomPanel.setBackground(Color.WHITE);
        
        btnAgregar.setBackground(Inicio.dodgerBlue);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        
        add(bottomPanel, BorderLayout.SOUTH);
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            
            public void actionPerformed(ActionEvent e) {
                if(repeticion(arreglo)){
                    cuadroDialogo.mostrarMensaje(null, "El producto ya está en el carrito","Advertencia",cuadroDialogo.advertencia);
                    realizarVenta.ventanaCarrito.toFront();
                }else if(verificacionControlado(arreglo[5])){
                    if(!realizarVenta.vendiendo){
                        realizarVenta.carrito.add(new productoCarrito(arreglo));
                        realizarVenta.ventanaCarrito =new Carrito();
                        realizarVenta.ventanaCarrito.actualizarTotal();
                        realizarVenta.ventanaCarrito.setVisible(true);
                        realizarVenta.vendiendo=true;
                        
                    }else{
                        realizarVenta.carrito.add(new productoCarrito(arreglo));
                        realizarVenta.ventanaCarrito.agregarProducto(realizarVenta.carrito.get(realizarVenta.carrito.size()-1));
                        realizarVenta.ventanaCarrito.actualizarTotal();
                        realizarVenta.ventanaCarrito.toFront();
                        
                    }
                }
            }
        });
        btnAgregar.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnAgregar.setBackground(Color.WHITE);
                btnAgregar.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnAgregar.setBackground(Inicio.dodgerBlue);
                btnAgregar.setForeground(Color.WHITE);
            }
        });
    }
    public boolean repeticion(String[] datos){
        for(productoCarrito p: realizarVenta.carrito){
            if((datos[0]).equals(p.codigoBarras)){
                return true;
            }
        }
        return false;
    }
    public boolean verificacionControlado(String controlado){
        if(controlado.equals("Si")){
            String prompt=cuadroDialogo.pedirEntrada(null, "El medicamento es controlado, ingerese su número de empleado para continuar","Confirmación",cuadroDialogo.pregunta);
            if(prompt!=null){
                if(!prompt.equals(Inicio.getUsuario().numero)){
                    cuadroDialogo.mostrarMensaje(null, "Número de empleado incorrecto","Número invalido",cuadroDialogo.advertencia);
                    if(realizarVenta.ventanaCarrito!=null){
                        realizarVenta.ventanaCarrito.toFront();
                    }
                    return false;
                }
            }else{
                return false;
            }
            
        }
        return true;
    }
}
