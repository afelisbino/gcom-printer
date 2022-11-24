package model;

public class Pessoa {
	private int pes_id;
	private String pes_nome;

	public Pessoa() {	}

	public Pessoa(String pes_nome) {
		this.pes_nome = pes_nome;
	}
	public Pessoa(int pes_id, String pes_nome) {
		this.pes_id = pes_id;
		this.pes_nome = pes_nome;
	}

	public int getPes_id() {
		return pes_id;
	}

	public String getPes_nome() {
		return pes_nome;
	}
}
