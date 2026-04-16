package negocio;

public class Carro {

    public double velocidad;
    public double potencia;
    //Publico en todo el programa
    public void acelerar(){
        velocidad += potencia;
    }
    //Publico solo en el paquete, en este caso "negocio"

    public void frenar(){
        velocidad /= 2;
    }
}
