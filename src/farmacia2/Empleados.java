/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

/**
 *
 * @author PC
 */
public class Empleados {
    String numero;
    String nombre;
    String apellidos;
    String curp;
    String foto;
    public Empleados(){
        
    }
    public Empleados(String[] arreglo){
        numero=arreglo[0];
        nombre=arreglo[1];
        apellidos=arreglo[2];
        curp=arreglo[3];
        foto=arreglo[4];
    }
}
