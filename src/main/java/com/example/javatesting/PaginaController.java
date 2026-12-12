package com.example.javatesting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.javatesting.curso.CursoService;
import com.example.javatesting.tarea.TareaService;

/**
 * Semana 3: la portada incorpora el gestor de tareas y el catálogo sigue
 * usando el servicio. El formulario de contacto ya valida y guarda mensajes.
 */
@Controller
public class PaginaController {

	private final CursoService cursoService;

	private final TareaService tareaService;

	public PaginaController(CursoService cursoService, TareaService tareaService) {
		this.cursoService = cursoService;
		this.tareaService = tareaService;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("tareas", tareaService.listar());
		model.addAttribute("cursos", cursoService.destacados());
		model.addAttribute("estadisticas", cursoService.estadisticas());
		return "index";
	}

}
