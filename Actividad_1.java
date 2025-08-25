package Actividades_2;

import java.util.Scanner;

/*Diseñar un programa en Java que permita leer desde teclado la información sobre el nombre, altura, edad, y sexo 
(‘F’/’M’) de los participantes de un curso. Después que se haya ingresado la información de un participante, 
para continuar con la carga el programa debe preguntar si desea continuar o no. En caso de la 
respuesta negativa (lectura finalizada) determine y muestre:

    Promedio de altura de las mujeres.
    Promedio de altura de los varones.
    Promedio de edad de los participantes.
    Nombre, edad y sexo de la persona más joven.
 */

public class Actividad_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int altura, edad;
        String nombre;
        Character sexo, pregunta;
        do {
            System.out.println("Bienvenido al sistema de evaluacion");
            System.out.println("Ingresa tu nombre para continuar: ");
            nombre = sc.nextLine();
            //System.out.println("Ingresa tu altura para continuar: ");
            altura = lecAlt(sc);
            //altura = Integer.parseInt(sc.nextLine());
            //System.out.println("Ingresa tu edad para continuar: ");
            //edad = lecEdad(sc);
            //sexo = lecSex(sc);
            //System.out.println("Completa tu sexo para continuar --> | M / F |");
            //System.out.println("----Deseas continuar con la carga de datos? | S / N |");
            //pregunta = sc.next().charAt(0);
            pregunta = lecPreg(sc);
        } while (pregunta == 'S');
        System.out.println("===========================================");
        System.out.println("==============Sesion Finalizada============");
        System.out.println("===========================================");
    }

//Metodos de Scanner//
//Nombre//

//Altura//
public static int lecAlt (Scanner sc){
    int altura = 0;
    boolean ialtura = false;
    while (!ialtura) {
        ialtura = true;
        try {
            System.out.println("Ingresa tu altura para continuar: ");
            altura = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Error en el valor imgresado..!");
            ialtura = false;
        }
    }
    return altura;
}
//Peso//
public static int lecEdad (Scanner sc){
    int edad = 0;
    boolean iEdad = false;
    while (!iEdad) {
        iEdad = true;
        try {
            System.out.println("Ingresa tu edad para continuar: ");
            edad = Integer.parseInt(sc.nextLine());
            
        } catch (Exception e) {
            System.out.println("Error en el valor imgresado..!");
            iEdad = false;
        }
        
    }
    return edad;
}
public static Character lecSex (Scanner sc){
    Character sexo = 'a';
    Boolean iSexo = false;
    while (!iSexo) {
        System.out.println("Completa tu sexo para continuar --> | M / F |");
        sexo = sc.next().charAt(0);
        if (sexo != 'M' || sexo != 'F'){
            iSexo = false;
        } else 
        iSexo = true;
        System.out.println("Error en el valor imgresado..!");  
    }
    return sexo;
    }
//Pregunta continuar
public static Character lecPreg (Scanner sc){
    Character preg = 'a';
    Boolean iPreg = false;
    while (!iPreg) {
        iPreg = false;
        System.out.println("----Deseas continuar con la carga de datos? | S / N |");
        preg = sc.next().charAt(0);
        if (preg == 'S' || preg == 'N') {
            iPreg = false;
        }else
        iPreg = true;
        System.out.println("Error en el valor imgresado..!");
    }
    return preg;

}
}



