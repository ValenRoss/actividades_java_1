package Actividades;
/*Escribir un programa en Java que permita ingresar 10 enteros positivos por teclado (validar que sea positivo), 
determine y muestre un mensaje «Correcto» si el numero N es múltiplo de 5 y se encuentra entre los 25 primeros 
números decimales. Al finalizar mostrar la cantidad de Enteros que cumplen la condición y su promedio. 
Utilice el ciclo más apropiado. */

/*
 * Input --> Solicitar al usuario valores a leer por metodo scanner y contar cada iteracion.

 * Proceso --> A cada valor leido realizar las operaciones %2, %5 --> para determinar si son positivos y multiples de 5
 * Ademas si el valor es menor que 25 agregar valor a contrador por ciclo if.
 * Sumar cada valor obtenido y dividir para obtener el promedio.
 
 * Output --> Expresar al usuario los distintos requesitos (cantidad de positivos, multiplos de 5, menores que 25)
 */

import java.util.Scanner;

public class Actividad_1_B {
    public static void main(String[] args) {
        int contador = 0, contador25Dig = 0, multi5 = 0, suma = 0, contPos = 0, valor = 0, sumaM = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Ingresa el valor para continuar: ");
            valor = lectorNumeros(sc);
            suma += valor;
            valorPos(valor);
            if (valor % 2 == 0) {
                contPos++;
            }
            if (valor % 5 == 0) {
                multi5++;
            } 
            if (valor < 25){
                contador25Dig++;
            }
            contador++;
        } while (contador < 10);
        suma /= contador;
        System.out.println("El promedio de los valores ingresados es de: " + suma);
        System.out.println("La cantidad de numeros enteros son: " + contPos);
        System.out.println("Los multiples de 5 son: " + multi5);
        System.out.println("Los enteros ingresados que se encuentran entre los primeros 25 numeros decimales son: " + contador25Dig);
        System.out.println("=========================Codigo Finalizado=========================");
        System.out.println("||                                                               ||");
        System.out.println("||                                                               ||");
        System.out.println("=========================Hasta la proxima!=========================");
    }   
    //////Metodo Lector de numeros
    public static int lectorNumeros (Scanner sc){
        boolean vError = false;
        int valor = 0;
        do {
            try {
                valor = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Valor invalido...");
            }  
        } while (vError);
        return valor;
    }
    //////Metodo valores Positivos
    public static void valorPos (int x){
        if (x % 2 == 0) {
            System.out.println("Correcto");
        }
    }
    
}
