package com.portfolio.api_libros.controller;

import com.portfolio.api_libros.model.Libro;
import com.portfolio.api_libros.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/libros")
@Tag(name = "Libros", description = "Operaciones relacionadas con la gestión de libros en una biblioteca")
public class LibroController {

	@Autowired
	private LibroService libroService;

	// GET: /api/libros
	@GetMapping
	@Operation(summary = "Obtener todos los libros", description = "Devuelve una lista completa de todos los libros almacenados.")
	public List<Libro> listarTodos() {
		return libroService.obtenerTodos();
	}

	// GET: /api/libros/1
	@GetMapping("/{id}")
	@Operation(summary = "Obtener un libro por su ID", description = "Busca y devuelve los detalles de un libro específico utilizando su identificador.")
	public ResponseEntity<Libro> obtenerLibro(@PathVariable Long id) {
		Optional<Libro> libro = libroService.obtenerPorId(id);
		return libro.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	// POST: /api/libros
	@PostMapping
	@Operation(summary = "Crear un nuevo libro", description = "Registra un nuevo libro en la base de datos con los datos proporcionados en la petición.")
	public Libro crearLibro(@RequestBody Libro libro) {
		return libroService.guardarLibro(libro);
	}

	// PUT: /api/libros/1
	@PutMapping("/{id}")
	@Operation(summary = "Actualizar un libro existente", description = "Modifica los detalles de un libro ya existente (título, autor, ISBN) buscándolo por su ID.")
	public ResponseEntity<Libro> actualizarLibro(@PathVariable Long id, @RequestBody Libro detallesLibro) {
		Optional<Libro> libroExistente = libroService.obtenerPorId(id);

		if (libroExistente.isPresent()) {
			Libro libroActualizado = libroExistente.get();
			libroActualizado.setTitulo(detallesLibro.getTitulo());
			libroActualizado.setAutor(detallesLibro.getAutor());
			libroActualizado.setIsbn(detallesLibro.getIsbn());

			return ResponseEntity.ok(libroService.guardarLibro(libroActualizado));
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	// DELETE: /api/libros/1
	@DeleteMapping("/{id}")
	@Operation(summary = "Eliminar un libro", description = "Elimina un libro de la base de datos utilizando su ID.")
	public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
		if (libroService.obtenerPorId(id).isPresent()) {
			libroService.eliminarLibro(id);
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
