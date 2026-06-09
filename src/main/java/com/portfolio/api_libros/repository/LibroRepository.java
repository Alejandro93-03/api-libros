package com.portfolio.api_libros.repository;

import com.portfolio.api_libros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
	// Al extender JpaRepository, ya tengo métodos como findAll(), save(),
	// deleteById(), etc.
}