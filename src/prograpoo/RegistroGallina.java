/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class RegistroGallina {
    public static void main(String[] args) {
        Gallina gallina1 = new Gallina(1, 2);
        Gallina gallina2 = new Gallina(2, 1);

        gallina1.ponerHuevo();
        gallina1.ponerHuevo();
        gallina1.envejecer();

        gallina2.ponerHuevo();
        gallina2.envejecer();
        gallina2.envejecer();

        System.out.println("\n--- Estado de las gallinas ---");
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}
