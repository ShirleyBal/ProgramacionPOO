/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class RegistroMascotas {
    public static void main(String[] args) {
        // Creamos una mascota
        Mascotas mascota1 = new Mascotas("Chuky", "Perro", 11);

        // Mostrar info inicial
        System.out.println("Información inicial:");
        mascota1.mostrarInfo();

        // Simulamos paso de un año
        mascota1.cumplirAnios();
        System.out.println("\nDespués de cumplir un año:");
        mascota1.mostrarInfo();

        // Simulamos paso de otro año
        mascota1.cumplirAnios();
        System.out.println("\nDespués de cumplir otro año:");
        mascota1.mostrarInfo();
    }
}
