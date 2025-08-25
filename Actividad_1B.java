package Actividades_2;

/*Diseñar un programa en Java que permita leer desde teclado la información sobre el nombre, 
altura, edad, y sexo (‘F’/’M’) de los participantes de un curso. Después que se haya ingresado 
la información de un participante, para continuar con la carga el programa debe preguntar si desea 
continuar o no. En caso de la respuesta negativa (lectura finalizada) determine y muestre:

    Promedio de altura de las mujeres.
    Promedio de altura de los varones.
    Promedio de edad de los participantes.
    Nombre, edad y sexo de la persona más joven.
 */

import java.util.Scanner;

public class Actividad_1B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int altura, edad, fPromedioAlt = 0,fSumaAlt = 0, fSumaEdad = 0, mPromedioAlt = 0, fPromedioEdad = 0, contadorF = 0, contadorM = 0, yEdad = 0, 
            edadM = 0,edadMenor = 0, alturaMenor = 0, mSumaEdad = 0, mSumaAlt = 0, mPromedioEdad = 0, promEdad = 0, contador = 0, prom = 0;
            String nombre, pregunta, sexo, nombreMenor, sexoMenor;
            Boolean preg;
            do {
                System.out.println("Bienvenido al sistema de evaluacion");
                System.out.println("Ingresa tu nombre para continuar: ");
                nombre = sc.nextLine();
                //System.out.println("Ingresa tu altura para continuar: ");
                //altura = Integer.parseInt(sc.nextLine());
                altura = scanAltura(sc);
                //System.out.println("Ingresa tu edad para continuar: ");
                //edad = Integer.parseInt(sc.nextLine());
                edad = scanEdad(sc);
                promEdad += edad;
                contador++;
                prom = promEdad / contador;
                System.out.println(edad);
                System.out.println("Completa tu sexo para continuar --> | M / F |");
                sexo = scanSexo(sc);
                if (sexo.equalsIgnoreCase("F")) {
                    fSumaEdad += edad;
                    fSumaAlt += altura;
                    contadorF++;
                    fPromedioAlt = fSumaAlt / contadorF;  
                    fPromedioEdad = fSumaEdad / contadorF;
                } if (sexo.equalsIgnoreCase("M")) {
                    mSumaEdad += edad;
                    mSumaAlt += altura;
                    contadorM++;
                    mPromedioAlt = mSumaAlt / contadorM;  
                    mPromedioEdad = mSumaEdad / contadorM;
                }
                edadM = yEdad + edad;
                if (edad < edadM) {
                } nombreMenor = nombre;
                sexoMenor = sexo;
                System.out.println("----Deseas continuar con la carga de datos? | S / N |");
                preg = sCpreg(sc);
                System.out.println("La edad menor corresponde a: " + nombreMenor + " su edad es de: " + edad + " y su sexo es: " + sexoMenor);
            } while (preg);
            System.out.println("El promedio de altura de las mujeres es: " + fPromedioAlt);
            System.out.println("El promedio de edad de las mujeres es: " + fPromedioEdad);
            System.out.println("El promedio de altura de las hombres es: " + mPromedioAlt);
            System.out.println("El promedio de edad de las hombres es: " + mPromedioEdad);
            System.out.println("El promedio de edad de los participantes es: " + promEdad);
            System.out.println("=========================Codigo Finalizado=========================");
            System.out.println("||                                                               ||");
            System.out.println("||                                                               ||");
            System.out.println("=========================Hasta la proxima!=========================");
    }
    // Seccion Metodos
    public static int scanAltura (Scanner sc){
        int peso = 0;
        Boolean ipeso = false;
        do {
            try {
                System.out.println("Ingresa tu altura para continuar: ");
                peso = Integer.parseInt(sc.nextLine());
                ipeso = true;
            } catch (Exception e) {
                System.out.println("Caracter invalido... Reintentar");
                ipeso = false;
            }
        } while (!ipeso);
        return peso;
    }

    public static int scanEdad (Scanner sc){
        int edad = 0;
        Boolean iedad = false;
        do {
            try {
                System.out.println("Ingresa tu edad para continuar: ");
                edad = Integer.parseInt(sc.nextLine());
                iedad = true;
            } catch (Exception e) {
                System.out.println("Caracter invalido... Reintentar");
                iedad = false;
            }  
        } while (!iedad);
        return edad;
    }
    public static String scanSexo (Scanner sc){
        String sex = "a";
        try {
            System.out.println("Completa tu sexo para continuar --> | M / F |");
            sex = sc.nextLine();  
        } catch (Exception e) {
            System.out.println("Caracter Invalido... Reintentar");
        }
        return sex;       
    }


    public static Boolean sCpreg (Scanner sc){
        Boolean preg = false;
        String resp;
        resp = sc.nextLine();
        if (resp.equalsIgnoreCase("S")) {
            preg = true;
        } 
        return preg;
    }
}
