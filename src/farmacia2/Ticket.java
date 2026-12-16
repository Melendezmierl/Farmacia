/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;
import fuente.Tipografias;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class Ticket extends JDialog {
    JPanel pnlEncabezado;
    JLabel lblLogo;
    JLabel lblTitulo;
    JLabel lblEmpleado;
    JLabel lblFecha;
    JLabel lblFolio;
    JTable tabla;
    DefaultTableModel modelo;
    JTableHeader header;
    JPanel pnlPie;
    JLabel lblTotal;
    JButton btnCerrar;
    String folio="";
    String fecha="";
    JScrollPane scroll;
    TableColumnModel columnas;
    boolean consulta=false;
    Tipografias f=new Tipografias();
    public Ticket(String fecha, String folio,boolean consulta){
        super();
        this.consulta=true;
        this.fecha=fecha;
        this.folio=folio;
        initComponents();
        setModal(true);
    }
    public Ticket(String fecha, String folio){
        super();
        this.fecha=fecha;
        this.folio=folio;
        initComponents();
        setModal(true);
    }
    public void initComponents(){
        setSize(800,600);
        pnlEncabezado=new JPanel(new BorderLayout());
        if(!consulta){
            for(productoCarrito p: realizarVenta.carrito){
                registrarVenta(p);
                actualizarStock(p);
            }
        }
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/Iconos/Logo_vectores.png");
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        JPanel pnlLogo=new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblLogo= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH)));
        pnlLogo.add(lblLogo);
        pnlLogo.setBackground(Color.WHITE);
        
        JPanel pnlInfo=new JPanel();
//        pnlInfo.setLayout(new BoxLayout(pnlInfo,BoxLayout.Y_AXIS));
        pnlInfo.setLayout(new GridLayout(0,1));
        
        lblTitulo=new JLabel("PHARMAPIT",JLabel.CENTER);
        lblTitulo.setFont(f.getFont(f.robotoMono, 1, 25));
        lblEmpleado=new JLabel("Atendio: "+Inicio.getUsuario().nombre+" "+Inicio.getUsuario().apellidos,JLabel.CENTER);
        lblEmpleado.setFont(f.getFont(f.robotoMono, 0, 14));
        lblFecha=new JLabel("Fecha: "+fecha,JLabel.CENTER);
        lblFecha.setFont(f.getFont(f.robotoMono, 0, 14));
        lblFolio=new JLabel("Folio: "+folio,JLabel.CENTER);
        lblFolio.setFont(f.getFont(f.robotoMono, 0, 14));
        pnlInfo.add(lblTitulo);
        pnlInfo.add(lblEmpleado);
        pnlInfo.add(lblFecha);
        pnlInfo.add(lblFolio);
        pnlInfo.setBackground(Color.WHITE);
        pnlEncabezado.add(pnlLogo,BorderLayout.NORTH);
        pnlEncabezado.add(pnlInfo,BorderLayout.CENTER);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        

        String[] columnasTitulos={"Cantidad","Nombre c.", "Presentación","Subtotal"};
        tabla=new JTable();
        modelo=new DefaultTableModel(columnasTitulos,0);
        scroll=new JScrollPane(tabla);
        columnas=tabla.getColumnModel();
        header=tabla.getTableHeader();
        header.setFont(f.getFont(f.robotoMono, 1, 16));
        header.setBackground(new Color(245,245,245));
//        header.setForeground(Color.WHITE);
        tabla.setRowHeight(30);
        scroll.getViewport().setBackground(new Color(255, 255, 255));
        llenarTicket();
        
        tabla.setFont(f.getFont(f.robotoMono, 0, 14));
        pnlEncabezado.setBackground(Color.WHITE);
        
        
        pnlPie=new JPanel();
        pnlPie.setBackground(Color.WHITE);
        pnlPie.setLayout(new GridLayout(0,1));
        
        lblTotal=new JLabel("Total: "+Integer.toString(calcularTotal()),JLabel.CENTER);
        lblTotal.setFont(f.getFont(f.robotoMono, 0, 16));
        btnCerrar=new JButton("Cerrar");
        JPanel pnlBoton=new JPanel();
        pnlBoton.add(btnCerrar);
        pnlPie.add(lblTotal);
        pnlPie.add(pnlBoton);
        pnlBoton.setBackground(Color.WHITE);
        btnCerrar.setFont(f.getFont(f.roboto, 1, 14));
        btnCerrar.setBackground(Inicio.dodgerBlue);
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnCerrar.setPreferredSize(new Dimension(100,30));
        
        add(pnlEncabezado,BorderLayout.NORTH);
        add(scroll,BorderLayout.CENTER);
        add(pnlPie,BorderLayout.SOUTH);
        
        btnCerrar.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnCerrar.setBackground(Color.WHITE);
                btnCerrar.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnCerrar.setBackground(Inicio.dodgerBlue);
                btnCerrar.setForeground(Color.WHITE);
            }
        });
        
        
        btnCerrar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Estas seguro de cerrar el ticket de compra?", "Advertencia", cuadroDialogo.advertencia);
                if(opcion==0){
                    realizarVenta.carrito.clear();
                    dispose();
                }
            }
            
        });
        this.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Estas seguro de cerrar el ticket de compra?", "Advertencia", cuadroDialogo.advertencia);
                if(opcion==0){
                    realizarVenta.carrito.clear();
                    dispose();
                }
            }
        });
        
        
        
    }
    public void llenarTicket(){
        String[] fila=new String[4];
        for(productoCarrito p: realizarVenta.carrito){
            fila[0]=Integer.toString(p.cantidad);
            fila[1]=p.nombreComercial;
            fila[2]=p.presentacion;
            fila[3]=Integer.toString(p.sub);
            modelo.addRow(fila);
        }
        tabla.setModel(modelo);
        
        for(int i=0;i<tabla.getColumnCount();i++){
            columnas.getColumn(i).setPreferredWidth(this.getWidth()/4);  
        }
    }
    public int calcularTotal(){
        int total=0;
        
        for(int i=0;i<tabla.getRowCount();i++){
            total+= Integer.parseInt(tabla.getValueAt(i, 3).toString());
        }
        
        return total;
    }
    public void registrarVenta(productoCarrito p){
        try{
            String tupla="";
            FileWriter fw=new FileWriter("src/farmacia2/ficheros/ventas.csv",true);
            tupla+=p.codigoBarras;
            tupla+=","+p.nombreComercial;
            tupla+=","+p.presentacion;
            tupla+=","+p.sustanciaActiva;
            tupla+=","+p.tipo;
            tupla+=","+p.controlado;
            tupla+=","+p.precio;
            tupla+=","+p.cantidad;
            tupla+=","+p.sub;
            tupla+=","+fecha;
            tupla+=","+folio;
            tupla+=","+Inicio.getUsuario().nombre+" "+Inicio.getUsuario().apellidos;
            tupla+="\n";
            fw.write(tupla);
            fw.flush();
            fw.close();
        }catch(IOException e){
            e.printStackTrace();
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
    }
    public void actualizarStock(productoCarrito p){
        int stockNuevo=p.max-p.cantidad;
        String tuplaNueva="";
        tuplaNueva+=p.codigoBarras;
        tuplaNueva+=","+p.nombreComercial;
        tuplaNueva+=","+p.presentacion;
        tuplaNueva+=","+p.sustanciaActiva;
        tuplaNueva+=","+p.tipo;
        tuplaNueva+=","+p.controlado;
        tuplaNueva+=","+p.precio;
        tuplaNueva+=","+stockNuevo;
        tuplaNueva+=","+p.ruta;
        String idEditar =p.codigoBarras; 

        List<String> nuevasLineas = new ArrayList<>();

        try (BufferedReader bufer = new BufferedReader(new FileReader("src/farmacia2/Ficheros/Inventario.csv"))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = bufer.readLine()) != null) {
                String[] tuplas = linea.split(",");

                if (primeraLinea) {
                    nuevasLineas.add(linea);
                    primeraLinea = false;
                    continue;
                }

                if (!tuplas[0].equals(idEditar)) { 
                    nuevasLineas.add(linea); 
                }else{
                    nuevasLineas.add(tuplaNueva);
                }
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al leer el archivo.","Error",cuadroDialogo.error);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/farmacia2/Ficheros/Inventario.csv"))) {
            for (String linea : nuevasLineas) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al escribir el archivo.","Error",cuadroDialogo.error);
            return;
        }
    }
}
