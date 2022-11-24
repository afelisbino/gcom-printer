package model;

public class Pedido {
	private int ped_id;
	private String ped_data;
	private Float ped_vlr_total;
	private Pessoa pessoa;
	private Float ped_troco_delivery;
	private int ped_sequencia_delivery;

	private String ped_tipo_pagamento;
	
	public Pedido(int ped_id, String ped_data, Float ped_vlr_total) {
		this.ped_id = ped_id;
		this.ped_data = ped_data;
		this.ped_vlr_total = ped_vlr_total;
	}

	public int getPed_id() {
		return ped_id;
	}

	public String getPed_data() {
		return ped_data;
	}

	public Float getPed_vlr_total() {
		return ped_vlr_total;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPed_id(int ped_id) {
		this.ped_id = ped_id;
	}

	public void setPed_data(String ped_data) {
		this.ped_data = ped_data;
	}

	public void setPed_vlr_total(Float ped_vlr_total) {
		this.ped_vlr_total = ped_vlr_total;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Float getPed_troco_delivery() {
		return ped_troco_delivery;
	}

	public void setPed_troco_delivery(Float ped_troco_delivery) {
		this.ped_troco_delivery = ped_troco_delivery;
	}

	public int getPed_sequencia_delivery() {
		return ped_sequencia_delivery;
	}

	public void setPed_sequencia_delivery(int ped_sequencia_delivery) {
		this.ped_sequencia_delivery = ped_sequencia_delivery;
	}

	public String getPed_tipo_pagamento() {
		return ped_tipo_pagamento;
	}

	public void setPed_tipo_pagamento(String ped_tipo_pagamento) {
		this.ped_tipo_pagamento = ped_tipo_pagamento;
	}
}
