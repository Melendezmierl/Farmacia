/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import fuente.Tipografias;
/**
 *
 * @author PC
 */
public class Carrito extends JDialog {
    JPanel pnlBg=new JPanel();
    JPanel contenedor=new JPanel();
    JPanel panelProductos;
    JButton btnFinalizar;
    JButton btnCancelar;
    public static JLabel lblTotal;
    public static ArrayList <tarjeta> arrayPaneles=new ArrayList<>();
    Tipografias f=new Tipografias();
    
    public Carrito(){
        initComponents();
    }
    public void initComponents(){
        setSize(800, 600);
        setLocationRelativeTo(null);
        setTitle("Carrito");
        setModal(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        
        panelProductos = new JPanel();
        panelProductos.setLayout(new BoxLayout(panelProductos, BoxLayout.Y_AXIS));
        
        JScrollPane scroll = new JScrollPane(panelProductos);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
        
        agregarProducto(realizarVenta.carrito.getFirst());
        
        JPanel pnlAccionesVenta=new JPanel(new GridLayout(1,0));
        JPanel pnlFinalizar=new JPanel();
        JPanel pnlCancelar=new JPanel();
        JPanel pnlTotal=new JPanel(new GridLayout(0,1));
        
        btnFinalizar=new JButton("Finalizar");
        btnFinalizar.setBackground(Inicio.dodgerBlue);
        btnFinalizar.setForeground(Color.WHITE);
        btnFinalizar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnFinalizar.setFont(f.getFont(f.roboto, 0, 16));
        btnFinalizar.setPreferredSize(new Dimension(150,30));
        
        btnCancelar=new JButton("Cancelar");
        btnCancelar.setBackground(Inicio.crimson);
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setBorder(new MatteBorder(1,1,1,1,Inicio.crimson));
        btnCancelar.setFont(f.getFont(f.roboto, 0, 16));
        btnCancelar.setPreferredSize(new Dimension(150,30));
        
        JLabel lblTotalT=new JLabel("Total: ",JLabel.CENTER);
        lblTotalT.setFont(f.getFont(f.roboto, 0, 16));
        lblTotal=new JLabel("$"+0,JLabel.CENTER);
        lblTotal.setFont(f.getFont(f.roboto, 0, 16));
        actualizarTotal();
        
        pnlFinalizar.add(btnFinalizar);
        pnlCancelar.add(btnCancelar);
        pnlTotal.add(lblTotalT);
        pnlTotal.add(lblTotal);
        
        pnlFinalizar.setBackground(Color.WHITE);
        pnlCancelar.setBackground(Color.WHITE);
        pnlTotal.setBackground(Color.WHITE);
        
        pnlAccionesVenta.add(pnlFinalizar);
        pnlAccionesVenta.add(pnlCancelar);
        pnlAccionesVenta.add(pnlTotal);
        pnlAccionesVenta.setBorder(new MatteBorder(1,0,0,0,Color.BLACK));
        
        add(pnlAccionesVenta,BorderLayout.SOUTH);
        accionesBotones();
        
    }
    public void accionesBotones(){
            btnFinalizar.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseEntered(MouseEvent e){
                    btnFinalizar.setBackground(Color.WHITE);
                    btnFinalizar.setForeground(Inicio.dodgerBlue);
                }
                @Override
                public void mouseExited(MouseEvent e){
                    btnFinalizar.setBackground(Inicio.dodgerBlue);
                    btnFinalizar.setForeground( Color.WHITE);
                }
            });
            btnFinalizar.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de finalizar la venta?", "Advertencia", cuadroDialogo.advertencia);
                    if(opcion==0){
                        cerrarCarrito();
                        new Ticket(obtenerFecha(),generarFolio()).setVisible(true);
                        realizarVenta.carrito.clear();
                    }
                   
                }
            });
            btnCancelar.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseEntered(MouseEvent e){
                    btnCancelar.setBackground(Color.WHITE);
                    btnCancelar.setForeground(Inicio.crimson);
                }
                @Override
                public void mouseExited(MouseEvent e){
                    btnCancelar.setBackground(Inicio.crimson);
                    btnCancelar.setForeground( Color.WHITE);
                }
            });
            btnCancelar.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de cancelar la venta?","Advertencia",cuadroDialogo.advertencia);
                    if(opcion==0){
                        realizarVenta.ventanaCarrito.cerrarCarrito();
                        realizarVenta.carrito.clear();
                        cuadroDialogo.mostrarMensaje(null, "Venta cancelada","Advertencia",cuadroDialogo.advertencia);
                    }
                }
            });
            addWindowListener(new WindowAdapter(){
                @Override
                public void windowClosing(WindowEvent e){
                    int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de cancelar la venta?","Advertencia",cuadroDialogo.advertencia);
                    if(opcion==0){
                        realizarVenta.ventanaCarrito.cerrarCarrito();
                        realizarVenta.carrito.clear();
                        dispose();
                        cuadroDialogo.mostrarMensaje(null, "Venta cancelada.","Advertencia",cuadroDialogo.advertencia);
                    }
                    
                }
            });
    }
    public void cerrarCarrito(){
        this.dispose();
        arrayPaneles.clear();
        realizarVenta.vendiendo=false;
    }
    public static void actualizarTotal(){
        int total=0;
        for(tarjeta prod: arrayPaneles){
            total+=prod.p.cantidad*prod.p.precio;
        }
        lblTotal.setText("$"+total);
    }
    
    public void agregarProducto(productoCarrito p) {
        tarjeta producto = new tarjeta(p);
        arrayPaneles.add(producto);
        panelProductos.add(producto);
        panelProductos.revalidate();
        panelProductos.repaint();
    }
    public String obtenerFecha(){
        String fecha="";
        LocalDateTime fechaHora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        fecha=fechaHora.format(formato);
        return fecha;
    }
    public String generarFolio(){
        String folio="";
        Random r = new Random();
        char x1=(char) (r.nextInt(26)+'A');
        char x2=(char) (r.nextInt(26)+'A');
        int n=r.nextInt(10);
        SimpleDateFormat dia = new SimpleDateFormat("yyyyMMdd");
        folio = dia.format(new Date());
        folio+=String.valueOf(x1)+String.valueOf(x2)+n;
        
        return folio;
    }
    
    
}
class tarjeta extends JPanel{
        private JLabel cantidadLabel;
        private JLabel totalLabel;
        int index;
        JButton btnMenos;
        JButton btnMas;
        JButton btnEliminar;
        productoCarrito p;
        tarjeta(productoCarrito producto){
        p=producto;
        p.cantidad=1;
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(750, 120));
        setBackground(new Color(255,255,255)); 
        Tipografias f=new Tipografias();
        this.index=realizarVenta.carrito.size()-1;
        
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/proyectou4/Imagenes/Productos/"+producto.ruta);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception e){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        JLabel imagenLabel = new JLabel(new ImageIcon(icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        add(imagenLabel, BorderLayout.WEST);
        
        
        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        infoPanel.setBackground(new Color(255, 255, 255));
        JLabel lblNombre=new JLabel(producto.nombreComercial);
        lblNombre.setFont(f.getFont(f.roboto, 1, 16));
        JLabel lblPrecio=new JLabel("$" + producto.precio);
        lblPrecio.setFont(f.getFont(f.roboto, 0, 16));
        JLabel lblCodigo=new JLabel("Codigo de barras: " + producto.codigoBarras);
        lblCodigo.setFont(f.getFont(f.roboto, 0, 16));
        infoPanel.add(lblNombre);
        infoPanel.add(lblPrecio);
        infoPanel.add(lblCodigo);
        add(infoPanel, BorderLayout.CENTER);
        infoPanel.setBorder(new EmptyBorder(0,15,0,0));
        
        JPanel accionesPanel = new JPanel();
        accionesPanel.setBackground(new Color(255, 255, 255));
        
        btnMenos = new JButton("<html><div style='padding-top:5px;padding-bottom:5px;padding-left:10px;padding-right:10px;'>-</div></html>");
        //btnMenos.setBorder(new EmptyBorder(10,20,10,20));
        cantidadLabel = new JLabel("1", SwingConstants.CENTER);
        cantidadLabel.setFont(f.getFont(f.roboto, 0, 14));
        btnMas = new JButton("<html><div style='padding-top:5px;padding-bottom:5px;padding-left:10px;padding-right:10px;'>+</div></html>");
        //btnMas.setBorder(new EmptyBorder(10,20,10,20));
        
        ImageIcon borrar=new ImageIcon("src/farmacia2/Imagenes/Iconos/Borrar.png");
        ImageIcon borrarHover=new ImageIcon("src/farmacia2/Imagenes/Iconos/BorrarHover.png");
        btnEliminar = new JButton(borrar);
        btnEliminar.setBackground(null);
        btnEliminar.setBorder(new EmptyBorder(5,10,5,10));
        totalLabel = new JLabel("$"+p.precio, SwingConstants.RIGHT);
        totalLabel.setFont(f.getFont(f.roboto, 0, 14));
        
        btnMenos.setBackground(Color.WHITE);
        btnMenos.setForeground( Color.BLACK);
        btnMenos.setBorder(null);
        btnMas.setBackground(Color.WHITE);
        btnMas.setForeground( Color.BLACK);
        btnMas.setBorder(null);
        
        accionesPanel.add(btnMenos);
        accionesPanel.add(cantidadLabel);
        accionesPanel.add(btnMas);
        accionesPanel.add(btnEliminar);
        accionesPanel.add(totalLabel);
        
        add(accionesPanel, BorderLayout.EAST);
        
        btnMenos.addActionListener(e -> modificarCantidad(-1,producto));
        btnMenos.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseEntered(MouseEvent e){
                    btnMenos.setForeground(Inicio.dodgerBlue);
                }
                @Override
                public void mouseExited(MouseEvent e){
                    btnMenos.setForeground(Color.BLACK);
                }
            });
        btnMas.addActionListener(e -> modificarCantidad(1,producto));
        btnMas.addMouseListener(new MouseAdapter(){
                @Override
                public void mouseEntered(MouseEvent e){
                    btnMas.setForeground(Inicio.dodgerBlue);
                }
                @Override
                public void mouseExited(MouseEvent e){
                    btnMas.setForeground( Color.BLACK);
                }
            });
        btnEliminar.addActionListener(e -> {
            int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de remover el producto?","Aviso",cuadroDialogo.advertencia);
                if(opcion==0){
                    Container parent = this.getParent();

                    Carrito.arrayPaneles.remove(this.index);
                    actualizarIndex();
                    Carrito.actualizarTotal();
                    realizarVenta.carrito.remove(this.index);


                    parent.remove(this);
                    parent.revalidate();
                    parent.repaint();
                    if(realizarVenta.carrito.isEmpty()){
                        realizarVenta.ventanaCarrito.cerrarCarrito();
                        realizarVenta.carrito.clear();
                    }
                }
        });
        btnEliminar.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                 btnEliminar.setIcon(borrarHover);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnEliminar.setIcon(borrar);
            }
        
        });
}
    public static void actualizarIndex(){
        int i=0;
        for(tarjeta p: Carrito.arrayPaneles){
            p.index=i;
            
            i++;
        }
    }
    private void modificarCantidad(int delta,productoCarrito producto) {
        int cantidad = producto.cantidad + delta;
        if (cantidad <= 0) {
            cantidad = 1;
        }else if(cantidad >=producto.max){
            cantidad=producto.max;
        }
        producto.cantidad=cantidad;
        cantidadLabel.setText(String.valueOf(cantidad));
        producto.sub=producto.cantidad*producto.precio;
        totalLabel.setText("$"+producto.sub);
        Carrito.actualizarTotal();
    }
    
    
}

