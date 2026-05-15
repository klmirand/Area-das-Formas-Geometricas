import java.util.Scanner;
import java.lang.Math;

public class AreaDoCirculo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double pi = 3.14;
        System.out.print("Digite o raio: ");
        double raio = ler.nextDouble();

        double area = pi * (Math.pow(raio,2));

        System.out.printf("Área do círculo = %.2f%n" , area);
    }
}

