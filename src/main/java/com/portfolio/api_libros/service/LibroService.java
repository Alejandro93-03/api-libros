package com.portfolio.api_libros.service;

import com.portfolio.api_libros.model.Libro;
import com.portfolio.api_libros.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

	@Autowired
	private LibroRepository libroRepository;

	public List<Libro> obtenerTodos() {
		return libroRepository.findAll();
	}

	public Optional<Libro> obtenerPorId(Long id) {
		return libroRepository.findById(id);
	}

	public Libro guardarLibro(Libro libro) {
		return libroRepository.save(libro);
	}

	public void eliminarLibro(Long id) {
		libroRepository.deleteById(id);
	}
}
