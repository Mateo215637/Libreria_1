package com.puce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotBlank(message = "El título es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,:;()-]{2,100}$", message = "Título inválido (2 a 100 caracteres válidos)")
    private String titulo;

    @NotBlank(message = "La editorial es obligatoria")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.&-]{2,60}$", message = "Editorial inválida")
    private String editorial;

    @NotBlank(message = "El género es obligatorio")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s-]{3,40}$", message = "El género solo debe contener letras")
    private String genero;

    @Min(value = 1, message = "Debe tener al menos 1 página")
    @Max(value = 10000, message = "Máximo 10000 páginas")
    private int numero_paginas;

    // --- 3 ATRIBUTOS NUEVOS ---

    @NotBlank(message = "El autor es obligatorio")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s.]{3,80}$", message = "El autor solo debe contener letras y puntos")
    private String autor;

    @NotBlank(message = "El año de publicación es obligatorio")
    @Pattern(regexp = "^(1[0-9]{3}|20[0-2][0-9])$", message = "Ingrese un año válido entre 1000 y 2029")
    private String anio_publicacion;

    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^(97[89]-?)?[0-9]{1,5}-?[0-9]{1,7}-?[0-9]{1,7}-?[0-9X]$", message = "Formato de ISBN inválido (Ej: 978-84-376-0494-7)")
    private String isbn;
}