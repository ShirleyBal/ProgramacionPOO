/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleadosreg;

/**
 *
 * @author Usuario
 */
public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    private static int totalEmpleados = 0;
    private static int contadorId = 1; 


    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;             
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
        if (id >= contadorId) {
            contadorId = id + 1;
        }
    }

    public Empleado(String nombre, String puesto) {
        this.id = contadorId++;    
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 1000.0;     
        totalEmpleados++;
    }

    public void actualizarSalario(double porcentajeAumento) {
        this.salario += this.salario * (porcentajeAumento / 100);
    }

    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
    }

    public int getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }

    @Override
    public String toString() {
        return "Empleado [ID=" + id + 
               ", Nombre=" + nombre + 
               ", Puesto=" + puesto + 
               ", Salario=" + salario + "]";
    }
}

