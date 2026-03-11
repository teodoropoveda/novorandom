package Random;

import java.util.Scanner;

public class VerificacaoCombustivel {
	public static void main(String[] args) {
		int porcentagem;

		Scanner ler = new Scanner(System.in);

		System.out.println("Informe a porcentagem da água: ");
		porcentagem = ler.nextInt();

		ler.close();

		if (porcentagem < 20) {
			System.out.println("Cuidado, o foguete pode explodir!!");
		} else if (porcentagem > 60) {
			System.out.println("Cuidado! O foguete ficará muito pesado.");
		} else if (porcentagem >= 30 && porcentagem <= 50) {
			System.out.println("O foguete vai decolar! Ele tem a quantia ideal de água!");
		}
		else {
			System.out.println("O foguete vai decolar, porém não possui a quantia ideal de água.");
		}
	}

}
