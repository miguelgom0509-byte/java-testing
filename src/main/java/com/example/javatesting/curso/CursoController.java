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
	public String catalogo(@RequestParam(name = "nivel", required = false) String nivel,
			@RequestParam(name = "q", required = false) String q, Model model) {
		String nivelActivo = (nivel == null) ? "" : nivel.trim();
		String busqueda = (q == null || q.isBlank()) ? null : q.trim();
		model.addAttribute("cursos", service.buscar(nivelActivo, busqueda));
		model.addAttribute("niveles", service.niveles());
		model.addAttribute("nivelActivo", nivelActivo);
		model.addAttribute("busqueda", busqueda);
		model.addAttribute("hayFiltros", busqueda != null || !nivelActivo.isEmpty());
		model.addAttribute("estadisticas", service.estadisticas());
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
