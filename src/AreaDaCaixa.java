import java.util.Scanner;

public class AreaDaCaixa {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Digite o comprimento: ");
        double comprimento = ler.nextDouble();
        System.out.print("Digite a largura: ");
        double largura = ler.nextDouble();
        System.out.print("Digite a altura: ");
        double altura = ler.nextDouble();

        double area = 2 * (comprimento * largura) + 2 * (comprimento * altura) + 2 * (largura * altura);

        System.out.printf("Área da caixa = %.2f%n" , area);
    }
}

