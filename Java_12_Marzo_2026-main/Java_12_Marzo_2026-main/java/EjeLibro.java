public class EjeLibro{  //Clase Padre

    public static void main(String[]args){  // Programa principal, esto siempre debe de ir en java

    //Crear el objeto

    Libro miLibro=new Libro();

    // Asignamos valores a los atributos

    miLibro.titulo="Cien años de soledad";
    miLibro.autor="Gabriel Garcia Marquez";
    miLibro.paginas=417;

    // Llamamos el metodo
    miLibro.mostrarInformacion();


    }
}

class Libro{       // Otra clase

    //Atributos
    String titulo;
    String autor;
    int paginas;

    // Metodo
    void mostrarInformacion(){
        System.out.println("Titulo: "+titulo);
        System.out.println("Autor: "+autor);
        System.out.println("Paginas: "+paginas);
    }
    }