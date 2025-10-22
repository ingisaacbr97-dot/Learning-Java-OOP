package Logica;

public class POO {
    public static void main(String[] args) {
        System.out.println("Hola");
        Alumno alumno0= new Alumno();
        Alumno alumno1= new Alumno(2,"Isaac","Barrios");

        System.out.println("eL ID de mi alumno 1 es: "+ alumno1.getId());
    }

}
