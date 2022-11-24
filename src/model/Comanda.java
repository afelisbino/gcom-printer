package model;

import interfaces.ApiCliente;
import interfaces.Configuracao;
import interfaces.Impressora;
import interfaces.RetornaDadosJson;
import org.json.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public class Comanda implements Configuracao, ApiCliente, RetornaDadosJson, Impressora {

    public String buscarPedidoPendente(){
        return ApiCliente.realizarRequisicaoGet(Configuracao.lerConfiguracao("prop.url"), "pedido/buscar/pendentes", Configuracao.lerConfiguracao("prop.token"), null).join();
    }

    public String buscarItensPedidoPendente(int ped_id){
        return ApiCliente.realizarRequisicaoGet(Configuracao.lerConfiguracao("prop.url"), "pedido/buscar/itens", Configuracao.lerConfiguracao("prop.token"), "pedidoId="+ped_id).join();
    }

    public Boolean atualizarStatusPedido(int ped_id){

        try {
            String dadosPedido = "{\"Token\":\""+Configuracao.lerConfiguracao("prop.token")+"\",\"pedidoId\":\""+ped_id+"\"}";
            String response = ApiCliente.realizarRequisicaoPost(Configuracao.lerConfiguracao("prop.url"), "pedido/atualizar", dadosPedido);

            JSONObject responseJson = RetornaDadosJson.retornarJsonObject(response);

            System.out.println(responseJson.getString("msg"));
            return responseJson.getBoolean("status");

        } catch (ExecutionException | InterruptedException e) {
            System.out.println(e);
            return false;
        }
    }

    public boolean imprimirComanda(ArrayList<ItemPedido> itens, Pedido pedidoModel, Endereco enderecoModel, Telefone telefoneModel) {
        String comandaPedido = null;
        boolean segundaVia = false;
        DecimalFormat decimalFormat = new DecimalFormat("##0.00");

        if (enderecoModel.getEnd_logradouro() == null) {
            comandaPedido = "============================================\n";
            comandaPedido += "                BALCAO/MESA                \n";
            comandaPedido += "===========================================\n";
            comandaPedido += "Data/Hora: " + pedidoModel.getPed_data() + "\n";
            comandaPedido += "Cliente: "
                    + (pedidoModel.getPessoa().getPes_nome() == null ? "--" : pedidoModel.getPessoa().getPes_nome())
                    + "\n";
            comandaPedido += "Info:______________________________________\n";
            comandaPedido += "===========================================";
        } else {
            segundaVia = true;

            comandaPedido = "===========================================\n";
            comandaPedido += "                  ENTREGA                  \n";
            comandaPedido += "===========================================\n";
            comandaPedido += "Pedido N.: " + pedidoModel.getPed_sequencia_delivery();
            comandaPedido += "\nData/Hora: " + pedidoModel.getPed_data();
            comandaPedido += "\n";
            comandaPedido += "Cliente: " + pedidoModel.getPessoa().getPes_nome();
            comandaPedido += "\n";
            comandaPedido += "End.: " + enderecoModel.getEnd_logradouro();
            comandaPedido += "\nNum.: " + enderecoModel.getEnd_numero();
            comandaPedido += "\nBairro: " + enderecoModel.getEnd_bairro();
            comandaPedido += "\nComp.: "
                    + (enderecoModel.getEnd_complemento() == null ? "--" : enderecoModel.getEnd_complemento());
            comandaPedido += "\nTel.: " + telefoneModel.getTel_numero();
            comandaPedido += "\n===========================================";
        }

        comandaPedido += "\n              DESCRICAO                  ";
        comandaPedido += "\n===========================================\n";

        for (ItemPedido item : itens) {
            comandaPedido += String.format("%-9s ", item.getSpr_qtd() + " - " + item.getCat_nome());
            comandaPedido += String.format("%1s \r\n", item.getPro_nome());
            comandaPedido += String.format("%-9s \r\n", "R$ " + decimalFormat.format(item.getSpr_sub_total()));
            comandaPedido += "-------------------------------------------\n";
        }

        comandaPedido += "\nTotal: R$ " + decimalFormat.format(pedidoModel.getPed_vlr_total());
        comandaPedido += "\n";

        if (enderecoModel.getEnd_logradouro() != null) {
            comandaPedido += "Tx. Entrega: R$ " + (enderecoModel.getEnd_taxa_entrega() == 0 ? "0,00" : decimalFormat.format(enderecoModel.getEnd_taxa_entrega()));
            comandaPedido += "\nTroco: R$ " + decimalFormat.format(pedidoModel.getPed_troco_delivery());
            comandaPedido += "\nTipo Pagamento: " + pedidoModel.getPed_tipo_pagamento();
        }

        comandaPedido += "\nObs:_______________________________________\n";
        comandaPedido += "\n";

        System.out.println("Imprimindo comanda...");
        System.out.println(comandaPedido);

        String driverImpressoraCnf = Configuracao.lerConfiguracao("prop.driverImpressora");

        if (Impressora.imprimir(comandaPedido, driverImpressoraCnf)) {

            if (segundaVia) Impressora.imprimir(comandaPedido, driverImpressoraCnf);
            System.out.println("Comanda impressa com sucesso");
            return true;
        } else {

            System.out.println("Falha ao imprimir comanda");
            return false;
        }
    }
}
