package com.ipartek.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.ipartek.modelo.Categoria;
import com.ipartek.servicios.CategoriaServicio;

@Controller
public class CategoriaControlador {

	@Autowired
	private CategoriaServicio categoriaServ;

	@GetMapping("/obtenerTodasLasCategorias")
	public String obtenerTodasLasCategorias() {

		List<Categoria> lista = categoriaServ.obtenerTodos();

		for (Categoria elem : lista) {
			System.out.println(elem);
		}

		return "";

	}

}
