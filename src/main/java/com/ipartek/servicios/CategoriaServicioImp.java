package com.ipartek.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipartek.modelo.Categoria;
import com.ipartek.repositorio.CategoriaRepositorio;

@Service
public class CategoriaServicioImp implements CategoriaServicio {

	@Autowired
	private CategoriaRepositorio categoriaRepo;

	@Override
	public List<Categoria> obtenerTodos() {

		try {
			return categoriaRepo.findAll();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public Categoria obtenerPorId(Integer id) {
		try {
			return categoriaRepo.findById(id).orElse(new Categoria());
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public Categoria insertar(Categoria cat) {

		try {
			if (cat.getId() == null) {
				return categoriaRepo.save(cat);
			} else {
				return null;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public Categoria modificar(Categoria cat) {
		// TODO Auto-generated method stub
		try {
			if (categoriaRepo.existsById(cat.getId())) {
				return categoriaRepo.save(cat);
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
			if (categoriaRepo.existsById(id)) {
				categoriaRepo.deleteById(id);
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public Boolean comprobarSiExiste(Integer id) {
		// TODO Auto-generated method stub
		try {
			return categoriaRepo.existsById(id);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return null;
		}
	}

	@Override
	public void resetearAutoIncrement() {
		// TODO Auto-generated method stub
		try {
			categoriaRepo.resetearAutoinc();
		} catch (Exception e) {
			// TODO Auto-generated catch block

		}
	}

	@Override
	public void insertarConId(Categoria cat) {
		try {
			categoriaRepo.insertarConId(cat.getId(), cat.getNombre());
		} catch (Exception e) {
			// TODO Auto-generated catch block

		}

	}

	@Override
	public Integer contarRegistros() {
		try {
			return (int) categoriaRepo.count();
		} catch (Exception e) {
			// TODO: handle exception
			return null;
		}

	}

}
