package com.example.javatesting.curso;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class CursoService {

	private final List<Curso> cursos = List.of(
			new Curso("java-desde-cero", "Java desde cero",
					"De la sintaxis a tu primera aplicación con Spring Boot",
					"Aprende Java desde las bases y termina construyendo una API real con Spring Boot, pruebas y buenas prácticas.",
					"Principiante", 8, 4.9, 128, 640, "☕", "unitarias", "Más popular",
					"Miguel Gómez", "Ingeniero de software y formador",
					"Miguel lleva más de ocho años construyendo aplicaciones Java en producción. Enseña con ejemplos pequeños, código limpio y pruebas desde el primer día.",
					"Noviembre 2026",
					List.of("POO", "Colecciones", "Spring Boot"),
					List.of("Escribir tus primeros programas en Java", "Dominar clases, objetos y herencia",
							"Trabajar con colecciones y streams", "Manejar errores con excepciones",
							"Crear una API con Spring Boot", "Probar tu código con JUnit"),
					List.of("Un ordenador con Windows, macOS o Linux", "Ganas de practicar con código",
							"No se requiere experiencia previa"),
					List.of("Personas que empiezan en programación", "Estudiantes que quieren reforzar Java",
							"Profesionales que migran desde otro lenguaje"),
					List.of(
							new Modulo("Fundamentos del lenguaje",
									"Variables, tipos, operadores y control de flujo.", 95,
									List.of("Tu primer programa en Java", "Variables y tipos de datos",
											"Condicionales y bucles", "Métodos y parámetros")),
							new Modulo("Programación orientada a objetos",
									"Modela problemas reales con clases y objetos.", 120,
									List.of("Clases, objetos y constructores", "Encapsulación y modificadores",
											"Herencia y polimorfismo", "Interfaces y composición")),
							new Modulo("Colecciones y streams",
									"Organiza y transforma datos con la API moderna de Java.", 110,
									List.of("Listas, mapas y conjuntos", "Recorridos con streams",
											"Expresiones lambda", "Ordenar y filtrar datos")),
							new Modulo("Tu primera API con Spring Boot",
									"Convierte tu código en una aplicación web real.", 150,
									List.of("Crear el proyecto con Maven", "Controladores y rutas",
											"Servicios y repositorios", "Probar la API con JUnit"))),
					"Una API de tareas con Spring Boot, validación y pruebas automatizadas."),
			new Curso("python-para-datos", "Python para datos",
					"Automatiza, analiza y visualiza datos con Python",
					"Convierte hojas de cálculo y tareas repetitivas en scripts claros, análisis reproducibles y reportes que puedes compartir.",
					"Intermedio", 10, 4.8, 96, 480, "🐍", "integracion", "Recomendado",
					"Laura Ríos", "Científica de datos",
					"Laura trabaja con datos de producto y negocio todos los días. Su enfoque es práctico: menos teoría abstracta y más análisis que respondan preguntas reales.",
					"Octubre 2026",
					List.of("Python", "Pandas", "Automatización"),
					List.of("Automatizar tareas repetitivas", "Leer y limpiar datos reales",
							"Analizar datos con Pandas", "Crear gráficos y reportes",
							"Organizar proyectos en módulos", "Presentar resultados con claridad"),
					List.of("Conocimientos básicos de programación", "Python 3 instalado (te ayudamos a configurarlo)",
							"Un editor como VS Code"),
					List.of("Analistas que trabajan con hojas de cálculo", "Desarrolladores que quieren entrar en datos",
							"Estudiantes de ciencia de datos"),
					List.of(
							new Modulo("Python práctico", "Entornos, estructuras y archivos.", 100,
									List.of("Entornos y notebooks", "Tipos, listas y diccionarios",
											"Funciones y módulos", "Manejo de archivos")),
							new Modulo("Datos con Pandas", "Limpia, cruza y resume tablas reales.", 140,
									List.of("Series y DataFrames", "Limpieza de datos", "Filtros y agrupaciones",
											"Joins y datos faltantes")),
							new Modulo("Automatización", "Haz que Python trabaje por ti.", 120,
									List.of("Leer Excel y CSV", "Automatizar correos y reportes",
											"Programar tareas", "Buenas prácticas y logs")),
							new Modulo("Visualización y reportes", "Comunica lo que encontraste.", 120,
									List.of("Gráficos con Matplotlib", "Paneles con Seaborn", "Exportar reportes",
											"Presentar resultados"))),
					"Un panel de análisis de ventas que lee datos, los limpia y genera un reporte."),
			new Curso("desarrollo-web-full-stack", "Desarrollo Web Full Stack",
					"Interfaces modernas, APIs y despliegue",
					"Construye interfaces que funcionan, conecta el navegador con una API y publica una aplicación completa en producción.",
					"Avanzado", 12, 5.0, 154, 720, "🌐", "e2e", "Top valorado",
					"Andrés Torres", "Arquitecto frontend",
					"Andrés diseña y construye productos web de punta a punta. Le gusta explicar el porqué de cada decisión: accesibilidad, rendimiento y código que se pueda mantener.",
					"Noviembre 2026",
					List.of("HTML/CSS", "JavaScript", "APIs"),
					List.of("Maquetar interfaces responsive y accesibles", "Programar en el navegador con JavaScript",
							"Consumir y crear APIs", "Diseñar una API REST", "Autenticar usuarios con sesiones",
							"Desplegar una app full stack"),
					List.of("Saber programar en cualquier lenguaje", "Familiaridad con HTML básico",
							"Node.js instalado"),
					List.of("Desarrolladores backend que quieren cubrir el frontend",
							"Programadores que buscan su primer proyecto full stack",
							"Estudiantes con bases de JavaScript"),
					List.of(
							new Modulo("Interfaces que funcionan", "HTML semántico, CSS moderno y responsive.", 130,
									List.of("HTML semántico y accesible", "CSS moderno y responsive",
											"Componentes reutilizables", "Formularios y validación")),
							new Modulo("JavaScript en el navegador", "DOM, eventos y asincronía.", 150,
									List.of("DOM y eventos", "Fetch y asincronía", "Estado y almacenamiento local",
											"Consumir una API REST")),
							new Modulo("Backend y datos", "Endpoints, validación y persistencia.", 160,
									List.of("Diseñar endpoints", "Validación y errores", "Base de datos y consultas",
											"Autenticación con sesiones")),
							new Modulo("Calidad y despliegue", "Pruebas, build y publicación.", 130,
									List.of("Pruebas de integración", "Variables de entorno", "Build de producción",
											"Publicar tu aplicación"))),
					"Una aplicación full stack con catálogo, formulario y panel de administración."),
			new Curso("sql-y-bases-de-datos", "SQL y bases de datos",
					"Modela, consulta y optimiza datos reales",
					"Aprende a diseñar bases de datos relacionales claras y a escribir consultas que respondan preguntas de negocio sin sorpresas.",
					"Intermedio", 6, 4.7, 88, 390, "🗄️", "e2e", "Esencial",
					"Camila Herrera", "Ingeniera de datos",
					"Camila diseña modelos de datos para equipos de producto. Su prioridad es que el esquema cuente la verdad y que las consultas sigan siendo rápidas cuando los datos crecen.",
					"Septiembre 2026",
					List.of("SQL", "Modelado", "Consultas"),
					List.of("Diseñar tablas y relaciones", "Escribir consultas eficientes", "Usar joins y agregaciones",
							"Modelar datos para una app real", "Optimizar consultas con índices",
							"Evitar duplicados e inconsistencias"),
					List.of("Ganas de practicar con datos", "Un gestor SQL como PostgreSQL o MySQL",
							"No hace falta experiencia previa en bases de datos"),
					List.of("Desarrolladores que trabajan con bases de datos", "Analistas que necesitan consultas propias",
							"Estudiantes de ingeniería"),
					List.of(
							new Modulo("Modelado relacional", "Entidades, relaciones y normalización.", 80,
									List.of("Entidades y relaciones", "Claves primarias y foráneas", "Normalización",
											"Diseñar un esquema")),
							new Modulo("Consultas esenciales", "Filtra, ordena y resume información.", 90,
									List.of("SELECT, WHERE y ORDER BY", "Funciones de agregación", "GROUP BY y HAVING",
											"Subconsultas")),
							new Modulo("Relaciones y análisis", "Responde preguntas con varias tablas.", 90,
									List.of("INNER JOIN y LEFT JOIN", "Consultas con varias tablas", "Vistas y CTEs",
											"Preguntas de negocio")),
							new Modulo("Rendimiento y calidad", "Bases de datos que aguantan.", 100,
									List.of("Índices y planes de ejecución", "Transacciones", "Integridad de datos",
											"Migraciones y respaldos"))),
					"El modelo de datos y las consultas de un sistema de ventas."),
			new Curso("testing-automatizado", "Testing automatizado",
					"Protege tu código con pruebas en cada nivel",
					"Escribe pruebas que te den confianza para cambiar código: unitarias, de integración y E2E, integradas en tu build.",
					"Intermedio", 7, 4.9, 112, 510, "🧪", "integracion", "Imprescindible",
					"Miguel Gómez", "Ingeniero de software y formador",
					"Miguel aplica testing en proyectos reales desde hace años. Explica qué probar, qué no y cómo mantener una suite rápida que el equipo quiera ejecutar.",
					"Noviembre 2026",
					List.of("JUnit", "Selenium", "Mockito"),
					List.of("Escribir pruebas unitarias con JUnit", "Aislar dependencias con Mockito",
							"Probar controladores y vistas", "Automatizar el navegador con Selenium",
							"Integrar las pruebas en Maven", "Ejecutar la suite en integración continua"),
					List.of("Saber Java o un lenguaje orientado a objetos", "Maven o Gradle instalado",
							"Un proyecto propio para practicar"),
					List.of("Desarrolladores que quieren escribir código más seguro", "Equipos que empiezan con testing",
							"Estudiantes preparando entrevistas"),
					List.of(
							new Modulo("Fundamentos del testing", "Qué probar y cómo nombrarlo.", 80,
									List.of("Qué probar y qué no", "Anatomía de una prueba", "Assertions y casos límite",
											"Organizar la suite")),
							new Modulo("Pruebas unitarias", "JUnit 5 y Mockito en acción.", 100,
									List.of("JUnit 5", "Mockito y dobles de prueba", "Parámetros y excepciones",
											"Buenas prácticas")),
							new Modulo("Integración y E2E", "Prueba la aplicación completa.", 120,
									List.of("Probar controladores y vistas", "HTTP real con HttpClient",
											"Selenium WebDriver", "Esperas y estabilidad")),
							new Modulo("Automatización continua", "Que las pruebas se ejecuten solas.", 90,
									List.of("Maven y perfiles", "Reportes de pruebas", "GitHub Actions",
											"Cobertura con criterio"))),
					"Una suite completa para el gestor de tareas de CodeLab."),
			new Curso("git-y-github", "Git y GitHub",
					"Versiona, colabora y automatiza tu trabajo",
					"Domina el flujo diario de Git, resuelve conflictos sin miedo y colabora en equipo con Pull Requests y CI.",
					"Principiante", 4, 4.8, 74, 830, "🌿", "unitarias", "Para empezar",
					"Laura Ríos", "Científica de datos",
					"Laura coordina proyectos con equipos distribuidos y usa Git a diario. Enseña el flujo que de verdad se usa en el trabajo, sin comandos innecesarios.",
					"Agosto 2026",
					List.of("Ramas", "Pull Requests", "CI"),
					List.of("Versionar tu código con Git", "Trabajar con ramas y merges",
							"Resolver conflictos sin miedo", "Colaborar con Pull Requests",
							"Revisar código en equipo", "Automatizar con GitHub Actions"),
					List.of("Un ordenador con Git instalado", "Cuenta de GitHub (gratuita)",
							"No se requiere experiencia previa"),
					List.of("Quien empieza a versionar proyectos", "Estudiantes que trabajan en equipo",
							"Profesionales que quieren ordenar su flujo"),
					List.of(
							new Modulo("Primeros pasos", "Configura Git y crea tu historial.", 60,
									List.of("Instalar y configurar Git", "Repositorio local",
											"Commits con mensajes claros", "Ver el historial")),
							new Modulo("Ramas y cambios", "Trabaja sin miedo a romper main.", 60,
									List.of("Crear y cambiar de rama", "Fusiones y conflictos", "Stash y recuperación",
											"Buenas prácticas")),
							new Modulo("GitHub en equipo", "Colabora con un flujo profesional.", 60,
									List.of("Remotos y push/pull", "Pull Requests", "Revisión de código",
											"Issues y proyectos")),
							new Modulo("Automatización", "CI y releases con GitHub Actions.", 60,
									List.of("GitHub Actions", "Pruebas en cada push", "Publicar releases",
											"Flujo de trabajo completo"))),
					"Un repositorio colaborativo con ramas, Pull Request y CI en verde."));

	public List<Curso> listar() {
		return cursos;
	}

	public List<Curso> buscar(String nivel, String texto) {
		String nivelBuscado = (nivel == null) ? "" : nivel.trim();
		String textoBuscado = normalizar((texto == null) ? "" : texto.trim());
		return cursos.stream()
			.filter(curso -> nivelBuscado.isEmpty() || curso.nivel().equalsIgnoreCase(nivelBuscado))
			.filter(curso -> textoBuscado.isEmpty() || normalizar(contenido(curso)).contains(textoBuscado))
			.toList();
	}

	public List<Curso> listarPorNivel(String nivel) {
		return buscar(nivel, null);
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

	public Estadisticas estadisticas() {
		int estudiantes = cursos.stream().mapToInt(Curso::estudiantes).sum();
		int horas = cursos.stream().mapToInt(Curso::horas).sum();
		double rating = cursos.stream().mapToDouble(Curso::rating).average().orElse(0);
		return new Estadisticas(cursos.size(), estudiantes, horas, Math.round(rating * 10.0) / 10.0);
	}

	private String contenido(Curso curso) {
		String modulos = String.join(" ", curso.temario().stream().map(Modulo::titulo).toList());
		return String.join(" ", curso.titulo(), curso.subtitulo(), curso.descripcion(), curso.instructor(),
				curso.nivel(), String.join(" ", curso.temas()), String.join(" ", curso.aprendizajes()),
				String.join(" ", curso.requisitos()), String.join(" ", curso.dirigidoA()), curso.proyecto(), modulos);
	}

	private String normalizar(String valor) {
		String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
		return sinAcentos.toLowerCase(Locale.ROOT);
	}

}
