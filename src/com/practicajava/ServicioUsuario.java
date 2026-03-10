package com.practicajava;

public class ServicioUsuario {
	
	private RepositorioUsuario repo;

    public ServicioUsuario(RepositorioUsuario repo) {
        this.repo = repo;
    }

    public void mostrarUsuario() {
        System.out.println("Usuario: " + repo.obtenerUsuario());
    }

}
