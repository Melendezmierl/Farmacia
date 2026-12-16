/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package farmacia2;

/**
 *
 * @author PC
 */
public class productoCarrito {
    String codigoBarras;
    String nombreComercial;
    String presentacion;
    String sustanciaActiva;
    String tipo;
    String controlado;
    int cantidad=1;
    int max;
    int precio;
    int sub;
    String ruta;
    int index;

    public productoCarrito(String[] arreglo) {
        this.codigoBarras = (arreglo[0]);
        this.nombreComercial = arreglo[1];
        this.presentacion = arreglo[2];
        this.sustanciaActiva = arreglo[3];
        this.tipo = arreglo[4];
        this.controlado=arreglo[5];
        this.precio = Integer.parseInt(arreglo[6]);
        this.max = Integer.parseInt(arreglo[7]);
        this.ruta=arreglo[8];
        this.sub=cantidad*precio;
    }
    public productoCarrito(String[] arreglo, int cantidad) {
        this.codigoBarras = (arreglo[0]);
        this.nombreComercial = arreglo[1];
        this.presentacion = arreglo[2];
        this.sustanciaActiva = arreglo[3];
        this.tipo = arreglo[4];
        this.controlado=arreglo[5];
        this.precio = Integer.parseInt(arreglo[6]);
        this.max = Integer.parseInt(arreglo[7]);
        this.ruta=arreglo[8];
        this.cantidad=cantidad;
        this.sub=cantidad*precio;
    }

    
    
}
