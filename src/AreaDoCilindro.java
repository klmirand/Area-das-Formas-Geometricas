//CALCULADOR DA ÁREA DE UM TUBO (CILINDRO)

import java.util.Scanner;
import java.lang.Math;

public class AreaDoCilindro {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       //ÁREA LATERAL
       System.out.print("Digite o raio: ");
       double raio = ler.nextDouble();

       System.out.print("Digite a altura: ");
       double altura = ler.nextDouble();

       double pi = 3.14;
       double arealateral = 2 * pi * raio * altura;
       System.out.printf("Área lateral %.2f%n" , arealateral);

       //ÁREA DAS BASES
       double areabase = 2 * (pi * (Math.pow(raio,2)));
       System.out.printf("Área da base %.2f%n" , areabase);

       //ÁREA TOTAL
       double areatotal = arealateral + areabase;
       System.out.printf("Área Total = %.2f%n" , areatotal);
    }
}

