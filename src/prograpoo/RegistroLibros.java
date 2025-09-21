/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class RegistroLibros {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Retrato de Dorian Gray", "Oscar Wilde", 1890);

        System.out.println("Información inicial:");
        libro1.mostrarInfo();

        System.out.println("\nIntentando poner un año inválido:");
        libro1.setAnioPublicacion(-1500);

        System.out.println("\nActualizando con un año válido:");
        libro1.setAnioPublicacion(1890);

        System.out.println("\nInformación final:");
        libro1.mostrarInfo();
    }
}
