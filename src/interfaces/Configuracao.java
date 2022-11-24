package interfaces;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public interface Configuracao {
	
	public static String lerConfiguracao(String chave) {
		String dirConf = "cnf/app.properties";
		
		try {
			Properties props = new Properties();
			FileInputStream file = new FileInputStream(dirConf);
			props.load(file);
			
			return props.getProperty(chave);
		}
		catch(IOException ex) {
			System.out.println("Erro ao acessar arquivo: " + ex);
			return null;
		}
	}
}
