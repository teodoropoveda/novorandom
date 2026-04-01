package Random;

import java.util.Scanner;

public class Pressao {
	public static void main(String[] args) {
		int pressao;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe a pressão: ");
		pressao = ler.nextInt();
		ler.close();
		
		if (pressao < 60) {
			System.out.println("A pressão está baixa.");
		} else if (pressao < 90) {
			System.out.println("A pressão está ideal.");
		} else if (pressao < 110) {
			System.out.println("A pressão está alta.");
		} else {
			System.out.println("O foguete vai explodir!");
		}
	}

}
