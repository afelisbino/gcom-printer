package factory;

import model.Telefone;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TelefoneFactory {

	public Telefone buscarTelefonePessoa(Connection connBanco , int pes_id) throws SQLException {
		
		Statement statement = connBanco.createStatement();
		ResultSet resultSet = statement.executeQuery("select * from telefone where pes_id = " + pes_id);
		
		if(!resultSet.next()) {
			resultSet.close();
			statement.close();
			
			return null;
		}
		
		Telefone telefoneModel = new Telefone(
				resultSet.getInt("tel_id"),
				resultSet.getString("tel_numero")
		);
		
		resultSet.close();
		statement.close();
		
		return telefoneModel;
	}
}
