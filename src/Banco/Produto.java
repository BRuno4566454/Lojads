package Banco;

public class Produto {
	
	private String descricao;
	private String Tamanho;
	double Preco;

	 public Produto(String descricao, String tamanho, double preco) {
	        this.descricao = descricao;
	        this.Tamanho = tamanho;
	        this.Preco = preco;
	    }

	    
	    public String getDescricao() {
	        return descricao;
	    }

	  public String getTamanho() {
		  return Tamanho;
	  }
	  
	  public double getPreco() {
		  return Preco;
	  }
	  
	  
	  public void setDescricao(String descricao) {
		  this.descricao = descricao;
	  }
	  
	  public void setTamanho(String tamanho) {
		  this.Tamanho = tamanho;
	  }
	  
	  public void setPreco(double preco) {
		this.Preco = preco;  
	  }
	  
}
