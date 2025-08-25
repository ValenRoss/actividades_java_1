package Actividades_2;
/*Diseñar un programa en Java que permita leer desde teclado la información sobre el nombre, altura, edad, y sexo (‘F’/’M’) 
de los participantes de un curso. Después que se haya ingresado la información de un participante, 
para continuar con la carga el programa debe preguntar si desea continuar o no. En caso de la respuesta negativa (lectura 
finalizada) determine y muestre:

    Promedio de altura de las mujeres.
    Promedio de altura de los varones.
    Promedio de edad de los participantes.
    Nombre, edad y sexo de la persona más joven.
 */

import java.util.Scanner;

public class Actividad_1C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodoSenso(sc);
    }

    // Metodo general

    public static void metodoSenso(Scanner sc) {
        int altura = 0, edad = 0, peso = 0,contadorFemenino = 0, alturaFem = 0,alturaFemProm = 0, pesoFem = 0, promedioFem = 0, contadorMasculino = 0,
        promedioAltFem = 0;
        String nombre, sexo, qRes, nombreFem;
        Boolean pregunta = true, eAltura = false;
        System.out.println("=========================Codigo Finalizado=========================");
        System.out.println("||                                                               ||");
        System.out.println("||                 Bienvenido al sistema de Senso                ||");
        System.out.println("||                                                               ||");
        System.out.println("=========================Hasta la proxima!=========================");
        pregunta = true;
        while (pregunta) {
            System.out.println("Introduce el nombre para continuar");
            nombre = sc.nextLine();
            altura(sc);
            peso(sc);
            sexo(sc);
            if (sexo(sc).equalsIgnoreCase("F")) {
                contadorFemenino++;
                nombreFem = nombre;
                alturaFem = altura;
                pesoFem = peso;
                
                System.out.println("El promedio es: " + promedio(contadorMasculino, promedioAltFem));
            }else contadorMasculino++;
            // System.out.println("Deseas continuar cargando datos? | S | - | N |");
            // qRes = sc.nextLine();
            /*if (pregunta(sc).equalsIgnoreCase("S")) {
                respuesta = true;
            } else
                respuesta = false;
        }/* */
        pregunta(sc);
    }
    System.out.println("=========================Codigo Finalizado=========================");
    System.out.println("||                                                               ||");
    System.out.println("||                                                               ||");
    System.out.println("=========================Hasta la proxima!=========================");
    }

    // Metodo altura
    public static int altura(Scanner sc) {
        int valor = 0;
        Boolean eAltura = true;
        while (eAltura) {
            try {
                System.out.println("Introduce la altura para continuar");
                valor = Integer.parseInt(sc.nextLine());
                eAltura = false;
            } catch (Exception e) {
                System.out.println("Error en el valor ingresado... Reintentar!");
                eAltura = true;
            }
        }
        return valor;
    }

    // Metodo peso
    public static int peso(Scanner sc) {
        int valor = 0;
        Boolean ePeso = true;
        while (ePeso) {
            try {
                System.out.println("Introduce el peso para continuar");
                valor = Integer.parseInt(sc.nextLine());
                ePeso = false;
            } catch (Exception e) {
                System.out.println("Error en el valor ingresado... Reintentar!");
                ePeso = true;
            }
        }
        return valor;
    }
    
    // Metodo Sexo
    public static String sexo (Scanner sc) {
        String sexo = "a";
        Boolean ePregunta = true;
        while (ePregunta) {
            try {
                System.out.println("Ingresa el sexo para continuar: ");
                sexo = sc.nextLine();
                ePregunta = false;
            } catch (Exception e) {
                System.out.println("Error en el valor ingresado... Reintentar!");
                ePregunta = true;
            }
        }
        return sexo;
    }


    // Metodo Pregunta
    public static Boolean pregunta(Scanner sc) {
        String resp = "a";
        Boolean ePregunta = true, pregunta = false;
        while (ePregunta) {
            try {
                System.out.println("Deseas continuar cargando datos? | S | - | N |");
                resp = sc.nextLine();
                if (resp.equalsIgnoreCase("S")) {
                    pregunta = true;
                    
                }else pregunta = false;
                ePregunta = false;
            } catch (Exception e) {
                System.out.println("Error en el valor ingresado... Reintentar!");
                ePregunta = true;
            }
        }
    
    return pregunta;

}
}