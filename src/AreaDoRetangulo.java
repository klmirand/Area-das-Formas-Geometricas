
import java.util.Scanner;
public class AreaDoRetangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Digite a base: ");
        double base = ler.nextDouble();
        System.out.print("Digite a altura: ");
        double altura = ler.nextDouble();
        double area = base * altura;

        System.out.printf("Área do Retângulo = %.2f%n" , area);
    }
}

