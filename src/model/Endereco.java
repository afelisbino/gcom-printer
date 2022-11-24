package model;

public class Endereco {
	private int end_id;
	private String end_logradouro;
	private String end_bairro;
	private String end_numero;
	private String end_complemento;
	private Float end_taxa_entrega;
	private Pessoa pessoa;
	
	public Endereco() {}
	public Endereco(int end_id, String end_logradouro, String end_bairro, String end_numero, String end_complemento, Float end_taxa_entrega) {
		this.end_id = end_id;
		this.end_logradouro = end_logradouro;
		this.end_bairro = end_bairro;
		this.end_numero = end_numero;
		this.end_complemento = end_complemento;
		this.end_taxa_entrega = end_taxa_entrega;
	}

	public int getEnd_id() {
		return end_id;
	}

	public String getEnd_logradouro() {
		return end_logradouro;
	}

	public String getEnd_bairro() {
		return end_bairro;
	}

	public String getEnd_numero() {
		return end_numero;
	}

	public String getEnd_complemento() {
		return end_complemento;
	}

	public Float getEnd_taxa_entrega() {
		return end_taxa_entrega;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setEnd_id(int end_id) {
		this.end_id = end_id;
	}

	public void setEnd_logradouro(String end_logradouro) {
		this.end_logradouro = end_logradouro;
	}

	public void setEnd_bairro(String end_bairro) {
		this.end_bairro = end_bairro;
	}

	public void setEnd_numero(String end_numero) {
		this.end_numero = end_numero;
	}

	public void setEnd_complemento(String end_complemento) {
		this.end_complemento = end_complemento;
	}

	public void setEnd_taxa_entrega(Float end_taxa_entrega) {
		this.end_taxa_entrega = end_taxa_entrega;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}
}
