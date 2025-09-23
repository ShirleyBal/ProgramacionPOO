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
        // Instanciar empleados con ambos constructores
        Empleado emp1 = new Empleado(1, "Ana Pérez", "Gerente", 5000.0);
        Empleado emp2 = new Empleado("Carlos Gómez", "Analista");
        Empleado emp3 = new Empleado("María López", "Desarrolladora");

        // Aplicar aumentos de salario
        emp2.actualizarSalario(10.0);   // aumento del 10%
        emp3.actualizarSalario(500);    // aumento fijo de 500

        // Mostrar información con toString()
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());

        // Mostrar total de empleados
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
}
