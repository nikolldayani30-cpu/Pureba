/**
Descripción: ¿Qué hace mi método? 
Mi método guarda un entero y luego retorna al cuadrqdo de ese entero* 
@return int tipo_de_dato descripcion_del_retorno Este retorno es el cuadrado d
del numero que ingresa el ususario
*/

import java.util.Scanner;

public class Square{
    public static int cuadrado(int num){
        return num * num;
    }

    public static void main (String[]args){
        
        Scanner reader = new Scanner(System.in);

        System.out.println("Ingrese su primer numero");
        int num1 = reader.nextInt();

        
        System.out.println("Ingrese su segundo numero");
        int num2 = reader.nextInt();

        int resultado1 = cuadrado(num1);
        int resultado2 = cuadrado(num2);
        System.out.println("El cuadrado del numero ingresado es: "+ resultado1);
        System.out.println("El cuadrado del numero ingresado es: "+ resultado2);
    }
    
    
    


}