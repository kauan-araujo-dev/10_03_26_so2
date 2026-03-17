package view;

import java.util.Scanner;

import controller.KillController;

public class Main {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		KillController control = new KillController();
		
		control.listaProcesso();
		
		System.out.println("\nDigite o PID ou o nome do processo: ");
		String kill = ler.nextLine();
		
		try {
			Integer.parseInt(kill);
			control.mataPid(kill.trim());
		}catch (Exception e) {
			control.mataNome(kill);
		}
		
		

	}

}
