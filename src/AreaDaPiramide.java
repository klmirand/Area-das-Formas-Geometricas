//CALCULADOR DA ÁREA DE UMA PIRâMIDE QUADRANGULAR

import java.util.Scanner;
public class AreaDaPiramide {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       //ÁREA DA BASE
        System.out.print("Digite o lado da base: ");
        double lado = ler.nextDouble();

        double areabase = lado * lado;
        System.out.println(areabase);

        //ÁREA LATERAL
        System.out.print("Digite a base da face: ");
        double base = ler.nextDouble();

        System.out.print("Digite a altura da face: ");
        double altura = ler.nextDouble();

        double areaface = (base * altura) / 2;
        System.out.println(areaface);
        double arealateral = areaface * 4;

        //ÁREA TOTAL
        double areatotal = areabase + arealateral;
        System.out.printf("Área Total = %.2f%n" , areatotal);
    }
}

