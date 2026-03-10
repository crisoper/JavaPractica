package com.practicajava;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import java.util.Set;
import java.util.HashSet;

import java.util.Map;
import java.util.HashMap;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Hola mundo desde Java");
		
		
//		System.out.println("Creando objetos en Java");
//		Persona persona1 = new Persona("Percy Crisólogo", 22);
//		persona1.saludar();
//		System.out.println(persona1);
//		System.out.println("Nombre: " + persona1.getNombre());
//		System.out.println("Edad: " + persona1.getEdad());
//		
		
//		Empleado empleado1 = new Empleado("Luciana Fuster", 21, 5500);
//		empleado1.saludar();
//		System.out.println("Empleado: " + empleado1);
//		System.out.println("Salario: " + empleado1.getSalario());
//		empleado1.trabajar();
//		
//		System.out.println("\n-------------------------------");
//		
//		Empleado empleado2 = new Empleado("Timoteo", 50, 5000);
//		empleado2.saludar();
//		empleado2.trabajar();
//		
//		System.out.println("\n-------------------------------");
//		Empleado emp = new Empleado("Ana", 30, 2500);
//        emp.saludar();
//        emp.trabajar();
//        emp.mostrarSalario();
//        
//        System.out.println("\n-------------------------------");
//		Gerente gerente1 = new Gerente("Percy", 30, "Desarrollo Wen y Aplicaciones Distribuidas");
//		gerente1.saludar();
//		gerente1.trabajar();
//		
		
//		System.out.println("\n-------------------------------");
//		
//		List<Empleado> empleados = new ArrayList<>();
//		
//		empleados.add(new Empleado("Percy Crisólogo", 22, 2500));
//		empleados.add(new Empleado("Juan Quispe", 35, 2500));
//		empleados.add(new Empleado("Mateo Crisologo", 21, 3500));
//		
//		for(Empleado e : empleados) {
//			e.saludar();
//			e.trabajar();
//		}
		
		
//		Set<String> nombres = new HashSet<String>();
//		
//		nombres.add("Percy");
//		nombres.add("Mateo");
//		nombres.add("Sofia");
//		nombres.add("Ailany");
//		nombres.add("Linda");
//		nombres.add("Percy");
//		nombres.add("Mateo");
//		nombres.add("Linda");
//		
//		System.out.println(nombres);
		
		
//		Map<Integer, String> empleados = new HashMap<>();		
//		empleados.put(1, "Percy Crisologo");
//		empleados.put(2, "Linda Cruzado");
//		empleados.put(3, "Yajaira Vasquez");
//		empleados.put(4, "Gokú");
//		
//		System.out.println(empleados);
//		System.out.println(empleados.get(1));
//		System.out.println(empleados.get(4));
		
		
//		try {
//			Persona persona = new Persona("Maria Estacia", -10);
//			persona.saludar();
//			
//		} catch (IllegalArgumentException e) {
//			System.out.println("Error: " + e.getMessage());
//		}
		
		
//		try {
//			
//			Empleado empleado1 = new Empleado("Aracely Chavez", 22, 1250);
//			empleado1.saludar();
//			empleado1.trabajar();
//			
//		} catch(IllegalArgumentException e) {
//			System.out.println("Error: " + e.getMessage());
//		}		
		
		
		
//		List<Empleado> empleados = new ArrayList<>();
//
//        empleados.add(new Empleado("Ana", 30, 2500));
//        empleados.add(new Empleado("Luis", 28, 1800));
//        empleados.add(new Empleado("Carlos", 35, 2000));
//        empleados.add(new Empleado("Merly", 25, 3000));
//        empleados.add(new Empleado("Percy", 40, 3000));
//        empleados.add(new Empleado("Andrea", 27, 3000));
//        empleados.add(new Empleado("Emi", 1, 3000));
//        empleados.add(new Empleado("Ema", 12, 3000));
//        empleados.add(new Empleado("Finnick", 10, 3000));
//        empleados.add(new Empleado("Jheni", 26, 2100));
//        
//       empleados.forEach(emp -> System.out.println(emp.getNombre()));
//       
//       empleados.stream()
//       .filter(emp -> emp.getSalario() > 2500)
//       .forEach(e -> e.saludar());
        
//        empleados.stream()
//        .map(e -> e.getNombre())
//        .forEach(nombre -> System.out.println(nombre));
        
        
//        Long total = empleados.stream().filter(e -> e.getSalario() > 2500).count();
//        
//        System.out.println(total);
        
        
//        empleados.stream()
//        .filter(e -> e.getSalario() > 2500)
//        .forEach(e -> System.out.println(e.getNombre() + " - " + e.getSalario()));
       
        
//        Class<Persona> clase = Persona.class;
//
//        if (clase.isAnnotationPresent(InterfaceAutor.class)) {
//
//        	InterfaceAutor info = clase.getAnnotation(InterfaceAutor.class);
//
//            System.out.println("Autor: " + info.nombre());
//            System.out.println("Fecha: " + info.fecha());
//        }
//        
		
		
		Contenedor contenedor = new Contenedor();
        ServicioUsuario servicio = contenedor.getServicioUsuario();
        servicio.mostrarUsuario();
        
        
       
	}

}
