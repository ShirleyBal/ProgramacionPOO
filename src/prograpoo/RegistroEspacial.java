/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class RegistroEspacial {
    public static void main(String[] args) {
        NaveEspacial nave1 = new NaveEspacial("Apollo", 50);

        nave1.despegar();
        nave1.avanzar(30);

        nave1.recargarCombustible(40);
        nave1.avanzar(20); 

        System.out.println();
        nave1.mostrarEstado();
    }
}
