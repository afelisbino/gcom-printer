package factory;

import interfaces.ApiCliente;
import model.Pedido;
import model.Pessoa;

import java.sql.*;


public class PedidoFactory implements ApiCliente {

    public Pedido buscarPedidoPendente(Connection connBanco, int emp_id) throws SQLException {

        Statement statement = connBanco.createStatement();
        ResultSet resultSet = statement.executeQuery("select ped_id, ped_sequencia_delivery, ped_troco_delivery, ped_vlr_total, pes_id, date_format(ped_data, '%d/%m/%Y %H:%i:%s') as ped_data "
                + "from pedido "
                + "where ped_status = 'pendente' "
                + "and emp_id = "+emp_id+" "
                + "order by ped_id ASC "
                + "limit 1");

        if(!resultSet.next()) {
            statement.close();
            resultSet.close();

            return null;
        }

        Pedido pedidoModel = new Pedido(
                resultSet.getInt("ped_id"),
                resultSet.getString("ped_data"),
                resultSet.getFloat("ped_vlr_total")
        );

        if(resultSet.getString("pes_id") != null) {
            pedidoModel.setPed_sequencia_delivery(resultSet.getInt("ped_sequencia_delivery"));
            pedidoModel.setPessoa(new Pessoa(resultSet.getInt("pes_id"), null));
        }

        statement.close();
        resultSet.close();

        return pedidoModel;
    }

    public boolean atualizarStatusPedido(Connection connBanco, int ped_id) throws SQLException {
        PreparedStatement prepareStatement = connBanco.prepareStatement("update pedido "
                + "set ped_status = 'confirmado' "
                + "where ped_id = ?");

        prepareStatement.setInt(1, ped_id);

        prepareStatement.executeUpdate();

        prepareStatement.close();

        return true;
    }
}
