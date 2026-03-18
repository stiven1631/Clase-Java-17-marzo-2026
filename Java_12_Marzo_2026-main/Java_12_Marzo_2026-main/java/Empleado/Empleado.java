package Empleado;

public class Empleado {

    // Atributos
    private String nombre;
    private double salario;

    // Constructor
    public Empleado(String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
        
    }
// Metodo
public void trabajar(){
    System.out.println(nombre+" esta trabajando y tiene un salario de "+salario);
}
    
}
