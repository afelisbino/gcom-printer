package factory;
import interfaces.Configuracao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SistemaFactory implements Configuracao {
	
	private final String tokenSistema;
	
	public SistemaFactory() {
		
		this.tokenSistema = Configuracao.lerConfiguracao("prop.token");
	}
	
	public int verificarSistema(Connection connBanco) throws SQLException {
		
		Statement statement = connBanco.createStatement();
		ResultSet resultSet = statement.executeQuery("select * from sistema where sis_token = '" + this.tokenSistema +"'");
					
		if(resultSet.next()) {
			int empId = resultSet.getInt("emp_id");
			
			resultSet.close();
			statement.close();
			
			return empId;
		}
		
		return 0;
	}
}
