package greedy;

import java.util.Scanner;

/**
 * @author Jose Antonio Sanchez
 * @author Jose Maria De Gomar Aparicio
 * @idProblema Id744
 * @nombreProblema Felicidades en el grupo
 */

public class Id744 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {

            int solucion = 0;

            //Saltos del intervalo en la lista
            int saltos = sc.nextInt();
            int anterior = Integer.MIN_VALUE;

            while (true) {
                int n = sc.nextInt();
                

                if (n == 0) {
                    break;
                }


                if (n > anterior) {
                    anterior = n+saltos;
                    solucion++;
                }
                
            }

            System.out.println(solucion);
        }
    }
}
