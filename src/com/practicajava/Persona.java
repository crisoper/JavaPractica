package com.practicajava;

@InterfaceAutor(nombre = "Juan", fecha = "2026")
public class Persona {

	private String nombre;
	private int edad;
	
	
	public Persona(String nombre, int edad) {
		super();
		
		if (edad < 0) {
            throw new EdadInvalidaException("La edad no puede ser menor a cero (0)");
        }
		
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public int getEdad() {
		return edad;
	}
	
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public void saludar() {
		System.out.println("Mi nombre es: " + nombre);
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + "]";
	}
	
	
	
}
