package model;

public class ItemPedido {

	private String pro_nome;
	private int spr_qtd;
	private String cat_nome;
	private Float spr_sub_total;
	private Pedido pedido;
	
	public ItemPedido(String pro_nome, int spr_qtd, String cat_nome, Float spr_sub_toal) {
		this.pro_nome = pro_nome;
		this.spr_qtd = spr_qtd;
		this.cat_nome = cat_nome;
		this.spr_sub_total = spr_sub_toal;
	}

	public String getPro_nome() {
		return pro_nome;
	}

	public int getSpr_qtd() {
		return spr_qtd;
	}

	public String getCat_nome() {
		return cat_nome;
	}

	public Pedido getPedido() {
		return pedido;
	}
	
	public Float getSpr_sub_total() {
		return spr_sub_total;
	}

	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}
	
}
