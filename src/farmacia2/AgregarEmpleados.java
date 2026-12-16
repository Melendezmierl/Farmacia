/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.imageio.ImageIO;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import fuente.Tipografias;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class AgregarEmpleados extends JDialog {
    JPanel bgPanel;
    JTextField txtNombre;
    JTextField txtApellidos;
    JTextField txtCurp;
    JButton btnAgregar;
    JButton btnImagen;
    JScrollPane scroll;
    String numEmpleado="";
    ArrayList<String> curp=new ArrayList<>();
    ArrayList<String> numeros=new ArrayList<>();
    String nombreImagen=null;
    File imagen=null;
    boolean update=false;
    Empleados info=null;
    Tipografias f=new Tipografias();
    public AgregarEmpleados(){
        super();
        initComponents();
    }
    public AgregarEmpleados(Empleados e){
        super();
        initComponents();
        update=true;
        info=e;
        llenarFormulario(e);
    }
    public void initComponents(){
        setSize(800,600);
        setModal(true);
        bgPanel=new JPanel();
        bgPanel.setLayout(new BoxLayout(bgPanel,BoxLayout.Y_AXIS));
        bgPanel.setPreferredSize(new Dimension(700,500));
        bgPanel.setBackground(Color.WHITE);
        cargarEmpleados();
        for(String t: curp){
            System.out.println(t);
        }
        for(String t: numeros){
            System.out.println(t);
        }
        
        JPanel pnlNombre=new JPanel();
        JLabel lblNombre=new JLabel("Nombre(s):");
        lblNombre.setFont(f.getFont(f.roboto, 1, 16));
        txtNombre=new JTextField();
        txtNombre.setFont(f.getFont(f.roboto, 1, 16));
        txtNombre.setPreferredSize(new Dimension(200,30));
        pnlNombre.setBackground(Color.WHITE);
        pnlNombre.add(lblNombre);
        pnlNombre.add(txtNombre);
        
        JPanel pnlApellidos=new JPanel();
        JLabel lblApellidos=new JLabel("Apellidos: ");
        lblApellidos.setFont(f.getFont(f.roboto, 1, 16));
        txtApellidos=new JTextField();
        txtApellidos.setFont(f.getFont(f.roboto, 1, 16));
        txtApellidos.setPreferredSize(new Dimension(200,30));
        pnlApellidos.setBackground(Color.WHITE);
        pnlApellidos.add(lblApellidos);
        pnlApellidos.add(txtApellidos);
        
        JPanel pnlCurp=new JPanel();
        JLabel lblCurp=new JLabel("CURP: ");
        lblCurp.setFont(f.getFont(f.roboto, 1, 16));
        txtCurp=new JTextField();
        txtCurp.setFont(f.getFont(f.roboto, 1, 16));
        txtCurp.setPreferredSize(new Dimension(200,30));
        pnlCurp.setBackground(Color.WHITE);
        pnlCurp.add(lblCurp);
        pnlCurp.add(txtCurp);
        
        JPanel pnlImagen=new JPanel();
        JLabel lblRuta=new JLabel("Foto:");
        lblRuta.setFont(f.getFont(f.roboto, 1, 16));
        btnImagen=new JButton("...");
        btnImagen.setFont(f.getFont(f.roboto, 0, 16));
        btnImagen.setPreferredSize(new Dimension(75,30));
        pnlImagen.setBackground(Color.WHITE);
        pnlImagen.add(lblRuta);
        pnlImagen.add(btnImagen);
        btnImagen.setBackground(Inicio.dodgerBlue);
        btnImagen.setForeground(Color.WHITE);
        btnImagen.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        
        JPanel pnlBoton=new JPanel();
        btnAgregar=new JButton("Agregar");
        btnAgregar.setFont(f.getFont(f.roboto, 0, 16));
        btnAgregar.setPreferredSize(new Dimension(150,30));
        pnlBoton.setBackground(Color.WHITE);
        pnlBoton.add(btnAgregar);
        btnAgregar.setBackground(Inicio.dodgerBlue);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        
        
        btnImagen.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnImagen.setBackground(Color.WHITE);
                btnImagen.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnImagen.setBackground(Inicio.dodgerBlue);
                btnImagen.setForeground(Color.WHITE);
            }
        });
        btnImagen.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                imagen=elegirImagen();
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
        btnAgregar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                if(validacion()){
                    if(update){
                        if(imagen!=null){
                            subirImagen(imagen);
                        }
                        editar();
                    }else{
                        String n=generarNumero();
                        subirImagen(imagen);
                        registrarEmpleado();
                        cuadroDialogo.mostrarMensaje(null, "Emplado agregado con exito. El número asignado es: "+n,"Mensaje",cuadroDialogo.informacion);
                    }
                    
                    dispose();
                }
            }
        });
        txtCurp.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e){
                String curp=txtCurp.getText();
                if(curp.length()>=18){
                    e.consume();
                }
                e.setKeyChar(Character.toUpperCase(e.getKeyChar()));
            }
            
        });
        
        
        bgPanel.add(pnlNombre);
        bgPanel.add(pnlApellidos);
        bgPanel.add(pnlCurp);
        bgPanel.add(pnlImagen);
        bgPanel.add(pnlBoton);
        
        scroll=new JScrollPane(bgPanel);
        add(scroll);
        
    }
    
    public void cargarEmpleados(){
        try{
           FileReader archivo=new FileReader("src/farmacia2/Ficheros/Personal.csv");
           BufferedReader bufer=new BufferedReader(archivo);
           String linea;
           boolean primeraLinea=true;
           String[] aux;
           
           while((linea=bufer.readLine())!=null){
               aux=linea.split(",");

               if(primeraLinea){
                   primeraLinea=false;
               }
               numeros.add(aux[0]);
               curp.add(aux[3]);
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
    }
    public void editar(){
        String tuplaNueva="";
        tuplaNueva+=info.numero;
        tuplaNueva+=","+txtNombre.getText().trim();
        tuplaNueva+=","+txtApellidos.getText().trim();
        tuplaNueva+=","+txtCurp.getText().trim();
        tuplaNueva+=","+nombreImagen;
        String idEliminar =info.curp; 
        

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
                else{
                    nuevasLineas.add(tuplaNueva);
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

        cuadroDialogo.mostrarMensaje(null, "Registro modificado con exito.","Informacion",cuadroDialogo.informacion);
    }

    public String generarNumero(){
        Random r=new Random();
        do{
            numEmpleado="";
            for(int i=0;i<5;i++){
                numEmpleado+=Integer.toString(r.nextInt(10));
            }
            System.out.println(numEmpleado);
        }while(repeticionNumero());
        
        return numEmpleado;
    }
    public boolean repeticionNumero(){
        for(String dato: numeros){
            
            if(dato.equals(numEmpleado)){
                return true;
            }
        }
        return false;
    }
    public boolean repeticionCurp(){
        for(String dato: curp){
            if(!update){
                if(dato.equals(txtCurp.getText())){
                    cuadroDialogo.mostrarMensaje(null, "CURP repetida.","Advertencia",cuadroDialogo.advertencia);
                   return true; 
                }
            }else{
                if(dato.equals(txtCurp.getText())&& !dato.equals(info.curp)){
                    cuadroDialogo.mostrarMensaje(null, "CURP repetida.","Advertencia",cuadroDialogo.advertencia);
                   return true; 
                }
            }
        }
        return false;
    }
    
    public boolean sinRepeticion(){
        return !repeticionCurp() && !repeticionNumero();
    }
    public boolean validacion(){
        if(!(txtNombre.getText().trim()).matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")){
            cuadroDialogo.mostrarMensaje(null, "El nombre no puede contener números o caracteres especiales.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!sinRepeticion()){
            return false;
        }
        if(!(txtApellidos.getText().trim()).matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")){
            cuadroDialogo.mostrarMensaje(null, "Los apellidos no pueden contener números caracteres especiales.","Advertencia",cuadroDialogo.advertencia);
            return false;
            
        }
        if(!(txtCurp.getText().trim()).matches("^[A-Z]{4}\\d{6}[HMX][A-Z]{5}[0-9A-Z]\\d$")){
            cuadroDialogo.mostrarMensaje(null, "Formato de curp invalido.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!update){
            if(imagen==null){
                cuadroDialogo.mostrarMensaje(null, "Escoja una imagen.","Advertencia",cuadroDialogo.advertencia);
                return false;
            }
        }
        return true;
    }
    public void llenarFormulario(Empleados e){
        txtNombre.setText(e.nombre);
        txtApellidos.setText(e.apellidos);
        txtCurp.setText(e.curp);
        nombreImagen=e.foto;
    }
    public void registrarEmpleado(){
        try{
            String tupla="";
            FileWriter fw=new FileWriter("src/farmacia2/ficheros/Personal.csv",true);
            tupla+=numEmpleado;
            tupla+=","+txtNombre.getText().trim();
            tupla+=","+txtApellidos.getText().trim();
            tupla+=","+txtCurp.getText().trim();
            tupla+=","+nombreImagen;
            tupla+="\n";
            fw.write(tupla);
            fw.flush();
            fw.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    public File elegirImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes (*.png, *.jpg)", "jpg", "png"));
        int seleccion = fileChooser.showOpenDialog(null); 
        
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile();
        }
        return null;
    }
    public void subirImagen(File archivo) {
        String rutaImagenes = "src/farmacia2/Imagenes/";
        try {
            BufferedImage imagen = ImageIO.read(archivo);
            String nombreOriginal = archivo.getName().toLowerCase();
            String extension="";

            if (nombreOriginal.endsWith(".png")) {
                extension = "png";
            } else if (nombreOriginal.endsWith(".jpg") || nombreOriginal.endsWith(".jpeg")) {
                extension = "jpg";
            } else {
                cuadroDialogo.mostrarMensaje(null, "Formato de imagen invalido.","Error",cuadroDialogo.error);
            }

            File carpetaDestino = new File(rutaImagenes);
            carpetaDestino.mkdirs();

            String nombreUnico =UUID.randomUUID().toString() + "." + extension;

            File archivoDestino = new File(carpetaDestino, nombreUnico);
            ImageIO.write(imagen, extension, archivoDestino);
            //JOptionPane.showMessageDialog(null, "Imagen guardada correctamente como " + nombreUnico);
            
            nombreImagen=nombreUnico;
        } catch (IOException ex) {
            ex.printStackTrace();
            cuadroDialogo.mostrarMensaje(null, "Error al guardar la imagen.","Error",cuadroDialogo.error);
        }
    }
    
}
