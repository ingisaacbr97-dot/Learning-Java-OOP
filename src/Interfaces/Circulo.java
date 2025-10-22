package Interfaces;

public class Circulo implements Figura, Rotable, Dibujable{
    double radio;

    public Circulo() {
    }

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        double pi = 3.14;
        double resultado = pi*radio*radio;
        return resultado;
    }

    @Override
    public void dibujar() {

    }

    @Override
    public void rotar() {

    }
}
