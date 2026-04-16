package ejerproducto.interfaz;

import ejerproducto.negocio.Producto;

import java.sql.SQLOutput;
import java.util.Scanner;

public class MainFinal {
    public static void main(String[] args) {
        String nombre;
        double precio=0;
        int stock=0;
        int opc;
        Producto pr1;
        Scanner sc = new Scanner(System.in);


        //leer las variables auxiliares
        System.out.println("Ingrese el precio del producto: ");
        precio = Double.parseDouble(sc.nextLine());

        System.out.println("Ingrese el nombre del producto: ");
        nombre = sc.nextLine();

        System.out.println("Ingrese el stock del producto: ");
        stock = Integer.parseInt(sc.nextLine());



        pr1 = new Producto(nombre,precio,stock);
        do {
            System.out.println("1. Comprar");
            System.out.println("2. Vender");
            System.out.println("3. Mostrar datos");
            System.out.println("4. Salir");
            System.out.println("Ingrese una opción");
            opc = Integer.parseInt(sc.nextLine());
            switch(opc){
                case 1:{
                    int cantidad;
                    System.out.println("Ingrese la cantidad: ");
                    cantidad = Integer.parseInt(sc.nextLine());
                    pr1.abastecer(cantidad);
                    System.out.println("El stock actual es: "+pr1.getStock());
                }break;
                case 2:{
                    int cantidad;
                    System.out.println("Cuánto desea vender");
                    cantidad = Integer.parseInt(sc.nextLine());
                    double ventat= pr1.vender(cantidad);
                    if (ventat>0){
                        System.out.println("El valor a pagar es: "+ventat);
                    }else
                        System.out.println("No se pudo realizar la venta :(");

                }break;
                case 3:{
                    System.out.println("***DATOS DEL PRODUCTO***\n"+pr1);

                }break;
                case 4:{
                    System.out.println("Merci por usar nuestros servicios");
                } default:
                    System.out.println("Opción no válida");
            }
        } while (opc != 4);
    }
}