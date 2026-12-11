package com.example.javatesting.curso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoIntegracionTest {

	@LocalServerPort
	private int puerto;

	private final HttpClient cliente = HttpClient.newHttpClient();

	@Test
	void laPaginaPrincipalMuestraLosCursosDestacados() throws Exception {
		String html = obtener("/").body();

		assertTrue(html.contains("Cursos de programación"));
		assertTrue(html.contains("id=\"curso-java-desde-cero\""));
		assertTrue(html.contains("id=\"curso-python-para-datos\""));
		assertTrue(html.contains("id=\"curso-desarrollo-web-full-stack\""));
		assertTrue(html.contains("Ver catálogo completo"));
		assertTrue(html.contains("Explorar cursos"));
		assertTrue(html.contains("valoración media"));
	}

	@Test
	void elCatalogoListaTodosLosCursos() throws Exception {
		HttpResponse<String> respuesta = obtener("/cursos");
		String html = respuesta.body();

		assertEquals(200, respuesta.statusCode());
		assertEquals(6, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Java desde cero"));
		assertTrue(html.contains("Python para datos"));
		assertTrue(html.contains("Desarrollo Web Full Stack"));
		assertTrue(html.contains("SQL y bases de datos"));
		assertTrue(html.contains("Testing automatizado"));
		assertTrue(html.contains("Git y GitHub"));
		assertTrue(html.contains("cursos encontrados"));
		assertTrue(html.contains("id=\"busqueda-catalogo\""));
	}

	@Test
	void filtraLosCursosPorNivel() throws Exception {
		String html = obtener("/cursos?nivel=Principiante").body();

		assertEquals(2, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Java desde cero"));
		assertTrue(html.contains("Git y GitHub"));
		assertFalse(html.contains("Python para datos"));
		assertTrue(html.contains("Nivel: Principiante"));
		assertTrue(html.contains("Limpiar filtros"));
	}

	@Test
	void buscaCursosPorTextoEnTituloTecnologiaOInstructor() throws Exception {
		String htmlPython = obtener("/cursos?q=python").body();
		assertEquals(1, contar(htmlPython, "class=\"curso-card\""));
		assertTrue(htmlPython.contains("Python para datos"));
		assertTrue(htmlPython.contains("Búsqueda: “python”"));

		String htmlInstructor = obtener("/cursos?q=Miguel%20G%C3%B3mez").body();
		assertEquals(2, contar(htmlInstructor, "class=\"curso-card\""));
		assertTrue(htmlInstructor.contains("Java desde cero"));
		assertTrue(htmlInstructor.contains("Testing automatizado"));
	}

	@Test
	void combinaLaBusquedaConElFiltroDeNivel() throws Exception {
		String html = obtener("/cursos?nivel=Intermedio&q=testing").body();

		assertEquals(1, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Testing automatizado"));
		assertTrue(html.contains("Nivel: Intermedio"));
		assertTrue(html.contains("Búsqueda: “testing”"));
	}

	@Test
	void muestraUnMensajeCuandoNoHayCursosParaElNivel() throws Exception {
		String html = obtener("/cursos?nivel=Experto").body();

		assertTrue(html.contains("No hay cursos para este nivel."));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void muestraUnMensajeCuandoLaBusquedaNoTieneResultados() throws Exception {
		String html = obtener("/cursos?q=no-existe").body();

		assertTrue(html.contains("No encontramos ese curso"));
		assertTrue(html.contains("No hay resultados para"));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void elDetalleMuestraTemarioInstructorYProyecto() throws Exception {
		String html = obtener("/cursos/java-desde-cero").body();

		assertTrue(html.contains("Java desde cero"));
		assertTrue(html.contains("Lo que aprenderás"));
		assertTrue(html.contains("Este curso incluye"));
		assertTrue(html.contains("Temario"));
		assertTrue(html.contains("Tu instructor"));
		assertTrue(html.contains("Miguel Gómez"));
		assertTrue(html.contains("Dominar clases, objetos y herencia"));
		assertTrue(html.contains("POO"));
		assertTrue(html.contains("Tu primer programa en Java"));
		assertTrue(html.contains("Requisitos"));
		assertTrue(html.contains("Dirigido a"));
		assertTrue(html.contains("Lo que vas a construir"));
		assertTrue(html.contains("Una API de tareas con Spring Boot"));
		assertTrue(html.contains("id=\"btn-compartir\""));
		assertTrue(html.contains("También te puede interesar"));
		assertTrue(html.contains("id=\"curso-python-para-datos\""));
	}

	@Test
	void unCursoInexistenteDevuelve404() throws Exception {
		HttpResponse<String> respuesta = obtener("/cursos/curso-fantasma");

		assertEquals(404, respuesta.statusCode());
		assertTrue(respuesta.body().contains("Página no encontrada"));
	}

	@Test
	void laRutaMuestraLasTresFasesYLosResultados() throws Exception {
		String html = obtener("/ruta").body();

		assertTrue(html.contains("Tu ruta de aprendizaje"));
		assertTrue(html.contains("Bases de programación"));
		assertTrue(html.contains("Elige tu camino"));
		assertTrue(html.contains("Construye y publica"));
		assertTrue(html.contains("Qué vas a poder demostrar"));
	}

	@Test
	void laPaginaAcercaMuestraLaMisionLaHistoriaYLaTecnologia() throws Exception {
		String html = obtener("/acerca").body();

		assertTrue(html.contains("Acerca de CodeLab"));
		assertTrue(html.contains("Nuestra misión"));
		assertTrue(html.contains("Tres principios"));
		assertTrue(html.contains("Un método, tres momentos"));
		assertTrue(html.contains("Java 21"));
	}

	@Test
	void laNavegacionIncluyeTodasLasSecciones() throws Exception {
		String html = obtener("/").body();

		assertTrue(html.contains("id=\"nav-cursos\""));
		assertTrue(html.contains("id=\"nav-ruta\""));
		assertTrue(html.contains("id=\"nav-proyecto\""));
		assertTrue(html.contains("id=\"nav-contacto\""));
		assertTrue(html.contains("id=\"nav-acerca\""));
	}

	@Test
	void lasPaginasIncluyenMetadatosYRecursosCompartidos() throws Exception {
		String html = obtener("/cursos/java-desde-cero").body();

		assertTrue(html.contains("name=\"description\""));
		assertTrue(html.contains("property=\"og:title\""));
		assertTrue(html.contains("href=\"/favicon.svg\""));
		assertTrue(html.contains("src=\"/js/app.js\""));
	}

	private HttpResponse<String> obtener(String ruta) throws Exception {
		HttpRequest peticion = HttpRequest.newBuilder(URI.create("http://localhost:" + puerto + ruta))
			.header("Accept", "text/html")
			.GET()
			.build();
		return cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
	}

	private long contar(String texto, String buscado) {
		return (texto.length() - texto.replace(buscado, "").length()) / buscado.length();
	}

}
