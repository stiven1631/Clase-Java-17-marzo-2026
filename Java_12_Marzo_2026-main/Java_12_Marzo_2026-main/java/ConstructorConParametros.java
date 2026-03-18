public class ConstructorConParametros {

    public static void main(String[]args){
        Animal a2= new Animal("Firulais", 5);
        a2.mostrar();


    }
    
}

class Animal {

    //Atributos

    String nombre;
    int edad;

    //Constructor con parametros

    Animal(String nombre, int edad){

        this.nombre=nombre;
        this.edad=edad;
    }
     // Metodo
     
     void mostrar(){

        System.out.println("Animal: " + nombre + " - Edad: " + edad);
    }
}
