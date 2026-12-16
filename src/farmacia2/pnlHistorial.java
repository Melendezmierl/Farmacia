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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author PC
 */
public class pnlHistorial extends JPanel {
    JPanel panelTabla;
    JPanel pnlInferior;
    JTable tabla=new JTable();
    JScrollPane scroll;
    DefaultTableModel modelo=new DefaultTableModel();
    JTableHeader encabezado;
    TableColumnModel columnas;
    JLabel lblTotal;
    JButton btnTicket;
    String[] tuplas;
    Tipografias f=new Tipografias();
    public pnlHistorial(){
        initComponents();
    }
    public void initComponents(){
        panelTabla=new JPanel(new BorderLayout());
        pnlInferior=new JPanel(new GridLayout(0,1));
        
        pnlInferior.setPreferredSize(new Dimension(Inicio.ancho*3/4,Inicio.alto/4));
        pnlInferior.setBackground(Color.WHITE);
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);
        columnas=tabla.getColumnModel();
        tabla.setBackground(Color.WHITE);
        scroll =new JScrollPane(tabla);
        tabla.setRowHeight(30);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);    
        panelTabla.setPreferredSize(new Dimension(Inicio.ancho*3/4,tabla.getRowCount()*30));
        panelTabla.add(scroll,BorderLayout.CENTER);
        encabezado=tabla.getTableHeader();
        encabezado.setBackground(new Color(245,245,245));
        scroll.getViewport().setBackground(new Color(255, 255, 255));
        encabezado.setFont(f.getFont(f.roboto, 1, 16));
        tabla.setFont(f.getFont(f.roboto, 0, 14));

        lblTotal=new JLabel();
        lblTotal.setFont(f.getFont(f.roboto,1,20));
        JPanel pnlTotal=new JPanel();
        pnlTotal.setBackground(Color.WHITE);
        pnlTotal.add(lblTotal);
        pnlInferior.add(pnlTotal);
        
        JPanel pnlBoton=new JPanel();
        btnTicket=new JButton("Ver ticket");
        pnlBoton.setBackground(Color.WHITE);
        pnlBoton.add(btnTicket);
        pnlInferior.add(pnlBoton);
        
        
        imprimir();
        calcularTotal();
        bloquearCeldas();
        add(panelTabla,BorderLayout.CENTER);
        add(pnlInferior,BorderLayout.SOUTH);
        
        btnTicket.setFont(f.getFont(f.roboto, 1, 16));
        btnTicket.setBackground(Inicio.dodgerBlue);
        btnTicket.setForeground(Color.WHITE);
        btnTicket.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnTicket.setPreferredSize(new Dimension(150,30));
        
        
        btnTicket.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnTicket.setBackground(Color.WHITE);
                btnTicket.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnTicket.setBackground(Inicio.dodgerBlue);
                btnTicket.setForeground(Color.WHITE);
            }
        });
        btnTicket.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if(tabla.getSelectedRow()!=-1){
                    imprimirTicket();
                }else{
                    cuadroDialogo.mostrarMensaje(null, "Primero seleccione una fila", "Advertencia", cuadroDialogo.advertencia);
                }
            }
            
        });
    }
    public void imprimir(){
       modelo.setRowCount(0);
        try{
           FileReader archivo=new FileReader("src/farmacia2/Ficheros/Ventas.csv");
           BufferedReader bufer=new BufferedReader(archivo);
           String linea;
           boolean primeraLinea=true;
           
           while((linea=bufer.readLine())!=null){
               tuplas=linea.split(",");
               if(primeraLinea){
                   modelo.setColumnIdentifiers(tuplas);
                   primeraLinea=false;
               }else{
                   modelo.addRow(tuplas);
               }
           }
           archivo.close();
        }catch(IOException e){
            cuadroDialogo.mostrarMensaje(null, "Archivo no encontrado.","Error",cuadroDialogo.error);
        }
        tabla.setModel(modelo);
        for(int i=0;i<tabla.getColumnCount();i++){
                columnas.getColumn(i).setPreferredWidth(200);  
        }
    }
    public void calcularTotal(){
        int total=0;
        for(int i=0;i<tabla.getRowCount();i++){
            total+= Integer.parseInt(tabla.getValueAt(i, 8).toString());
        }
        lblTotal.setText("Total: "+total);
    }
    public void bloquearCeldas(){
        JTextField celdas=new JTextField();
        celdas.setEditable(false);
        DefaultCellEditor editor=new DefaultCellEditor(celdas);
        for(int i=0;i<tabla.getColumnCount();i++){
            columnas.getColumn(i).setCellEditor(editor);
        }
    }
    public void imprimirTicket(){
        String folio=tabla.getValueAt(tabla.getSelectedRow(), 10).toString();
         String[] fila=new String[11];
        for(int i=0;i<tabla.getRowCount();i++){
            if(tabla.getValueAt(i, 10).toString().equals(folio)){
                for(int j=0;j<11;j++){
                    fila[j]=tabla.getValueAt(i, j).toString();
                }
                realizarVenta.carrito.add(new productoCarrito(fila,Integer.parseInt(fila[7])));
            }
        }
        new Ticket(fila[9],fila[10],true).setVisible(true);
    }
}
