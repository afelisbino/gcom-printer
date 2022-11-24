package interfaces;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public interface ConexaoBanco {

	public static Connection conectaBanco (String server, String password, String user, String database) throws ClassNotFoundException, SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String urlConexao = "jdbc:mysql://" + server + "/"+database+"?useSSL=false&useLegacyDatetimeCode=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&user="+user+"&password="+password;
			return DriverManager.getConnection(urlConexao);
		}
		catch(ClassNotFoundException | SQLException ex){
			System.out.println("Erro ao conectar ao banco de dados: " + ex);
			return null;
		}
	}
	
	public static void desconectaBanco(Connection conexaoBanco) {
		try {
			conexaoBanco.close();
		}
		catch(SQLException ex) {
			System.out.println("Erro ao desconectar banco de dados: " + ex);
		}
	}
}
