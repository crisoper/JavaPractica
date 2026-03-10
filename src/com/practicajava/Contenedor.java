package com.practicajava;

public class Contenedor {
	
	private RepositorioUsuario repo;
    private ServicioUsuario servicio;

    public Contenedor() {

        repo = new RepositorioUsuario();

        servicio = new ServicioUsuario(repo);

    }

    public ServicioUsuario getServicioUsuario() {
        return servicio;
    }

}
