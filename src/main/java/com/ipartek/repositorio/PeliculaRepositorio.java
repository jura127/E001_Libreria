package com.ipartek.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ipartek.modelo.Pelicula;

@Repository
public interface PeliculaRepositorio extends JpaRepository<Pelicula, Integer> {

	@Query(value = "select * from peliculas where categoriaFK=:idCategoria", nativeQuery = true)
	public List<Pelicula> obtenerTodasPeliculasPorCategoria(@Param(value = "idCategoria") Integer id);

	public List<Pelicula> findByCategoriaFKId(Integer id);

	// metodo derivado de spring data JPA
	public List<Pelicula> findByTituloContainingIgnoreCase(String titulo);

	// con anotacion @Query (JPQL)
	@Query("SELECT p FROM Pelicula p WHERE LOWER(p.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))")
	public List<Pelicula> buscarPorTituloJPQL(@Param("titulo") String titulo);
}
