package factory;

import interfaces.ApiCliente;
import interfaces.RetornaDadosJson;
import model.ItemPedido;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ItensFactory implements RetornaDadosJson, ApiCliente {

	public ArrayList<ItemPedido> buscarItensPedido(Connection connBanco , int ped_id) throws SQLException {
		
		Statement statement = connBanco.createStatement();
		ResultSet resultSet = statement.executeQuery("select "
				+ "pro_nome, cat_nome, spr_qtd, spr_sub_total "
				+ "from pedido_has_saida_produto "
				+ "inner join pedido on pedido_has_saida_produto.ped_id = pedido.ped_id "
				+ "inner join saida_produto on pedido_has_saida_produto.spr_id = saida_produto.spr_id "
				+ "join produto on saida_produto.pro_id = produto.pro_id "
				+ "join categoria on produto.cat_id = categoria.cat_id "
				+ "where pedido.ped_id = " + ped_id + " "
				+ "order by saida_produto.spr_id ASC");
		
		
		ArrayList<ItemPedido> itemList = new ArrayList<ItemPedido>();

		while (resultSet.next()) {
			itemList.add(new ItemPedido(
					resultSet.getString("pro_nome"),
					resultSet.getInt("spr_qtd"), 
					resultSet.getString("cat_nome"),
					resultSet.getFloat("spr_sub_total")
			
			));
		}
		
		statement.close();
		resultSet.close();
		
		return itemList;
	}
}
