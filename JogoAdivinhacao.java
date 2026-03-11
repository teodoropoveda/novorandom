package Random;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
	public static void main(String[] args) {
		int numale, numuser;

		Random aleatorio = new Random();
		Scanner valor = new Scanner(System.in);

		numale = aleatorio.nextInt(10) + 1;
		System.out.println("Digite um valor de 1 a 10: ");
		numuser = valor.nextInt();

		if (numale == numuser) {
			System.out.println("Você Acertou!!");
		} else {
			System.out.println("Você Errou! O número era: " + numale);

			valor.close();
		}
	}

}
