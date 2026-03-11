package Random;

import java.util.Random;

public class LancamentoDados {
	public static void main(String[] args) {
		int numero;

		Random aleatorio = new Random();

		numero = aleatorio.nextInt(6) + 1;

		System.out.println(numero);

	}

}
