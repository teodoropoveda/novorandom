package Random;

import java.util.Random;

public class SorteioAluno {
	public static void main(String[] args) {
		int aluno;
		Random aleatorio = new Random();

		aluno = aleatorio.nextInt(30) + 1;

		System.out.println(aluno);
	}

}
