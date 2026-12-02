package com.ipartek.servicios;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.modelo.Pelicula;
import com.ipartek.repositorio.PeliculaRepositorio;

@Service
public class PeliculaServicioImp implements PeliculaServicio {

	@Autowired
	private PeliculaRepositorio peliRepo;

	@Override
	public List<Pelicula> obtenerTodos() {
		try {
			return peliRepo.findAll();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}

	}

	@Override
	public List<Pelicula> obtenerTodosCategoria(Integer idCategoria) {
		try {
			return peliRepo.findByCategoriaFKId(idCategoria);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}

	}

	@Override
	public Pelicula obtenerPorId(Integer id) {
		// TODO Auto-generated method stub
		return peliRepo.findById(id).orElse(new Pelicula());
	}

	@Override
	public Pelicula insertar(Pelicula pel) {
		// TODO Auto-generated method stub
		try {
			if (pel.getId() == null) {
				return peliRepo.save(pel);
			} else {
				return null;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public Pelicula modificar(Pelicula pel) {
		// TODO Auto-generated method stub
		try {
			if (peliRepo.existsById(pel.getId())) {
				return peliRepo.save(pel);
			} else {
				return null;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public Boolean borrar(Integer id) {
		try {
			if (peliRepo.existsById(id)) {
				peliRepo.deleteById(id);
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public Boolean borrarMultiple(Integer[] ids) {
		try {

			peliRepo.deleteAllByIdInBatch(Arrays.asList(ids));

			for (Integer elem : ids) {
				if (peliRepo.existsById(elem)) {
					return false;
				}
			}
			return true;

		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public Boolean comprobarSiExiste(Integer id) {
		// TODO Auto-generated method stub
		try {
			return peliRepo.existsById(id);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public List<Pelicula> buscarPorTitulo(String titulo) {
		try {
			// Opcion con metodo derivado de JPA:
			return peliRepo.findByTituloContainingIgnoreCase(titulo);

			// O si prefiero utilizar el metodo @Query lo dejo aqui como seria:
			// return peliRepo.buscarPorTituloJPQL(titulo);
		} catch (Exception e) {
			return null;
		}

	}

}
