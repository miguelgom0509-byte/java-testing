package com.example.javatesting.curso;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CursoService {

	private final List<Curso> cursos = List.of(
			new Curso("java-desde-cero", "Java desde cero",
					"Aprende las bases del lenguaje, la programación orientada a objetos y crea tu primera aplicación con Spring Boot.",
					"Principiante", 8, 4.9, 6, "☕", "unitarias", "Miguel Gómez",
					List.of("POO", "Colecciones", "Spring Boot"),
					List.of("Escribir tus primeros programas en Java", "Dominar clases, objetos y herencia",
							"Trabajar con colecciones y streams", "Crear una API con Spring Boot")),
			new Curso("python-para-datos", "Python para datos",
					"Automatiza tareas, analiza datos y crea scripts útiles con una de las comunidades más grandes del mundo.",
					"Intermedio", 10, 4.8, 5, "🐍", "integracion", "Laura Ríos",
					List.of("Python", "Pandas", "Automatización"),
					List.of("Automatizar tareas repetitivas", "Analizar datos con Pandas", "Crear gráficos y reportes",
							"Organizar proyectos en módulos")),
			new Curso("desarrollo-web-full-stack", "Desarrollo Web Full Stack",
					"Construye interfaces modernas, programa en el navegador y conecta todo con una API y una base de datos.",
					"Avanzado", 12, 5.0, 8, "🌐", "e2e", "Andrés Torres",
					List.of("HTML/CSS", "JavaScript", "APIs"),
					List.of("Maquetar interfaces responsive", "Programar en el navegador con JavaScript",
							"Consumir y crear APIs", "Desplegar una app full stack")),
			new Curso("sql-y-bases-de-datos", "SQL y bases de datos",
					"Diseña, consulta y optimiza bases de datos relacionales para aplicaciones del mundo real.",
					"Intermedio", 6, 4.7, 5, "🗄️", "e2e", "Camila Herrera",
					List.of("SQL", "Modelado", "Consultas"),
					List.of("Diseñar tablas y relaciones", "Escribir consultas eficientes", "Usar joins y agregaciones",
							"Modelar datos para una app real")),
			new Curso("testing-automatizado", "Testing automatizado",
					"Aprende a proteger tu código con pruebas unitarias, de integración y de extremo a extremo.",
					"Intermedio", 7, 4.9, 6, "🧪", "integracion", "Miguel Gómez",
					List.of("JUnit", "Selenium", "Mockito"),
					List.of("Escribir pruebas unitarias con JUnit", "Aislar dependencias con Mockito",
							"Automatizar el navegador con Selenium", "Integrar las pruebas en Maven")),
			new Curso("git-y-github", "Git y GitHub",
					"Versiona tu código con confianza, trabaja en equipo y automatiza tus primeras integraciones.",
					"Principiante", 4, 4.8, 4, "🌿", "unitarias", "Laura Ríos",
					List.of("Ramas", "Pull Requests", "CI"),
					List.of("Versionar tu código con Git", "Trabajar con ramas y merges", "Colaborar con Pull Requests",
							"Automatizar con GitHub Actions")));

	public List<Curso> listar() {
		return cursos;
	}

	public List<Curso> listarPorNivel(String nivel) {
		if (nivel == null || nivel.isBlank()) {
			return cursos;
		}
		String buscado = nivel.trim();
		return cursos.stream()
			.filter(curso -> curso.nivel().equalsIgnoreCase(buscado))
			.toList();
	}

	public Curso buscarPorSlug(String slug) {
		return cursos.stream()
			.filter(curso -> curso.slug().equals(slug))
			.findFirst()
			.orElseThrow(() -> new CursoNoEncontradoException(slug));
	}

	public List<String> niveles() {
		return cursos.stream().map(Curso::nivel).distinct().toList();
	}

	public List<Curso> destacados() {
		return cursos.stream().limit(3).toList();
	}

}
