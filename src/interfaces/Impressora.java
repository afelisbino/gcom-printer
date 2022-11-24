package interfaces;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

public interface Impressora{

	public static boolean imprimir(String textoComanda, String driverImpressora) {
		
        try (Scanner scanner = new Scanner(textoComanda)){
        	try (PrintStream ps = new PrintStream(new FileOutputStream(driverImpressora))) {
				while (scanner.hasNextLine()) {
				    String linhas = scanner.nextLine();
				    ps.println(linhas);
				}
			}
            
            return true;
        }
        catch (IOException e) {
			System.out.println("Erro ao processar impressao: " + e);
			return false;
		}
	}
}
