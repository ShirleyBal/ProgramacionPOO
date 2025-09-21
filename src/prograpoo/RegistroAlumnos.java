/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prograpoo;

/**
 *
 * @author Usuario
 */
public class RegistroAlumnos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Alumnos alumno1 = new Alumnos("Juan", "Pérez", "Matemáticas", 7.5);

        alumno1.mostrarInfo();

        alumno1.subirCalificacion(1.5);
        alumno1.mostrarInfo();

        alumno1.bajarCalificacion(2.0);
        alumno1.mostrarInfo();
    }
    
}
