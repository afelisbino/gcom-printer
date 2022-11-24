package model;

public class Telefone {
	private int tel_id;
	private String tel_numero;
	private Pessoa pessoa;
	
	public Telefone() {}
	public Telefone(int tel_id, String tel_numero) {
		this.tel_id = tel_id;
		this.tel_numero = tel_numero;
	}

	public int getTel_id() {
		return tel_id;
	}

	public String getTel_numero() {
		return tel_numero;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setTel_id(int tel_id) {
		this.tel_id = tel_id;
	}

	public void setTel_numero(String tel_numero) {
		this.tel_numero = tel_numero;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}	
}
