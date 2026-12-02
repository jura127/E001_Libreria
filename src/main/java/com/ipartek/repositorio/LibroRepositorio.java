package com.ipartek.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ipartek.modelo.Libro;

@Repository
public interface LibroRepositorio extends JpaRepository<Libro, Integer> {

//	//si dominas jsql y ves que puedes conseguirlos
//	@Query(value = """
//			select l from libros l
//			where autorFk=:idAutor
//			""")
//	public List<Libro> obtenerTodosLibrosPorAutor(@Param(value = "idAutor") Integer idAutor);

	// por si sabes utilizar sql y te gusta
	@Query(value = "select * from libros where autorFk=:idAutor", nativeQuery = true)
	public List<Libro> obtenerTodosLibrosPorAutor2(@Param(value = "idAutor") Integer idAutor);

	// jpa y encima terminas mas rapido
	public List<Libro> findByAutorFKId(Integer id);

}
