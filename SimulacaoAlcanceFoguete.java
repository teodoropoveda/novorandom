package Random;

import java.util.Scanner;

public class SimulacaoAlcanceFoguete {
	public static void main(String[] args) {
		int angulo;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe a anuglação: ");
		angulo = ler.nextInt();
		ler.close();

		if (angulo <= 55) {
			System.out.println("A angulação está correta.");
		} else if (angulo <= 35) {
			System.out.println("A angulação está no máximo.");
		} else {
			System.out.println("A angulação está baixa.");
		}
	}

}
