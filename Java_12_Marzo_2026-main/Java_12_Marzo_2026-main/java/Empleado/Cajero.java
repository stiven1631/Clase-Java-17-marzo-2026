package Empleado;

public class Cajero extends Empleado{

    // Atributos
    private String turno;

    public Cajero (String nombre, double salario, String turno){

        super(nombre, salario); // Invocar los atributos del empleado
        this.turno = turno; // Especificar los atributos de cajero
    }
    
    // Metodo
    public void mostrarTurno(){
        System.out.println("Turno del cajero: "+turno);
    }
}
