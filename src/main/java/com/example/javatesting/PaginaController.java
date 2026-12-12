package com.example.javatesting;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Semana 1: la versión más sencilla de CodeLab. Solo portada, listado de
 * cursos y página de contacto. Todavía no hay servicios, filtros, detalle ni
 * gestor de tareas.
 */
@Controller
public class PaginaController {

	private final List<CursoInicial> cursos = List.of(
			new CursoInicial("java-desde-cero", "Java desde cero", "Principiante", "Miguel Gómez", 8, "☕",
					"De la sintaxis a tu primera aplicación con Spring Boot."),
			new CursoInicial("python-para-datos", "Python para datos", "Intermedio", "Laura Ríos", 10, "🐍",
					"Automatiza, analiza y visualiza datos con Python."),
			new CursoInicial("desarrollo-web-full-stack", "Desarrollo Web Full Stack", "Avanzado", "Andrés Torres", 12,
					"🌐", "Interfaces modernas, APIs y despliegue."),
			new CursoInicial("sql-y-bases-de-datos", "SQL y bases de datos", "Intermedio", "Camila Herrera", 6, "🗄️",
					"Modela, consulta y optimiza datos reales."),
			new CursoInicial("testing-automatizado", "Testing automatizado", "Intermedio", "Miguel Gómez", 7, "🧪",
					"Protege tu código con pruebas en cada nivel."),
			new CursoInicial("git-y-github", "Git y GitHub", "Principiante", "Laura Ríos", 4, "🌿",
					"Versiona, colabora y automatiza tu trabajo."));

	@GetMapping("/")
	public String inicio(Model model) {
		model.addAttribute("cursos", cursos.subList(0, 3));
		model.addAttribute("totalCursos", cursos.size());
		return "index";
	}

	@GetMapping("/cursos")
	public String catalogo(Model model) {
		model.addAttribute("cursos", cursos);
		return "cursos";
	}

	@GetMapping("/contacto")
	public String contacto() {
		return "contacto";
	}

	public record CursoInicial(String slug, String titulo, String nivel, String instructor, int horas, String icono,
			String descripcion) {
	}

}
