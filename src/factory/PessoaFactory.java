package factory;

import model.Pessoa;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PessoaFactory {
	
	
	public Pessoa buscarPessoaPedido(Connection connBanco, int pes_id) throws SQLException {
		
		Statement statement = connBanco.createStatement();
		ResultSet resultSet = statement.executeQuery("select * from pessoa where pes_id = " + pes_id);
		
		if(!resultSet.next()) {
			statement.close();
			resultSet.close();
			
			return null;
		}
		
		Pessoa pessoaModel = new Pessoa(
				resultSet.getInt("pes_id"),
				resultSet.getString("pes_nome")
		);
		
		return pessoaModel;
	}
}
