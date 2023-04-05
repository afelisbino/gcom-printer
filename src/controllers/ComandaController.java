package controllers;

import interfaces.ApiCliente;
import interfaces.Configuracao;
import model.*;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ComandaController implements Configuracao, ApiCliente {

	public void processarPedidoPendenteViaApi() {
		Comanda comandaModel = new Comanda();

		JSONObject pedidoPendenteJson = ApiCliente.realizarRequisicaoGet(Configuracao.lerConfiguracao("prop.url"),
				"pedido/buscar/pendentes", Configuracao.lerConfiguracao("prop.token"), null);

		if (pedidoPendenteJson != null) {
			if (!pedidoPendenteJson.isEmpty()) {
				if (pedidoPendenteJson.getBoolean("status")) {
					Pedido pedidoModel = new Pedido(pedidoPendenteJson.getInt("ped_id"),
							pedidoPendenteJson.getString("ped_data"), pedidoPendenteJson.getFloat("ped_vlr_total"));

					pedidoModel.setPessoa(new Pessoa(pedidoPendenteJson.getString("pes_nome")));

					Endereco enderecoModel = new Endereco();
					Telefone telefoneModel = new Telefone();

					if ("entrega".equals(pedidoPendenteJson.getString("ped_tipo"))) {
						pedidoModel.setPed_sequencia_delivery(pedidoPendenteJson.getInt("ped_delivery_sequencia"));
						pedidoModel.setPed_troco_delivery(pedidoPendenteJson.getFloat("ped_troco_delivery"));
						pedidoModel.setPed_tipo_pagamento(pedidoPendenteJson.getString("ped_tipo_pagamento"));

						if (pedidoPendenteJson.has("end_logradouro")) {
							enderecoModel.setEnd_logradouro(pedidoPendenteJson.getString("end_logradouro"));
							enderecoModel.setEnd_bairro(pedidoPendenteJson.getString("end_bairro"));
							enderecoModel.setEnd_numero(pedidoPendenteJson.getString("end_numero"));
							enderecoModel.setEnd_taxa_entrega(pedidoPendenteJson.getFloat("end_taxa_pagamento"));

							if (!pedidoPendenteJson.isNull("end_complemento")) {
								enderecoModel.setEnd_complemento(pedidoPendenteJson.getString("end_complemento"));
							}
						}

						if (pedidoPendenteJson.has("tel_numero")) {
							telefoneModel.setTel_numero(pedidoPendenteJson.getString("tel_numero"));
						}
					}

					JSONObject itensPedidoJson = ApiCliente.realizarRequisicaoGet(
							Configuracao.lerConfiguracao("prop.url"), "pedido/buscar/itens",
							Configuracao.lerConfiguracao("prop.token"), "pedidoId=" + pedidoModel.getPed_id());

					ArrayList<ItemPedido> itensPedidoModelArray = new ArrayList<ItemPedido>();

					Map<String, Object> itensPedidoMap = itensPedidoJson.toMap();

					for (Map<String, Object> itemMap : (List<Map<String, Object>>) itensPedidoMap.get("item")) {

						itensPedidoModelArray.add(new ItemPedido((String) itemMap.get("pro_nome"),
								(Integer) itemMap.get("spr_qtd"), (String) itemMap.get("cat_nome"),
								((Number) itemMap.get("spr_sub_total")).floatValue()));
					}

					comandaModel.imprimirComanda(itensPedidoModelArray, pedidoModel, enderecoModel, telefoneModel);
					
					boolean atualizadoStatusPedido;
					
					do {
						atualizadoStatusPedido = comandaModel.atualizarStatusPedido(pedidoModel.getPed_id());
					}
					while(!atualizadoStatusPedido);

				} else {
					System.out.println(pedidoPendenteJson.getString("msg"));
				}
			} else {
				System.out.println("Nenhum pedido pendente encontrado!");
			}
		}

	}
}
