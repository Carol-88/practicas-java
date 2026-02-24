package org.example;

public class EjerciciosFor {

    /*
     * Escribe un programa que muestre por consola (con un print) los
     * números de 1 a 100 (ambos incluidos y con un salto de línea entre
     * cada impresión), sustituyendo los siguientes:
     * - Múltiplos de 3 por la palabra "fizz".
     * - Múltiplos de 5 por la palabra "buzz".
     * - Múltiplos de 3 y de 5 a la vez por la palabra "fizzbuzz".
     */

    /*
    Ejercicio 1:
        Imprime los números del 1 al 20 (uno por línea).
    Ejercicio 2:
        Imprime los números del 20 al 1.
    Ejercicio 3:
        Imprime solo los números pares del 1 al 50.
    Ejercicio 4:
        Imprimir múltiplos de 3 del 1 al 100
    Ejercicio 5:
        Sumar números del 1 al 100
    Ejercicio extra:
        Contar cuántos múltiplos de 7 hay entre 1 y 200
     */

    public static void fizzBuzz() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 ==0) {
                System.out.println("fizzbuzz");
            } else if ( i % 3 == 0) {
                System.out.println("fizz");
            } else if (i % 5 == 0){
                System.out.println("buzz");
            } else {
                System.out.println(i);
            }
        }
    }

    public static void unoAveinte() {
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
    }

    public static void unoAveinteReverse() {
        for (int i = 20; i >= 0; i--) {
            System.out.println(i);
        }
    }

    public static void pares() {
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void multiplosDeTres() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void sumar() {
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            suma += i;
        }
        System.out.println(suma);;
    }

    public static void sumarMultiplosDeSiete() {
        int counter = 0;
        for (int i = 1; i <= 200; i++) {
            if (i % 7 == 0) {
                counter++;
            }
        }
        System.out.println(counter);
    }

}
