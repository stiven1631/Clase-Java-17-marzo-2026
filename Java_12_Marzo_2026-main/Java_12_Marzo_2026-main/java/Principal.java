public class Principal {

    public static void main(String[]args){
        Ejemplo e= new Ejemplo();
        e.publico=10;
        // e.privado=5;
        e.mostrar();


    }
    
}

class Ejemplo{

    public int publico;
    private int privado =10;

    public void mostrar(){
        System.out.println("Acceso privado: "+this.privado );

    }


}