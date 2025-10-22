package Herencia;

public class Empleado extends Persona{

        int numeroSeguro;
        String cargo;
        double sueldo;

    public Empleado() {

    }

    public Empleado(int id, String dni, String nombre, String apellido, String domicilio, String telefono, int numeroSeguro, String cargo, double sueldo) {
        super(id, dni, nombre, apellido, domicilio, telefono);
        this.numeroSeguro = numeroSeguro;
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    public int getNumeroSeguro() {
        return numeroSeguro;
    }

    public void setNumeroSeguro(int numeroSeguro) {
        this.numeroSeguro = numeroSeguro;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
