package Empleado;

public class Principal {

    public static void main(String[]args){

        Cajero cajero = new Cajero("Pedro", 2000000, "tarde");


        cajero.mostrarTurno();
        cajero.trabajar();
    }
    
}
