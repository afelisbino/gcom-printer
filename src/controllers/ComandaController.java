package controllers;

import factory.*;
import interfaces.ConexaoBanco;
import interfaces.Configuracao;
import interfaces.RetornaDadosJson;
import model.*;
import org.json.JSONObject;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class ComandaController implements Configuracao, ConexaoBanco, RetornaDadosJson {
	private int emp_id;
	private Connection connection = null;

	public void processarPedidoPendenteViaBancoDados() throws ClassNotFoundException, SQLException {

		Comanda comandaModel = new Comanda();
		this.connection = ConexaoBanco.conectaBanco(Configuracao.lerConfiguracao("prop.servidor"), Configuracao.lerConfiguracao("prop.senha"), Configuracao.lerConfiguracao("prop.usuario"), Configuracao.lerConfiguracao("prop.banco"));

		SistemaFactory sistemaFactory = new SistemaFactory();

		this.emp_id = sistemaFactory.verificarSistema(this.connection);

		PedidoFactory pedidoFactory = new PedidoFactory();

		System.out.println("Procurando pedidos pendentes...");
		Pedido pedidoModel = pedidoFactory.buscarPedidoPendente(this.connection, this.emp_id);

		if(pedidoModel != null) {

			ItensFactory itensFactory = new ItensFactory();

			ArrayList<ItemPedido> itemList = itensFactory.buscarItensPedido(this.connection,
					pedidoModel.getPed_id());

			if (pedidoModel.getPessoa() != null) {
				PessoaFactory pessoaFactory = new PessoaFactory();

				Pessoa pessoaModel = pessoaFactory.buscarPessoaPedido(this.connection,
						pedidoModel.getPessoa().getPes_id());

				pedidoModel.setPessoa(pessoaModel);

				EnderecoFactory enderecoFactory = new EnderecoFactory();

				Endereco enderecoModel = enderecoFactory.buscaEnderecoCliente(this.connection,
						pessoaModel.getPes_id());

				TelefoneFactory telefoneFactory = new TelefoneFactory();

				Telefone telefoneModel = telefoneFactory.buscarTelefonePessoa(this.connection,
						pessoaModel.getPes_id());

				System.out.println("Realizando impressão da comanda...");

				if (comandaModel.imprimirComanda(itemList, pedidoModel, enderecoModel, telefoneModel)) {
					pedidoFactory.atualizarStatusPedido(connection, pedidoModel.getPed_id());
				}
			}

			else {
				System.out.println("Realizando impressão da comanda...");
				if (comandaModel.imprimirComanda(itemList, pedidoModel, null, null)){
					pedidoFactory.atualizarStatusPedido(connection, pedidoModel.getPed_id());
				}
			}
		}
		else {
			System.out.println("Nenhum pedido encontrado!...");
		}

		ConexaoBanco.desconectaBanco(this.connection);
	}

	public void processarPedidoPendenteViaApi(){
		Comanda comandaModel = new Comanda();

		JSONObject pedidoPendenteJson = RetornaDadosJson.retornarJsonObject(comandaModel.buscarPedidoPendente());

		if(pedidoPendenteJson != null){
			if(pedidoPendenteJson.getBoolean("status")){
				Pedido pedidoModel = new Pedido(
						pedidoPendenteJson.getInt("ped_id"),
						pedidoPendenteJson.getString("ped_data"),
						pedidoPendenteJson.getFloat("ped_vlr_total")
				);


				pedidoModel.setPessoa(new Pessoa(pedidoPendenteJson.getString("pes_nome")));

				Endereco enderecoModel = new Endereco();
				Telefone telefoneModel = new Telefone();

				if ("entrega".equals(pedidoPendenteJson.getString("ped_tipo"))) {
					pedidoModel.setPed_sequencia_delivery(pedidoPendenteJson.getInt("ped_delivery_sequencia"));
					pedidoModel.setPed_troco_delivery(pedidoPendenteJson.getFloat("ped_troco_delivery"));
					pedidoModel.setPed_tipo_pagamento(pedidoPendenteJson.getString("ped_tipo_pagamento"));

					if(pedidoPendenteJson.has("end_logradouro")){
						enderecoModel.setEnd_logradouro(pedidoPendenteJson.getString("end_logradouro"));
						enderecoModel.setEnd_bairro(pedidoPendenteJson.getString("end_bairro"));
						enderecoModel.setEnd_numero(pedidoPendenteJson.getString("end_numero"));
						enderecoModel.setEnd_taxa_entrega(pedidoPendenteJson.getFloat("end_taxa_pagamento"));

						if(!pedidoPendenteJson.isNull("end_complemento")){
							enderecoModel.setEnd_complemento(pedidoPendenteJson.getString("end_complemento"));
						}
					}

					if(pedidoPendenteJson.has("tel_numero")){
						telefoneModel.setTel_numero(pedidoPendenteJson.getString("tel_numero"));
					}
				}

				ArrayList<JSONObject> itensPedidoArrayObjJson = RetornaDadosJson.retornarArrayJsonObject(comandaModel.buscarItensPedidoPendente(pedidoModel.getPed_id()));

				ArrayList<ItemPedido> itensPedidoModelArray = new ArrayList<ItemPedido>();

				for(JSONObject itemJson: itensPedidoArrayObjJson){
					itensPedidoModelArray.add(new ItemPedido(
							itemJson.getString("pro_nome"),
							itemJson.getInt("spr_qtd"),
							itemJson.getString("cat_nome"),
							itemJson.getFloat("spr_sub_total")
					));
				}

				comandaModel.imprimirComanda(itensPedidoModelArray, pedidoModel, enderecoModel, telefoneModel);
				comandaModel.atualizarStatusPedido(pedidoModel.getPed_id());

			}
			else{
				System.out.println(pedidoPendenteJson.getString("msg"));
			}
		}
		else{
			System.out.println("Nenhum pedido pendente encontrado!");
		}
	}
}
