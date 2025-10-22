package Logica;

public class Alumno {

    int id;
    String nombre;
    String apellido;


    /*=======   Constructores  =======
     *Son funciones especiales que contienen las clases para permitir la creacion de un objeto
     * 1.Pueden recibir datos/parametros como pueden no recibirlos (Constructor vacío)
     * 2. Se llaman igual que la clase
     * 3. No retornan ni un solo valor (Ni siquiera Void)
     * 4. Generalmente se utilizan dos tipos de constructores
     * A)Constructores vacios
     * B) Constructor con todos los parametros
     *  */


//Constructor VACIO
    //Un constructor Vacio suele crearse para objetos cuyos atributos cargaremos mas adelante
    public Alumno() {
    }
//CONSTRUCTOR CON ATRIBUTOS
    //!!! La palabra reservada this, nos hace local la variable y la hace funcional solo dentro del constructor, no en
    // toda la clase

    public Alumno(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    /*=======   GETTERS y SETTERS   =======
    * Estos siempre van antes de los metodos creados por el programador para usos contextualizados
    * Son metodos especiales que nos permiten invocar los atributos de una clase, desde otra
    *
    * GET-> Puedes obtener los datos
    * SET-> Puedes modificar los datos
    *
    * */

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
//=======   Metodos   =======
    /* 1.Nos ayudan a determinar diferentes acciones a realizar con el objeto
     *  2.Suelen detectarse como verbos: (hacer, leer, mover, sumar)
     *  3.Pueden tomar acciones de entrada, conocidos como parametros (Opcionales) y valores de salida conocidos como variables de retorno
     *  4.Procedimientos [No retornan un valor]
     *  5.Funciones [Retornan un valor]*/

    //Procedimiento
    public void mostrarNombre() {
        System.out.println("Soy un alumno y sé mi nombre");
    }

    //Función
    public void saberAprobado(double calificacion) {
        if (calificacion >= 6) {
            System.out.println("Aprobé la materia");
        } else {
            System.out.println("Pues reprobé, que pdj");
        }


    }


}
