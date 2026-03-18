public class ConstructorporDefecto {

    public static void main(String[] args) {
        Persona persona = new Persona();
        persona.mostrar();

    }

}

class Persona {

    String nombre;
    int edad;

    // Constructor por defecto
    Persona() {

        nombre = "Camilo";
        edad = 30;
    }

    // Metodo

    void mostrar() {

        System.out.println("Nombre: " + nombre + "- Edad: " + edad);
    }
}