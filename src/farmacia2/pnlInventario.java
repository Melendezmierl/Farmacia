/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

/**
 *
 * @author PC
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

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
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.MatteBorder;
import fuente.Tipografias;
/**
 *
 * @author PC
 */
public class pnlInventario extends JPanel{
    static tarjetaProducto panelSeleccionado=null;
    JPanel panelProductos;
    JPanel pnlBotones;
    JScrollPane scroll;
    String[] tuplas=new String[9];
    ArrayList<Producto> arrayProductos=new ArrayList<>();
    static Producto productoSeleccionado;
    Tipografias f=new Tipografias();    
    public pnlInventario(){
        initComponents();
    }
    public void initComponents(){
        
        panelProductos=new JPanel(new GridLayout(0,3,10,10));
        panelProductos.setBackground(Color.WHITE);
        scroll=new JScrollPane(panelProductos);
        imprimir();
        botones();
        
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);
        
        
        add(scroll,BorderLayout.CENTER);
        add(pnlBotones,BorderLayout.SOUTH);
    }

    public void imprimir(){
        arrayProductos.clear();
        panelProductos.removeAll();
        try{
           FileReader archivo=new FileReader("src/farmacia2/Ficheros/Inventario.csv");
           BufferedReader bufer=new BufferedReader(archivo);
           String linea;
           boolean primeraLinea=true;
           String[] aux;
           
           while((linea=bufer.readLine())!=null){
                tuplas=linea.split(",");
                   if(primeraLinea){
                       primeraLinea=false;
                       continue;
                    }else{
                       arrayProductos.add(new Producto(tuplas));
               }
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
        for (Producto p: arrayProductos){
            panelProductos.add(new tarjetaProducto(p));
        }
        panelProductos.revalidate();
        panelProductos.repaint();        
        
    }
    public void botones(){
        pnlBotones=new JPanel(new GridLayout(0,3,10,10));
        pnlBotones.setPreferredSize(new Dimension(Inicio.ancho*3/4,Inicio.alto/4));
        pnlBotones.setBackground(Color.WHITE);
        
        JPanel pnlAgregar=new JPanel();
        JButton btnAgregar=new JButton("Agregar");
        btnAgregar.setFont(f.getFont(f.roboto, 1, 14));
        btnAgregar.setBackground(Inicio.dodgerBlue);
        btnAgregar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnAgregar.setForeground(Color.WHITE);
        pnlAgregar.add(btnAgregar);
        pnlAgregar.setBackground(Color.WHITE);
        btnAgregar.setPreferredSize(new Dimension(150,30));
        
        JPanel pnlEliminar=new JPanel();
        JButton btnEliminar=new JButton("Eliminar");
        btnEliminar.setFont(f.getFont(f.roboto, 1, 14));
        btnEliminar.setBackground(Inicio.crimson);
        btnEliminar.setBorder(new MatteBorder(1,1,1,1,Inicio.crimson));
        btnEliminar.setForeground(Color.WHITE);
        pnlEliminar.add(btnEliminar);
        pnlEliminar.setBackground(Color.WHITE);
        btnEliminar.setPreferredSize(new Dimension(150,30));
        
        JPanel pnlEditar=new JPanel();
        JButton btnEditar=new JButton("Editar");
        btnEditar.setFont(f.getFont(f.roboto, 1, 14));
        btnEditar.setBackground(Inicio.dodgerBlue);
        btnEditar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnEditar.setForeground(Color.WHITE);
        pnlEditar.add(btnEditar);
        pnlEditar.setBackground(Color.WHITE);
        btnEditar.setPreferredSize(new Dimension(150,30));
        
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
       btnAgregar.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e){
               AgregarProducto frameAgregar=new AgregarProducto();
               frameAgregar.setVisible(true);
               imprimir();
           }
       });
       btnEliminar.addMouseListener(new MouseAdapter(){
           @Override
           public void mouseEntered(MouseEvent e){
               btnEliminar.setBackground(Color.WHITE);
               btnEliminar.setForeground(Inicio.crimson);
           }
           @Override
           public void mouseExited(MouseEvent e){
               btnEliminar.setBackground(Inicio.crimson);
               btnEliminar.setForeground(Color.WHITE);
           }
       });
       btnEliminar.addActionListener(new ActionListener(){
           @Override
           public void actionPerformed(ActionEvent e){
               
               if(productoSeleccionado!=null){
                   int opcion=cuadroDialogo.mostrarConfirmacion(null, "Esta seguro de eliminar este producto?", "Advertencia", cuadroDialogo.advertencia);
                   if(opcion==0){
                       if(productoSeleccionado.controlado.equals("Si")){
                           String prompt=cuadroDialogo.pedirEntrada(null, "El medicamento es controlado, ingerese su número de empleado para continuar","Confirmación",cuadroDialogo.pregunta);
                           if(prompt.equals(Inicio.getUsuario().numero)){
                                eliminar();
                                imprimir();
                           }
                           else{
                               cuadroDialogo.mostrarMensaje(null, "Número no coincide", "Error", cuadroDialogo.error);
                           }
                       }else{
                            eliminar();
                            imprimir();
                       }
                   }
               }else{
                   cuadroDialogo.mostrarMensaje(null, "Seleccione un producto.","Advertencia",cuadroDialogo.advertencia);
               }
                   
           }
       });
       btnEditar.addMouseListener(new MouseAdapter(){
           @Override
           public void mouseEntered(MouseEvent e){
               btnEditar.setBackground(Color.WHITE);
               btnEditar.setForeground(Inicio.dodgerBlue);
           }
           @Override
           public void mouseExited(MouseEvent e){
               btnEditar.setBackground(Inicio.dodgerBlue);
               btnEditar.setForeground(Color.WHITE);
           }
       });
       btnEditar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if(productoSeleccionado!=null){
                    new AgregarProducto(productoSeleccionado).setVisible(true);
                    imprimir();
                }else{
                    cuadroDialogo.mostrarMensaje(null, "Seleccione un producto.","Advertencia",cuadroDialogo.advertencia);
                }
            }
           
       });
        
        pnlBotones.add(pnlAgregar);
        pnlBotones.add(pnlEliminar);
        pnlBotones.add(pnlEditar);
    }
    
    
    public void eliminar(){

        String idEliminar =productoSeleccionado.codigoBarras; 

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

                if (!tuplas[0].equals(idEliminar)) { 
                    nuevasLineas.add(linea); 
                }
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/farmacia2/Ficheros/Inventario.csv"))) {
            for (String linea : nuevasLineas) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al escribir en el archivo.","Error",cuadroDialogo.error);
            return;
        }

        cuadroDialogo.mostrarMensaje(null, "Producto eliminado con éxito.","Informacion",cuadroDialogo.informacion);
    }
    public static void actualizarStock(Producto p,int delta){
        int stockNuevo=Integer.parseInt(p.cantidad)+delta;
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
class tarjetaProducto extends JPanel{
    boolean seleccionado=false;
    JPanel bg;
    JPanel pnlTexto;
    tarjetaProducto ref;
    public tarjetaProducto(Producto p){
        Tipografias f=new Tipografias();
        bg=new JPanel(new BorderLayout());
        setPreferredSize(new Dimension(150,180));
        bg.setBackground(Color.WHITE);
        ref=this;
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/"+p.ruta);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception ex){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        JLabel lblImagen= new JLabel(new ImageIcon(icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)));
        
        JLabel lblNombre=new JLabel(p.nombreComercial,JLabel.CENTER);
        lblNombre.setFont(f.getFont(f.roboto, 1, 16));
        pnlTexto=new JPanel(new GridLayout(0,1));
        JLabel lblCodigo=new JLabel("Código de barras: "+p.codigoBarras,JLabel.CENTER);
        lblCodigo.setFont(f.getFont(f.roboto, 0, 14));
        JLabel lblPresentacion=new JLabel("Presentacion:"+p.presentacion,JLabel.CENTER);
        lblPresentacion.setFont(f.getFont(f.roboto, 0, 14));
        pnlTexto.add(lblCodigo);
        pnlTexto.add(lblPresentacion);
        
        bg.add(lblNombre,BorderLayout.NORTH);
        bg.add(lblImagen,BorderLayout.CENTER);
        bg.add(pnlTexto,BorderLayout.SOUTH);
        pnlTexto.setBackground(Color.WHITE);
        setLayout(new BorderLayout());
        add(bg);
        //lblImagen.setToolTipText("Haga doble clic para ver más información y/o añadir existencias.");
        
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                if(e.getClickCount()==2 && e.getButton()==MouseEvent.BUTTON1){
                    if(p.controlado.equals("Si")){
                        String prompt=cuadroDialogo.pedirEntrada(null, "El medicamento es controlado, ingerese su número de empleado para continuar","Confirmación",cuadroDialogo.pregunta);
                        if(prompt.trim().equals(Inicio.getUsuario().numero)){
                            detalles(p);
                        }
                    }else{
                        detalles(p);
                    }
                }else if(e.getClickCount()==1){
                    seleccionado=true;
                    if(pnlInventario.panelSeleccionado!=null){
                        pnlInventario.panelSeleccionado.bg.setBackground(Color.WHITE);
                        pnlInventario.panelSeleccionado.pnlTexto.setBackground(Color.WHITE);
                        pnlInventario.productoSeleccionado=p;
                    }
                    pnlInventario.panelSeleccionado=ref;
                    bg.setBackground(new Color(135, 206, 235));
                    pnlTexto.setBackground(new Color(135, 206, 235));
                }
            }
        });
    }
    public void detalles(Producto p){
        int opcion=cuadroDialogo.mostrarDetalles(null, p);
            if(opcion==0){
                String stock=cuadroDialogo.pedirEntrada(null, "Escriba la cantidad de existencias a agregar: ", "Añadir existencias", cuadroDialogo.pregunta);
                int delta=0;
            if(stock==null||stock.trim().equals("0")||stock.trim().equals("")){
                delta=0;
            }else{
                try{
                    delta=Integer.parseInt(stock);
                }catch(NumberFormatException e){
                    cuadroDialogo.mostrarMensaje(null, "Debe ingresar un valor numérico", "Error", cuadroDialogo.error);
                }
            }
            if(delta!=0){
                int conf=cuadroDialogo.mostrarConfirmacion(null, "¿Esta seguro de añadir esa cantidad al stock?", "Advertencia", cuadroDialogo.advertencia);
                if(conf==0){
                    cuadroDialogo.mostrarMensaje(null, "El stock ha sido actualizado con éxito", "Información", cuadroDialogo.informacion);
                    pnlInventario.actualizarStock(p,delta);
                }
            }
        }
    }
}
