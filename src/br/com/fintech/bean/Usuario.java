package br.com.fintech.bean;

import br.com.fintech.util.CriptografiaUtils;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    
    public Usuario() {
		super();
	}
    
	public Usuario(String nome, String email, String senha) {
		super();
		this.nome = nome;
		this.email = email;
		setSenha(senha);
	}

	public Usuario(String email, String senha) {
		this.email = email;
		setSenha(senha);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		try {
			this.senha = CriptografiaUtils.criptografar(senha);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}
