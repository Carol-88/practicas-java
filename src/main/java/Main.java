import static org.example.EjerciciosFor.*;
import static org.example.Metodos.*;

public class Main {


    public static void main (String[] args) {
        System.out.println("¡Hola Mundo!");

        fizzBuzz();
        System.out.println("******** Ejercicio 1 ********");
        unoAveinte();
        System.out.println("******** Ejercicio 2 ********");
        unoAveinteReverse();
        System.out.println("******** Ejercicio 3 ********");
        pares();
        System.out.println("******** Ejercicio 4 ********");
        multiplosDeTres();
        System.out.println("******** Ejercicio 5 ********");
        sumar();
        System.out.println("******** Ejercicio extra *******");
        sumarMultiplosDeSiete();

        System.out.println("MÉTODOS");
        System.out.println("********* Void vs Return ********");
        unoAcinco();
        System.out.println("******** RETURN ********");
        int[] misNumeros = retornarUnoAcinco();
        for (int n : misNumeros) {
            //n = n * 2;
            System.out.println(n);
        }

    }
}

