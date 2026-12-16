/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

import fuente.Tipografias;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.MatteBorder;

/**
 *
 * @author PC
 */
public class LogIn extends JFrame {
    JPanel bgPanel=new JPanel();
    JLabel lblTitulo=new JLabel("Iniciar sesión");
    JLabel lblNumero=new JLabel("Número de empleado");
    JTextField txtNumero=new JTextField("Número de empleado");
    JLabel lblPass=new JLabel("Contraseña");
    JPasswordField txtPass=new JPasswordField("Contraseña");
    JButton btnLogIn=new JButton("Iniciar sesión");
    Empleados usuario;
    public LogIn(){
        initComponents();
    }
    public void initComponents(){
        Tipografias f=new Tipografias();
        bgPanel.setLayout(new BoxLayout(bgPanel,BoxLayout.Y_AXIS));
        
        setLayout(new BorderLayout());
        setSize(800,600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        JPanel pnlTitulo=new JPanel();
        pnlTitulo.setBackground(Color.WHITE);
        pnlTitulo.add(lblTitulo);
        
        JPanel pnlNumero=new JPanel();
        pnlNumero.setBackground(Color.WHITE);
        //pnlNumero.add(lblNumero);
        pnlNumero.add(txtNumero);
        txtNumero.setFont(f.getFont(f.roboto, 1, 14));
        txtNumero.setPreferredSize(new Dimension(200,30));
        lblTitulo.setFont(f.getFont(f.monserrat,1 , 30) );
        
        JPanel pnlPass=new JPanel();
        pnlPass.setBackground(Color.WHITE);
        //pnlPass.add(lblPass);
        pnlPass.add(txtPass);
        txtPass.setForeground(Color.LIGHT_GRAY);
        txtPass.setFont(f.getFont(f.roboto, 1, 14));
        txtPass.setPreferredSize(new Dimension(200,30));
        
        JPanel pnlBoton=new JPanel();
        pnlBoton.setBackground(Color.WHITE);
        pnlBoton.add(btnLogIn);
        //21594
        btnLogIn.setFont(f.getFont(f.roboto, 1, 14));
        btnLogIn.setBackground(Inicio.dodgerBlue);
        btnLogIn.setForeground(Color.WHITE);
        btnLogIn.setBorder(new MatteBorder(1,1,1,1,Inicio.dodgerBlue));
        btnLogIn.setPreferredSize(new Dimension(150,30));
        
        txtPass.setEchoChar((char)0);
        txtPass.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(txtPass.getPassword()).equals("Contraseña")) {
                    txtPass.setText("");
                    txtPass.setForeground(Color.BLACK);
                    txtPass.setEchoChar('•');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(txtPass.getPassword()).isEmpty()) {
                    txtPass.setForeground(Color.GRAY);
                    txtPass.setText("Contraseña");
                    txtPass.setEchoChar((char) 0);
                }
            }
        });
        txtNumero.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (txtNumero.getText().equals("Número de empleado")) {
                    txtNumero.setText("");
                    txtNumero.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (txtNumero.getText().isEmpty()) {
                    txtNumero.setForeground(Color.GRAY);
                    txtNumero.setText("Número de empleado");
                }
            }
        });
        btnLogIn.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseEntered(MouseEvent e){
                btnLogIn.setBackground(Color.WHITE);
                btnLogIn.setForeground(Inicio.dodgerBlue);
            }
            @Override
            public void mouseExited(MouseEvent e){
                btnLogIn.setBackground(Inicio.dodgerBlue);
                btnLogIn.setForeground(Color.WHITE);
            }
        });
        btnLogIn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent evt) {
                if(verificarUsuario()){
                    cuadroDialogo.mostrarMensaje(null,"Bienvenido: "+usuario.nombre,"Bienvenido",cuadroDialogo.informacion);
                    new Inicio(usuario).setVisible(true);
                    dispose();
                }else{
                    cuadroDialogo.mostrarMensaje(null,"Usuario o contraseña incorrectos.","Error",cuadroDialogo.error);
                }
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
        
        bgPanel.add(pnlTitulo);
        bgPanel.add(pnlNumero);
        bgPanel.add(pnlPass);
        bgPanel.add(pnlBoton);
        
        add(bgPanel,BorderLayout.CENTER);
        
    }
    public boolean verificarUsuario(){
        String pass="12345";
        String numero=txtNumero.getText().trim();
        String passUsuario=new String(txtPass.getPassword());
        if(!pass.equals(passUsuario)){
            return false;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader("src/farmacia2/Ficheros/personal.csv"))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos[0].equals(numero)) {
                    usuario=new Empleados(datos);
                    return true;
                }
            }
        } catch (IOException e) {
            cuadroDialogo.mostrarMensaje(null, "Error al leer el archivo.","Error",cuadroDialogo.error);
        }
        return false;

        }
}
