/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empleadosreg;

/**
 *
 * @author Usuario
 */
public class EmpleadosReg {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Empleado empleado1 = new Empleado(1, "Ana Perez", "Gerente", 5000.0);
        Empleado empleado2 = new Empleado("Pedro Lopez", "Analista");
        Empleado empleado3 = new Empleado("Maria Rodriguez", "Desarrolladora");

       
        empleado2.actualizarSalario(10.0);   
        empleado3.actualizarSalario(500);   


        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        System.out.println(empleado3.toString());


        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}
