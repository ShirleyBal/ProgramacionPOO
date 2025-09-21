/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class NaveEspacial {
    private String nombre;
    private int combustible;
    private final int capacidadMaxima = 100; 

    public NaveEspacial(String nombre, int combustibleInicial) {
        this.nombre = nombre;
        if (combustibleInicial <= capacidadMaxima) {
            this.combustible = combustibleInicial;
        } else {
            this.combustible = capacidadMaxima;
        }
    }

    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }
    }

    public void avanzar(int distancia) {
        int consumo = distancia * 2;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzo " + distancia + " unidades. Combustible restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " unidades.");
        }
    }

    public void recargarCombustible(int cantidad) {
        if (combustible + cantidad <= capacidadMaxima) {
            combustible += cantidad;
            System.out.println(nombre + " recarga " + cantidad + " unidades. Combustible: " + combustible);
        } else {
            combustible = capacidadMaxima;
            System.out.println(nombre + " recarga hasta el máximo. Combustible lleno: " + combustible);
        }
    }

    public void mostrarEstado() {
        System.out.println("=== Estado de la nave ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + capacidadMaxima);
    }
}
