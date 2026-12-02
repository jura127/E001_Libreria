package com.ipartek.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ipartek.modelo.Pelicula;
import com.ipartek.servicios.CategoriaServicio;
import com.ipartek.servicios.PeliculaServicio;

@Controller
public class PeliculaControlador {

	@Autowired
	private PeliculaServicio peliServ;

	@Autowired
	private CategoriaServicio categoriaServ;

	// insertarPelicula
	@PostMapping("/insertarPelicula")
	public String insertarPelicula(RedirectAttributes redirect, @ModelAttribute Pelicula objPelicula) {
		try {
			Pelicula resultado = peliServ.insertar(objPelicula);

			if (resultado != null && resultado.getId() != null) {
				redirect.addFlashAttribute("f_mensaje", "Pelicula insertada correctamente");
			} else {
				redirect.addFlashAttribute("f_mensaje", "No se inserto la pelicula");
			}

		} catch (Exception e) {
			redirect.addFlashAttribute("f_mensaje", "Error");
		}

		return "redirect:/menuPeliculas";
	}

	// borrarPelicula
	@GetMapping("/borrarPelicula")
	public String borrarPelicula(RedirectAttributes redirect, @RequestParam Integer id) {
		try {
			Boolean resultado = peliServ.borrar(id);
			if (Boolean.TRUE.equals(resultado)) {
				redirect.addFlashAttribute("f_mensaje", "Pelicula borrada correctamente");
			} else if (Boolean.FALSE.equals(resultado)) {
				redirect.addFlashAttribute("f_mensaje", "Pelicula no borrada");
			} else {
				redirect.addFlashAttribute("f_mensaje", "Pelicula no borrada por null");
			}
		} catch (Exception e) {
			redirect.addFlashAttribute("f_mensaje", "Error");
		}
		return "redirect:/menuPeliculas";
	}

	// modificarPelicula
	@GetMapping("/modificarPelicula")
	public String modificarPelicula(Model model, @RequestParam Integer id, RedirectAttributes redirect) {
		try {
			if (peliServ.comprobarSiExiste(id)) {
				model.addAttribute("objPelicula", peliServ.obtenerPorId(id));
				model.addAttribute("listaCategorias", categoriaServ.obtenerTodos());

				System.out.println(peliServ.obtenerPorId(id));

				return "frm_modificar_pelicula";
			} else {
				redirect.addFlashAttribute("f_mensaje", "La pelicula no existe");
				return "redirect:/menuPeliculas";
			}
		} catch (Exception e) {
			redirect.addFlashAttribute("f_mensaje", "Error en la BD");
			return "redirect:/menuPeliculas";
		}
	}

	// modificarPelicula (POST)
	@PostMapping("/modificarPelicula")
	public String modificarLibro(RedirectAttributes redirect, @ModelAttribute Pelicula objPelicula) {
		try {
			Pelicula resultado = peliServ.modificar(objPelicula);
			if (resultado != null && resultado.getId() != null) {
				redirect.addFlashAttribute("f_mensaje", "La pelicula se modifico");
			} else {
				redirect.addFlashAttribute("f_mensaje", "La pelicula no se pudo modificar");
			}
		} catch (Exception e) {
			redirect.addFlashAttribute("f_mensaje", "Error");
		}
		return "redirect:/menuPeliculas";
	}

	// buscarPelicula
	@PostMapping("/buscarPelicula")
	public String buscarPelicula(@RequestParam(required = false) String titulo, Model model) {
		try {
			if (titulo != null && !titulo.trim().isEmpty()) {
				model.addAttribute("listaPeliculas", peliServ.buscarPorTitulo(titulo));
			} else {
				model.addAttribute("listaPeliculas", peliServ.obtenerTodos());
			}
			model.addAttribute("busquedaActual", titulo);

			model.addAttribute("objPelicula", new Pelicula());
			model.addAttribute("listaCategorias", categoriaServ.obtenerTodos());
		} catch (Exception e) {
			model.addAttribute("f_mensaje", "Error al realizar la busqueda");
		}
		// IMPORTANTE: Devolver la vista directa, NO 'redirect:', para que el Model
		// llegue al HTML/JSP
		return "peliculas";
	}

	// borrarPelicula
	@PostMapping("/borrarMultiple")
	public String borrarMultiple(RedirectAttributes redirect, @RequestParam Integer[] multi) {
		try {
			Boolean resultado = peliServ.borrarMultiple(multi);
			if (resultado) {
				redirect.addFlashAttribute("f_mensaje", "Borrados todos correctamente");
			} else if (!resultado) {
				redirect.addFlashAttribute("f_mensaje", "No se pudo borrar alguno o todos");
			} else {
				redirect.addFlashAttribute("f_mensaje", "Error");
			}
		} catch (Exception e) {
			redirect.addFlashAttribute("f_mensaje", "Error");
		}
		return "redirect:/menuPeliculas";
	}

}