package com.practicajava;

public class Gerente extends Persona implements Trabajador {

	private String departamento;	
	
	public Gerente(String nombre, int edad, String departamento) {
		super(nombre, edad);
		// TODO Auto-generated constructor stub
		this.departamento = departamento;
	}

	@Override
	public void trabajar() {
		// TODO Auto-generated method stub
		System.out.println("El gerente " + this.getNombre() + " está dirigiendo el departamento de " + this.departamento);
		
	}
	
}
