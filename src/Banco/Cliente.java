package Banco;

public class Cliente { 

	private String Name;
	private String Nickname;
	private String NivelVip;
	
	public Cliente(String name, String Nickname, String NivelVip) {
	        this.Name = name;
	        this.Nickname = Nickname;
	        this.NivelVip = NivelVip;
	    }

	    
	    public String getName() {
	        return Name;
	    }

	  public String getNickname() {
		  return Nickname;
	  }
	  
	  public String getNivelVip() {
		  return NivelVip;
	  }
	  
	  
	  public void setName(String name) {
		  this.Name = name;
	  }
	  
	  public void setNickname(String nickname) {
		  this.Nickname = nickname;
	  }
	  
	  public void setNivelVip(String nivelVip) {
		this.NivelVip = nivelVip;  
	  }
	  
}

