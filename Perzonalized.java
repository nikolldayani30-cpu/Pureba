/**
Descripción del problema: En este código van a mostrar mensajes personalizados
Entradas, numero double
Salidas,Mensaje dependiendo si el numero es positivo, negativo o cero
Ejemplo 4 MENSAJE : El numero es positivo.
-2 Mensaje : El número es negativo
* 
* 
*/


import java.util.Scanner;

public class Perzonalized{
    
    public static void main(String[]args){
        Scanner reader = new Scanner(System.in);

        System.out.println("Ingrese un numero");
        double numero = reader.nextDouble();

        if (numero < 0 ){
            System.out.println("El numero es negativo");
        } else if (numero == 0){
            System.out.println("El numero es cero");
        } else {
            System.out.println("El numero es positivo");
        }

    }
}