package Random;

import java.util.Scanner;

public class ClassificacaoCompeticao {
	public static void main(String[] args) {
		int distancia;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe a distância que o foguete alcançou: ");
		distancia = ler.nextInt();

		ler.close();

		if (distancia < 50) {
			System.out.println("Você não recebeu uma medalha.");
		} else if (distancia >= 50 && distancia <= 99) {
			System.out.println("Você ganhou uma medalha de bronze! Parabéns!");
		} else if (distancia >= 100 && distancia <= 149) {
			System.out.println("Você ganhou uma medalha de prata! Parabéns!");
		} else if (distancia >= 150) {
			System.out.println("Você ganhou uma medalha de ouro!! Parabéns!");
		} else {
			System.out.println("Você não recebeu uma medalha.");
		}
	}

}
