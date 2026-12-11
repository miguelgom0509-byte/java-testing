package com.example.javatesting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.javatesting.curso.CursoService;
import com.example.javatesting.tarea.TareaService;

@Controller
public class PaginaController {

	private final TareaService tareaService;

	private final CursoService cursoService;

	public PaginaController(TareaService tareaService, CursoService cursoService) {
		this.tareaService = tareaService;
		this.cursoService = cursoService;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("tareas", tareaService.listar());
		model.addAttribute("cursos", cursoService.destacados());
		model.addAttribute("estadisticas", cursoService.estadisticas());
		return "index";
	}

	@GetMapping("/ruta")
	public String ruta(Model model) {
		model.addAttribute("estadisticas", cursoService.estadisticas());
		return "ruta";
	}

	@GetMapping("/acerca")
	public String acerca(Model model) {
		model.addAttribute("estadisticas", cursoService.estadisticas());
		return "acerca";
	}

}
