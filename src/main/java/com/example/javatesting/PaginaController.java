package com.example.javatesting;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.javatesting.curso.CursoService;

/**
 * Semana 2: la portada y el catálogo ya usan el servicio de cursos. La
 * búsqueda, los filtros y las estadísticas dejan de estar escritos a mano.
 */
@Controller
public class PaginaController {

	private final CursoService cursoService;

	public PaginaController(CursoService cursoService) {
		this.cursoService = cursoService;
	}

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("cursos", cursoService.destacados());
		model.addAttribute("estadisticas", cursoService.estadisticas());
		return "index";
	}

	@GetMapping("/contacto")
	public String contacto() {
		return "contacto";
	}

}
