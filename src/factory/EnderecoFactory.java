package factory;

import model.Endereco;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EnderecoFactory {
	
	public Endereco buscaEnderecoCliente(Connection connBanco , int pes_id) throws SQLException {
		
		Statement statement = connBanco.createStatement();
		ResultSet resultSet = statement.executeQuery("select * from endereco where pes_id = " + pes_id);
		
		if(!resultSet.next()) {
			statement.close();
			resultSet.close();
			return null;
		}
		
		Endereco enderecoModel = new Endereco(
				resultSet.getInt("end_id"),
				resultSet.getString("end_logradouro"),
				resultSet.getString("end_bairro"),
				resultSet.getString("end_numero"),
				resultSet.getString("end_complemento"),
				resultSet.getFloat("end_taxa_pagamento")
		);
		
		statement.close();
		resultSet.close();
		
		return enderecoModel;
	}
}
