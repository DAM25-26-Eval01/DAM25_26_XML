package com.dam.vo;

public class Videojuego {
	
	private String titulo;
	private String companhia;
	private int anho;
	
	public Videojuego() {};
	
	public Videojuego(String titulo, String companhia, int anho) {
		this.titulo = titulo;
		this.companhia = companhia;
		this.anho = anho;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getCompanhia() {
		return companhia;
	}

	public void setCompañia(String companhia) {
		this.companhia = companhia;
	}

	public int getAnho() {
		return anho;
	}

	public void setAño(int anho) {
		this.anho = anho;
	}
	
	
	
	

}
