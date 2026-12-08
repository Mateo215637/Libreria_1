package com.puce.service;

import com.puce.entity.Libro;
import com.puce.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // Leer - Select
    public List<Libro> leerLibros() {
        return libroRepository.findAll();
    }

    // Buscar el libro por id
    public Optional<Libro> buscarLibroById(Long id) {
        return libroRepository.findById(id);
    }

    // Buscar el libro por el título
    public List<Libro> buscarLibroTitle(String inputTitulo) {
        if (inputTitulo == null || inputTitulo.isEmpty()) {
            return libroRepository.findAll();
        } else {
            return libroRepository.findByTituloContainingIgnoreCase(inputTitulo);
        }
    }

    // Guardar
    public Libro guardarLibro(Libro libro) {
        libroRepository.save(libro);
        return libro;
    }

    // Actualizar
    public Libro actualizarlibro(Long id, Libro libro) {
        Libro libroExistente = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setEditorial(libro.getEditorial());
        libroExistente.setGenero(libro.getGenero());
        libroExistente.setNumero_paginas(libro.getNumero_paginas());
        return libroRepository.save(libroExistente);
    }

    // Eliminar
    public void eliminarLibro(Long id) {
        Libro libroEliminar = buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroRepository.delete(libroEliminar);
    }

    // Listar todos
    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }
}
