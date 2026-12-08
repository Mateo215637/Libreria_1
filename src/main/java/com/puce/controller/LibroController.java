package com.puce.controller;

import com.puce.entity.Libro;
import com.puce.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public String mostrarLibros(@RequestParam(name = "inputLibro", required = false, defaultValue = "") String inputLibro, Model model) {
        List<Libro> libros = libroService.buscarLibroTitle(inputLibro);
        model.addAttribute("inputLibro", inputLibro);
        model.addAttribute("libros", libros);
        return "pages/libroLista";
    }

    @GetMapping("/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("libro", new Libro());
        return "pages/libroForm";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@Valid @ModelAttribute("libro") Libro libro, BindingResult result) {
        if (result.hasErrors()) {
            return "pages/libroForm";
        }
        libroService.guardarLibro(libro);
        return "redirect:/libros";
    }

    @GetMapping("/editar/{id}")
    public String editarLibro(@PathVariable Long id, Model model) {
        Libro libro = libroService.buscarLibroById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        model.addAttribute("libro", libro);
        return "pages/libroForm";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return "redirect:/libros";
    }
}