//CALCULADOR DE ÁREA DE UMA ESFERA.

import java.util.Scanner;
import java.lang.Math;

public class AreaDaBola {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       System.out.print("Digite o raio: ");
       double raio = ler.nextDouble();
       double pi = 3.14;
       double area = 4 * pi * (Math.pow(raio,2));

       System.out.printf("Área da Bola = %.2f%n" , area);
    }
}