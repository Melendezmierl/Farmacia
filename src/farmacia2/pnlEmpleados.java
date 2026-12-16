/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import fuente.Tipografias;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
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
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class pnlEmpleados extends JPanel {
    JPanel pnlBotones;
    JScrollPane scroll;
    String[] tuplas;
    DefaultListModel<Empleados> modeloProductos;
    JList <Empleados>lista;
    ArrayList<Empleados> arrayEmpleados=new ArrayList<>();
    Tipografias f=new Tipografias();
    public pnlEmpleados(){
        initComponents();
    }
    public void initComponents(){
        modeloProductos=new DefaultListModel<>();
        lista =new JList <>(modeloProductos);
        lista.setCellRenderer(new productoRender());
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scroll=new JScrollPane(lista);
        cargarEmpleados();
        botones();
        
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);

        add(scroll,BorderLayout.CENTER);
        add(pnlBotones,BorderLayout.SOUTH);
        lista.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                if(e.getClickCount()==2 && e.getButton()==MouseEvent.BUTTON1){
                    cuadroDialogo.mostrarDetalles(null, lista.getSelectedValue());                    
                }
            }
        });
    }
    public void cargarEmpleados(){
        arrayEmpleados.clear();
        modeloProductos.clear();
        
        try{
           FileReader archivo=new FileReader("src/farmacia2/Ficheros/Personal.csv");
           BufferedReader bufer=new BufferedReader(archivo);
           String linea;
           boolean primeraLinea=true;
           
           while((linea=bufer.readLine())!=null){
                tuplas=linea.split(",");
                   if(primeraLinea){
                       primeraLinea=false;
                       continue;
                    }else{
                       arrayEmpleados.add(new Empleados(tuplas));
               }
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
        for (Empleados e: arrayEmpleados){
            modeloProductos.addElement(e);
        }
        revalidate();
        repaint();
        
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
              AgregarEmpleados ventanaEmpleados=new AgregarEmpleados();
              ventanaEmpleados.setVisible(true);
              cargarEmpleados();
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
            public void actionPerformed(ActionEvent e) {
                int opcion=cuadroDialogo.mostrarConfirmacion(null, "¿Está seguro de eliminar este empleado?", "Advertencia", cuadroDialogo.advertencia);
                    if(opcion==0){
                        if(lista.getSelectedIndex()!=-1){
                        eliminar();
                        cargarEmpleados();
                    }else{
                        cuadroDialogo.mostrarMensaje(null, "Seleccione un  empleado", "Advertencia", cuadroDialogo.advertencia);
                    }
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
                if(lista.getSelectedIndex()!=-1){
                    new AgregarEmpleados(lista.getSelectedValue()).setVisible(true);
                    cargarEmpleados();
                }else{
                    cuadroDialogo.mostrarMensaje(null, "Seleccione un empleado.","Advertencia",cuadroDialogo.advertencia);
                }
            }
           
       });
       
        
        pnlBotones.add(pnlAgregar);
        pnlBotones.add(pnlEliminar);
        pnlBotones.add(pnlEditar);
        
    }
    public void eliminar(){
        
        String idEliminar =lista.getSelectedValue().curp; 
        

        List<String> nuevasLineas = new ArrayList<>();

        try (BufferedReader bufer = new BufferedReader(new FileReader("src/farmacia2/Ficheros/Personal.csv"))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = bufer.readLine()) != null) {
                String[] tuplas = linea.split(",");

                if (primeraLinea) {
                    nuevasLineas.add(linea); 
                    primeraLinea = false;
                    continue;
                }

                if (!tuplas[3].equals(idEliminar)) { 
                    nuevasLineas.add(linea); 
                }
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al leer el archivo.","Error",cuadroDialogo.error);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/farmacia2/Ficheros/Personal.csv"))) {
            for (String linea : nuevasLineas) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al escribir en el archivo.","Error",cuadroDialogo.error);
            e.printStackTrace();
            return;
        }

        cuadroDialogo.mostrarMensaje(null, "Registro eliminado con éxito.","Información",cuadroDialogo.informacion);
    }
}
class productoRender extends JPanel implements ListCellRenderer<Empleados>{
    JLabel lblImagen=new JLabel();
    JPanel pnlInfo=new JPanel();
    public productoRender(){
        setLayout(new BorderLayout(10,10));
        add(lblImagen,BorderLayout.WEST);
        add(pnlInfo,BorderLayout.CENTER);
        pnlInfo.setAlignmentY(Component.CENTER_ALIGNMENT);
        pnlInfo.setLayout(new BoxLayout(pnlInfo,BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(5,5,5,5));
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Empleados> list, Empleados value, int index, boolean isSelected, boolean cellHasFocus) {
        Tipografias f=new Tipografias();
        pnlInfo.setBackground(Color.WHITE);
        pnlInfo.removeAll();
        ImageIcon icon;
        try {
                icon = new ImageIcon("src/farmacia2/Imagenes/"+value.foto);
            if (icon.getIconWidth() == -1) { 
                throw new Exception("Imagen no encontrada");
            }
        }catch(Exception e){
            icon = new ImageIcon("src/farmacia2/Imagenes/pill.png");
        }
        lblImagen.setIcon(new ImageIcon(icon.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH)));
        
        JLabel lblNombre=new JLabel(value.apellidos+" "+value.nombre);
        lblNombre.setFont(f.getFont(f.roboto, 1, 12));
        lblNombre.setPreferredSize(new Dimension(pnlInfo.getWidth(),20));

        JLabel lblNumero=new JLabel("Número de empleado: "+value.numero);
        lblNombre.setPreferredSize(new Dimension(pnlInfo.getWidth(),20));

        lblNumero.setFont(f.getFont(f.roboto, 1, 12));
        JLabel lblCurp=new JLabel("CURP: "+value.curp);
        lblNombre.setPreferredSize(new Dimension(pnlInfo.getWidth(),20));

        lblCurp.setFont(f.getFont(f.roboto, 1, 12));
        pnlInfo.add(lblNombre);
        pnlInfo.add(lblNumero);
        pnlInfo.add(lblCurp);
        
       
        setBackground(isSelected ? new Color(135, 206, 235):Color.WHITE);
        pnlInfo.setBackground(isSelected ? new Color(135, 206, 235):Color.WHITE);
        
        setOpaque(true);
        
        return this;
    }
    
}

