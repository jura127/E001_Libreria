package com.ipartek.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.modelo.Categoria;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;

@Service
public class CargarInicioServicio {

	@Autowired
	private CategoriaServicio categoriaServ;

	@PostConstruct
	@Transactional
	public void cargarInicio() {

		if (categoriaServ.contarRegistros() == 0) {

			categoriaServ.resetearAutoIncrement();

			categoriaServ.insertarConId(new Categoria(1, "Acción"));
			categoriaServ.insertarConId(new Categoria(2, "Comedia"));
			categoriaServ.insertarConId(new Categoria(3, "Ciencia Ficción"));
			categoriaServ.insertarConId(new Categoria(4, "Drama"));
			categoriaServ.insertarConId(new Categoria(5, "Animación"));
			categoriaServ.insertarConId(new Categoria(6, "Terror"));
			categoriaServ.insertarConId(new Categoria(7, "Aventura"));
			categoriaServ.insertarConId(new Categoria(8, "Fantasía"));
			categoriaServ.insertarConId(new Categoria(9, "Romance"));
			categoriaServ.insertarConId(new Categoria(10, "Documental"));

		}
	}
}