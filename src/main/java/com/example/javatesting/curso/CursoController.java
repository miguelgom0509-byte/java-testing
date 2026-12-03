package com.example.javatesting.curso;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/cursos")
public class CursoController {

	private final CursoService service;

	public CursoController(CursoService service) {
		this.service = service;
	}

	@GetMapping
	public String catalogo(@RequestParam(name = "nivel", required = false) String nivel, Model model) {
		model.addAttribute("cursos", service.listarPorNivel(nivel));
		model.addAttribute("niveles", service.niveles());
		model.addAttribute("nivelActivo", (nivel == null) ? "" : nivel);
		return "cursos";
	}

	@GetMapping("/{slug}")
	public String detalle(@PathVariable String slug, Model model) {
		Curso curso = service.buscarPorSlug(slug);
		model.addAttribute("curso", curso);
		model.addAttribute("relacionados", service.listar()
			.stream()
			.filter(otro -> !otro.slug().equals(slug))
			.limit(2)
			.toList());
		return "curso-detalle";
	}

}
