package ejerproducto.negocio;

import java.security.KeyStore;

public class Producto {
    private String nombre;
    private  double precio;
    private int stock;

    public Producto(){
        /*
        Puedo dejar vacio y pone valores por defecto
        puede colocar de forma explicita los valores por defecto de Java
        puede tener valores especofocos
         */
    }

    public Producto(String nombre,double precio, int stock){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    /*
    metodos get (sacar la info de los atrib
    siempre retornar un valor -> generalmente es del mismo tipo de atributo
    no recibe parámetros
     */
    public String getNombre(){
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public int getStock(){
        return stock;
    }
    /*
    metodos set (modificar el valor del atributo)
    generalmente son void
    siempre recibe parámetro -> generalmente es del mismo tipo del atributo
     */
    public void setNombre(String nombre){
            this.nombre = nombre;
    }
    public void setPrecio(double precio) {
        if (precio < 0) {
            precio = 0;
            this.precio = precio;
        }
    }
        public boolean setStock(int stock) {
            if (stock > 0) {
                this.stock = stock;
                return true;
            }
            return false;
        }

        public void abastecer(int cantidad) {
            if (cantidad > 0)
                stock += cantidad;
        }
        public double vender(int cantidad){
        if (cantidad > 0 && stock <= cantidad){
            stock -= cantidad;
            return cantidad *precio;
        }
        return 0;
        }
    //sobreescribir
    @Override //Override para que controle que se escriba bien los metodos
    //tiene solo retornos
    public String toString() {
        return "Nombre: " +nombre+ "\nPrecio: $" +precio+ "\nStock: "+ stock;
    }
}
