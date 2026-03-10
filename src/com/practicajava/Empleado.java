package com.practicajava;

public class Empleado extends Persona implements Trabajador {

	private double salario;	

	public Empleado(String nombre, int edad, double salario) {
		super(nombre, edad);
		// TODO Auto-generated constructor stub
		
		if(salario < 1000) {
			throw new SalarioInvalidException("El salario es demasiado bajo");
		}
			
		this.salario = salario;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public void mostrarSalario() {
        System.out.println("Salario: " + salario);
    }
	
	@Override
	public void trabajar() {
		System.out.println(this.getNombre() + " esta trabajando...");
	}
	
	
	
	
	
}
