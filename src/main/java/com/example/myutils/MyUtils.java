/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.example.myutils;

import java.util.Scanner;

public class MyUtils {

    public static boolean esTraspas(int any) {
        return (any % 4 == 0 && any % 100 != 0) || (any % 400 == 0);
        // Comentari, esteu a 2n curs, si escriviu un if aquí plantejeu passar-vos a cures auxiliars d'infermeria..
    }

    public static boolean esPrimer(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    //Hola este es un comentario en nuestro codigo todo sigue correcto de momento
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n ha de ser >= 0");
        }
        long res = 1;
        for (int i = 2; i <= n; i++) {
            res *= i;
        }
        return res;
        // Recursivament és més elegant pero així és millor. Comentari afegit per fer justificar un commit

    }

    public static String invertirCadena(String cadena) {

        String invertido = "";

        for (int i = cadena.length() - 1; i >= 0; i--) {  //metodo para invertir la cadena la cual la reciva resta  cada caracter y lo guarda alreves en una variable invertido

            invertido += cadena.charAt(i);

        }

        return invertido;

    }

    public static int extraerMayor(int num[]) {

        int mayor = 0;

        for (int i = 0; i < num.length; i++) {
            if (num[i] > mayor) {   //comparamos si  i de num es mayor que 0 pues guardamos i en mayor
                mayor = num[i];
            }
        }
        return mayor;
    }

    public static int sumarDigito(int numero) {
        int suma = 0;

        while (numero > 0) {
            int digito = numero % 10; // toma el último dígito
            suma += digito;           // lo suma
            numero /= 10;             // elimina el último dígito
        }
        return suma;
    }
    
    
    
        public static int primerPrimo(int numero) {
        int candidato = numero + 1; // empezamos por el siguiente número

        // seguimos buscando hasta encontrar un primo
        while (true) {
            boolean primo = true; // asumimos que el número es primo

            // revisamos si candidato tiene divisores distintos de 1 y él mismo
            for (int i = 2; i <= candidato / 2; i++) {
                if (candidato % i == 0) {
                    primo = false; // no es primo
                    break; // ya sabemos que no es primo, no hace falta seguir
                }
            }
            if (primo) {
                return candidato; // encontramos el primo, lo devolvemos
            }

            candidato++; // probamos con el siguiente número
        }
    }

}
