package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class KillController {

	private String nomeSistemaOperacional() {
		return System.getProperty("os.name");
	}

	public void listaProcesso() {

		String nomeSistemaOperacional = nomeSistemaOperacional();

		if (nomeSistemaOperacional.toLowerCase().contains("windows")) {
			try {
				BufferedReader leitura = bufferLeitura("TASKLIST /FO TABLE");

				String ler = leitura.readLine();

				while (ler != null) {
			
						System.out.println(ler.trim());
					
					ler = leitura.readLine();
				}

				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}

		} else if (nomeSistemaOperacional.toLowerCase().contains("linux")) {
			try {
				BufferedReader leitura = bufferLeitura("ps -ef");

				String ler = leitura.readLine();

				while (ler != null) {
					
						System.out.println(ler.trim());
					
					ler = leitura.readLine();
				}

				leitura.close();
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}
		}
	}

	private BufferedReader bufferLeitura(String comando) throws IOException {
		Process processo = Runtime.getRuntime().exec(comando);
		InputStreamReader iS = new InputStreamReader(processo.getInputStream());

		BufferedReader leitura = new BufferedReader(iS);
		return leitura;
	}
	
	
	public void mataPid(String pid){
		
		String nomeSistemaOperacional = nomeSistemaOperacional();
		
		if (nomeSistemaOperacional.toLowerCase().contains("windows")) {
			try {
				Process processo = Runtime.getRuntime().exec("TASKKILL /PID " + pid);

			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}

		} else if (nomeSistemaOperacional.toLowerCase().contains("linux")) {
			try {
				Process processo = Runtime.getRuntime().exec("kill -9 " + pid);
				
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}
		}
	}
	
	public void mataNome(String nome){
		
		String nomeSistemaOperacional = nomeSistemaOperacional();
		
		if (nomeSistemaOperacional.toLowerCase().contains("windows")) {
			try {
				Process processo = Runtime.getRuntime().exec("TASKKILL /IM " + nome);

			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}

		} else if (nomeSistemaOperacional.toLowerCase().contains("linux")) {
			try {
				Process processo = Runtime.getRuntime().exec("pkill -f " + nome);
				
			} catch (Exception e) {
				System.out.println("Ocorreu um erro");
			}
		}
	}

}
