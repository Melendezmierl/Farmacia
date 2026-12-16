/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

/**
 *
 * @author PC
 */
public class Producto {
    String codigoBarras;
    String nombreComercial;
    String presentacion;
    String sustanciaActiva;
    String tipo;
    String controlado;
    String cantidad;
    String precio;
    String ruta;
    public Producto(){
        
    }
    public Producto(String[] arreglo){
        this.codigoBarras=arreglo[0];
        this.nombreComercial=arreglo[1];
        this.presentacion=arreglo[2];
        this.sustanciaActiva=arreglo[3];
        this.tipo=arreglo[4];
        this.controlado=arreglo[5];
        this.precio=(arreglo[6]);
        this.cantidad=(arreglo[7]);
        this.ruta=arreglo[8];
    }

}
