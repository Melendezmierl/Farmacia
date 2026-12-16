/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import farmacia2.TextPrompt.TextPrompt;
import fuente.Tipografias;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.imageio.ImageIO;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.MatteBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author PC
 */
public class AgregarProducto extends JDialog {
    
    JPanel bgPanel;
    JScrollPane scrollBg;
    JTextField txtCodigoBarras;
    JTextField txtNombre;
    JList <String> lstPresentacion;
    JComboBox<String> cbxTipos;
    JTextField txtSustancia;
    ButtonGroup grpControlado;
    JRadioButton rbtnSi;
    JRadioButton rbtnNo;
    JTextField txtPrecio;
    JSpinner spnCantidad;
    SpinnerNumberModel modeloCantidad;
    JFileChooser fileRuta;
    JButton btnRuta;
    JButton btnAgregar;
    File destino=null;
    File imagen=null;
    String nombreImagen=null;
    boolean update=false;
    Producto info;
    Tipografias f=new Tipografias();
    String[] presentaciones={"Disolución","Jarabe","Suspensión","Tintura","Infusión","Aerosol","Colirio"
        ,"Inyectable","Extracto","Emulsión","Enema","Colutorio","Gargarismo","Polvo","Granulado","Comprimido","Grageas","Cápsula"
        ,"Píldora","Pasta","Crema","Pomada","Ungüento","Gel","Loción","Supositorio","Anestésico","Tabletas","Solución"};
    String[] tipos={"----------","Analgésico","Antipsicótico","Ansiolítico","Antidepresivo","Sedante","Antiácidos","Diuréticos",
        "Antidiábetico","Antibiótico","Antidiarréico","Laxante","Antihemorrágico","Antihistamínico","Antiséptico","Antiviral"
        ,"Relajante muscular","Vitamínico"};
    public AgregarProducto(){
        initComponents();
    }
    public AgregarProducto(Producto p){
        initComponents();
        update=true;
        info=p;
        llenarFormulario(p);
    }
    public void initComponents(){
        setSize(800,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        bg();
        this.setModal(true);
        setTitle("Agregar producto");
        scrollBg=new JScrollPane(bgPanel);
        
        add(scrollBg);
        
    }
    public void bg(){
        bgPanel=new JPanel();
        bgPanel.setBackground(Color.WHITE);
        bgPanel.setPreferredSize(new Dimension(500,600));
        bgPanel.setLayout(new BoxLayout(bgPanel,BoxLayout.Y_AXIS));
        
        JPanel pnlCodigoBarras=new JPanel();
        pnlCodigoBarras.setBackground(Color.WHITE);
        JLabel lblCodigoBarras=new JLabel("Código de barras:");
        lblCodigoBarras.setFont(f.getFont(f.roboto, 1, 16));
        txtCodigoBarras=new JTextField();
        txtCodigoBarras.setFont(f.getFont(f.roboto, 1, 16));
//        TextPrompt placeHolder=new TextPrompt("Ejemplo: 1234567890",txtCodigoBarras);
        txtCodigoBarras.setPreferredSize(new Dimension(200,30));
        pnlCodigoBarras.add(lblCodigoBarras);
        pnlCodigoBarras.add(txtCodigoBarras);
        
        JPanel pnlNombre=new JPanel();
        pnlNombre.setBackground(Color.WHITE);
        JLabel lblNombre=new JLabel("Nombre comercial:");
        lblNombre.setFont(f.getFont(f.roboto, 1, 16));
        txtNombre=new JTextField();
        txtNombre.setFont(f.getFont(f.roboto, 1, 16));
        txtNombre.setPreferredSize(new Dimension(200,30));
        pnlNombre.add(lblNombre);
        pnlNombre.add(txtNombre);
        
        
        JPanel pnlPresentacion=new JPanel();
        pnlPresentacion.setBackground(Color.WHITE);
        JLabel lblPresentacion=new JLabel("Presentacion:");
        lblPresentacion.setFont(f.getFont(f.roboto, 1, 16));
        lstPresentacion=new JList<>(presentaciones);
        lstPresentacion.setFont(f.getFont(f.roboto, 1, 16));
        JScrollPane scrollPresentacion=new JScrollPane(lstPresentacion);
        scrollPresentacion.setPreferredSize(new Dimension(150,150));
        pnlPresentacion.add(lblPresentacion);
        pnlPresentacion.add(scrollPresentacion);
    

        JPanel pnlTipos=new JPanel();
        pnlTipos.setBackground(Color.WHITE);
        JLabel lblTipos=new JLabel("Tipos:");
        lblTipos.setFont(f.getFont(f.roboto, 1, 16));
        cbxTipos=new JComboBox<>(tipos);
        cbxTipos.setFont(f.getFont(f.roboto, 1, 16));
        cbxTipos.setPreferredSize(new Dimension(200,30));
        cbxTipos.setBackground(Color.WHITE);
        pnlTipos.add(lblTipos);
        pnlTipos.add(cbxTipos);
        
        JPanel pnlSustancia=new JPanel();
        pnlSustancia.setBackground(Color.WHITE);
        JLabel lblSustancia=new JLabel("Sustancia activa:");
        lblSustancia.setFont(f.getFont(f.roboto, 1, 16));
        txtSustancia=new JTextField();
        txtSustancia.setFont(f.getFont(f.roboto, 1, 16));
        txtSustancia.setPreferredSize(new Dimension(200,30));
        pnlSustancia.add(lblSustancia);
        pnlSustancia.add(txtSustancia);
        
        JPanel pnlControlado=new JPanel();
        pnlControlado.setBackground(Color.WHITE);
        JLabel lblControlado=new JLabel("Controlado:");
        lblControlado.setFont(f.getFont(f.roboto, 1, 16));
        rbtnSi=new JRadioButton("Si",false);
        rbtnSi.setFont(f.getFont(f.roboto, 1, 16));
        rbtnSi.setBackground(Color.WHITE);
        rbtnNo=new JRadioButton("No",false);
        rbtnNo.setFont(f.getFont(f.roboto, 1, 16));
        rbtnNo.setBackground(Color.WHITE);
        grpControlado=new ButtonGroup();
        grpControlado.add(rbtnSi);
        grpControlado.add(rbtnNo);
        pnlControlado.add(lblControlado);
        pnlControlado.add(rbtnSi);
        pnlControlado.add(rbtnNo);
        
        JPanel pnlPrecio=new JPanel();
        pnlPrecio.setBackground(Color.WHITE);
        JLabel lblPrecio=new JLabel("Precio:");
        lblPrecio.setFont(f.getFont(f.roboto, 1, 16));
        txtPrecio=new JTextField();
        txtPrecio.setFont(f.getFont(f.roboto, 1, 16));
        txtPrecio.setPreferredSize(new Dimension(100,30));
        pnlPrecio.add(lblPrecio);
        pnlPrecio.add(txtPrecio);
        
        JPanel pnlCantidad=new JPanel();
        pnlCantidad.setBackground(Color.WHITE);
        JLabel lblCantidad=new JLabel("Cantidad:");
        lblCantidad.setFont(f.getFont(f.roboto, 1, 16));
        modeloCantidad=new SpinnerNumberModel(0,0,300,1);
        spnCantidad=new JSpinner(modeloCantidad);
        spnCantidad.setFont(f.getFont(f.roboto, 1, 16));
        spnCantidad.setBackground(Color.WHITE);
        ((JSpinner.DefaultEditor) spnCantidad.getEditor()).getTextField().setEditable(false);
        spnCantidad.setPreferredSize(new Dimension(75,30));
        pnlCantidad.add(lblCantidad);
        pnlCantidad.add(spnCantidad);
        
        JPanel pnlRuta=new JPanel();
        pnlRuta.setBackground(Color.WHITE);
        JLabel lblRuta=new JLabel("Foto:");
        lblRuta.setFont(f.getFont(f.roboto, 1, 16));
        btnRuta=new JButton("...");
        pnlRuta.add(lblRuta);
        pnlRuta.add(btnRuta);
        btnRuta.setFont(f.getFont(f.roboto, 1, 16));
        btnRuta.setBackground(Inicio.dodgerBlue);
        btnRuta.setForeground(Color.WHITE);
        btnRuta.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnRuta.setPreferredSize(new Dimension(75,30));
        
        
        btnRuta.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnRuta.setBackground(Color.WHITE);
                btnRuta.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnRuta.setBackground(Inicio.dodgerBlue);
                btnRuta.setForeground(Color.WHITE);
            }
        });
        btnRuta.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                imagen=elegirImagen();
            }
        });
        
        JPanel pnlAgregar=new JPanel();
        pnlAgregar.setBackground(Color.WHITE);
        btnAgregar=new JButton("Agregar");
        btnAgregar.setPreferredSize(new Dimension(100,30));
        pnlAgregar.add(btnAgregar);
        btnAgregar.setFont(f.getFont(f.roboto, 1, 16));
        btnAgregar.setBackground(Inicio.dodgerBlue);
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnAgregar.setPreferredSize(new Dimension(150,30));
        
        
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
        
        
        
        bgPanel.add(pnlCodigoBarras);
        bgPanel.add(pnlNombre);
        bgPanel.add(pnlPresentacion);
        bgPanel.add(pnlSustancia);
        bgPanel.add(pnlTipos);
        bgPanel.add(pnlControlado);
        bgPanel.add(pnlPrecio);
        bgPanel.add(pnlCantidad);
        bgPanel.add(pnlRuta);
        bgPanel.add(pnlAgregar);
        
        txtCodigoBarras.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e){
                char c=e.getKeyChar();
                if(!Character.isDigit(c)){
                    e.consume();
                }
            }
        });
        txtPrecio.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e){
                char c=e.getKeyChar();
                if(!Character.isDigit(c)){
                    e.consume();
                }
            }
        });
        
        btnAgregar.addActionListener(new ActionListener (){
            @Override
            public void actionPerformed(ActionEvent e){
                if(validacion()){
                    if(update){
                        if(imagen!=null){
                            subirImagen(imagen);
                        }
                        editar();
                    }else{
                        subirImagen(imagen);
                        registrarProducto();
                        cuadroDialogo.mostrarMensaje(null, "Producto agregado exitosamente","Mensaje",cuadroDialogo.informacion);
                    }
                    
                    dispose();
                }
            }
        });
    }
    public boolean verificacionControlado(){
        if(rbtnSi.isSelected()){
            String prompt=cuadroDialogo.pedirEntrada(null, "El medicamento es controlado, ingerese su número de empleado para continuar","Confirmación",cuadroDialogo.pregunta);
            if(prompt!=null){
                if(!prompt.equals(Inicio.getUsuario().numero)){
                    cuadroDialogo.mostrarMensaje(null, "Número de empleado incorrecto","Advertencia",cuadroDialogo.advertencia);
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
                cuadroDialogo.mostrarMensaje(null, "Formato de imagen inválido","Error",cuadroDialogo.error);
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
            cuadroDialogo.mostrarMensaje(null, "Error al guardar la imagen","Error",cuadroDialogo.error);
        }
    }
    public void editar(){
        String tuplaNueva="";
        tuplaNueva+=txtCodigoBarras.getText();
        tuplaNueva+=","+txtNombre.getText();
        tuplaNueva+=","+lstPresentacion.getSelectedValue();
        tuplaNueva+=","+txtSustancia.getText();
        tuplaNueva+=","+(String) cbxTipos.getSelectedItem();
        if(rbtnSi.isSelected()){
            tuplaNueva+=","+"Si";
        }else{
            tuplaNueva+=","+"No";
        }
        tuplaNueva+=","+txtPrecio.getText();
        tuplaNueva+=","+(int)spnCantidad.getValue();
        tuplaNueva+=","+nombreImagen;
        String idEditar =info.codigoBarras; 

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
            cuadroDialogo.mostrarMensaje(null, "Error al leer el archivo","Error",cuadroDialogo.error);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/farmacia2/Ficheros/Inventario.csv"))) {
            for (String linea : nuevasLineas) {
                writer.write(linea);
                writer.newLine();
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al escribir en el archivo","Error",cuadroDialogo.error);
            return;
        }

        cuadroDialogo.mostrarMensaje(null, "Registro modificado con éxito","Información",cuadroDialogo.informacion);
        
    }
    public void llenarFormulario(Producto p){
        txtCodigoBarras.setText(p.codigoBarras);
        txtNombre.setText(p.nombreComercial);
        for (int i=0;i<presentaciones.length;i++){
            if(presentaciones[i].equals(p.presentacion)){
                lstPresentacion.setSelectedIndex(i);
                break;
            }
        }
        txtSustancia.setText(p.sustanciaActiva);
        for (int i=0;i<tipos.length;i++){
            if(tipos[i].equals(p.tipo)){
                cbxTipos.setSelectedIndex(i);
                break;
            }
        }
        if(p.controlado.equals("No")){
            rbtnNo.setSelected(true);
        }else{
            rbtnSi.setSelected(true);
        }
        txtPrecio.setText(p.precio);
        nombreImagen=p.ruta;
        spnCantidad.setValue(Integer.valueOf(p.cantidad));
        spnCantidad.setEnabled(false);
        
    }

    public boolean repeticion(){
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
                    if(!update){
                         if(aux[0].equals(txtCodigoBarras.getText())){
                             archivo.close();
                             return false;
                         }
                    }else{
                        if(aux[0].equals(txtCodigoBarras.getText())&& !info.codigoBarras.equals(aux[0])){
                             archivo.close();
                             return false;
                         }
                    }
               }
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
        return true;
    }
    public boolean validacion(){
        if(!(txtCodigoBarras.getText().trim()).matches("\\d{10}")){
            cuadroDialogo.mostrarMensaje(null, "El código de barras se conforma de 10 dígitos.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!repeticion()){
                cuadroDialogo.mostrarMensaje(null, "Código de barras ya existente.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!(txtNombre.getText().trim()).matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ ]+")){
            cuadroDialogo.mostrarMensaje(null, "El nombre no puede contener caracteres especiales.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(lstPresentacion.getSelectedIndex()==-1){
            cuadroDialogo.mostrarMensaje(null, "Seleccione la presentación del medicamento.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!(txtSustancia.getText().trim()).matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")){
            cuadroDialogo.mostrarMensaje(null, "La sustancia activa no puede contener caracteres especiales.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!verificacionControlado()){
            //JOptionPane.showMessageDialog(null, "Número de empleado incorrecto");
            return false;
        }
        
        if(cbxTipos.getSelectedIndex()==0){
            cuadroDialogo.mostrarMensaje(null, "Seleccione el tipo del medicamento.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(grpControlado.getSelection()==null){
            cuadroDialogo.mostrarMensaje(null, "Seleccione si el medicamento es controlado.","Advertencia",cuadroDialogo.advertencia);
            return false;
        }
        if(!txtPrecio.getText().trim().matches("\\d+")){
            cuadroDialogo.mostrarMensaje(null, "El precio debe ser un valor numérico.","Advertencia",cuadroDialogo.advertencia);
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
    
    public void registrarProducto(){
        try{
            String tupla="";
            FileWriter fw=new FileWriter("src/farmacia2/ficheros/inventario.csv",true);
            tupla+=txtCodigoBarras.getText();
            tupla+=","+txtNombre.getText();
            tupla+=","+lstPresentacion.getSelectedValue();
            tupla+=","+txtSustancia.getText();
            tupla+=","+(String) cbxTipos.getSelectedItem();
            if(rbtnSi.isSelected()){
                tupla+=","+"Si";
            }else{
                tupla+=","+"No";
            }
            tupla+=","+txtPrecio.getText();
            tupla+=","+(int)spnCantidad.getValue();
            tupla+=","+nombreImagen;
            tupla+="\n";
            fw.write(tupla);
            fw.flush();
            fw.close();
        }catch(IOException e){
            e.printStackTrace();
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
    }
}
