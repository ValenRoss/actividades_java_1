package Actividades_2;
/*
    Escribir un programa en Java que permita generar números enteros en forma aleatoria entre [0 y 200] hasta que la sumatoria de los mismos 
    sea mayor a 500. Al finalizar determinar y mostrar:
        La cantidad de números nulos (0) leídos.
        La sumatoria de los números que se encuentran entre el 10 y el 100 (incluidos).
        El promedio de los números menores a 150.
        El número mayor generado y su posición de generación.

* Los números aleatorios se generan con la clase Math. Ó Ramdom. (Ver video de Sitios de la Unidad 1 que hace referencia a estas clases) */

/*
 * Input --> Solicitar al usuario la iteracion para iniciar el llamamo a metodo que realiza al Random..
 * Proceso --> limitar mediante un ciclo la produccion de digitos random.
 * Sumar todos los productos
 * Guardar en variable el numero mayor / los nulos / los numeros entre 10 - 100 / el numero mayor y su posicion.
 * Output --> Expresar al usuario los distintos factores obtenidos / los distintos numeros generados - mayores - entre 10 / 100.
 */


import java.util.Random;
import java.util.Scanner;

public class Actividad_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=========================Codigo Finalizado==========================");
        System.out.println("||      Bienvenido al sistema de generacion Random de Numeros     ||");
        System.out.println("||           Preciosa | S | para iniciar | N | para salir         ||");
        System.out.println("====================================================================");
        //System.out.println("Bienvenido al sistema de generacion Random de Numeros");
        //System.out.println("Previosa | S | para iniciar | N | para salir.");
        String preg = sc.nextLine();
        while (preg.equalsIgnoreCase("S")) {
            randomNum();
            System.out.println("Preiosa | S | para iniciar | N | para salir.");
            preg = sc.nextLine();
        }

    }

    public static void randomNum() {
        int numeroR = 0, sumaNumeroR = 0,numeroMay = 0, numerosM = 0, nulo = 0, contadorNull = 0, contadorMay = 0, numeroM150 = 0, contadorMayor = 0, promMayor150 = 0;
        Random random = new Random();
        while (sumaNumeroR < 500) {
            numeroR = random.nextInt(201);
            if (numeroR > 150) {
                contadorMay++;
                numeroM150 += numeroR;
                promMayor150 = numeroR / contadorMay;
            }
            if (numeroR >= 10 & numeroR <= 100) {
                numerosM += numeroR;
            }
            if (numeroR == 0){
                contadorNull++;
            }
            if (numeroR > numeroMay) {
                numeroMay = numeroR;
                contadorMay++;
            }
            sumaNumeroR += numeroR;
            System.out.println("el numero generado es: " + numeroR);
            System.out.println(sumaNumeroR);
        }
        System.out.println("La suma de los digitos generados es: " + "|| " + sumaNumeroR);
        System.out.println("Los numeros del 1 al 100 " + "|| " + "son: " + numerosM);
        System.out.println("Los numeros nulos obtenidos: " + "|| " + contadorNull);
        System.out.println("El numero mayor es: " + numeroMay + " su posicion es : " + "|"+contadorMay+"|");
        System.out.println("El promedio de numeros mayores a 150 es: " +"|" + promMayor150 +"|");

    }
}