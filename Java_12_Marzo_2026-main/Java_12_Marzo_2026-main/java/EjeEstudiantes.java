public class EjeEstudiantes {
    
    public static void main(String[]args){

        Estudiante e = new Estudiante ("Sofia", 3);
        e.presentarse();
        
        e.setSemestre(5);
        System.out.println("Nuevo semestre"+e.getSemestre());


    }
}

class Estudiante{


    //Atributos Privados
    private String nombre;
    private int semestre;

    // Constructor con parametros
public Estudiante(String nombre,int semestre){

    this.setNombre(nombre);
    this.setSemestre(semestre);
}

public String getNombre(){
    return nombre;
}

public int getSemestre(){
    return semestre;
}


public void setNombre(String nombre){
    this.nombre=nombre;
}

public void setSemestre(int semestre){
    if (semestre>=1 && semestre<=10){

        this.semestre=semestre;
    }
    else{

        System.out.println("Semestre Invalido");
    }
}

// Metodo presentarse
public void presentarse(){
    System.out.println("Hola, soy "+nombre+" y estoy en semestre "+semestre);
}


}