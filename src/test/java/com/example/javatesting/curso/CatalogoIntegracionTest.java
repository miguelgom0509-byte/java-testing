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
		assertTrue(html.contains("6 curso(s) encontrados"));
	}

	@Test
	void filtraLosCursosPorNivel() throws Exception {
		String html = obtener("/cursos?nivel=Principiante").body();

		assertEquals(2, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Java desde cero"));
		assertTrue(html.contains("Git y GitHub"));
		assertFalse(html.contains("Python para datos"));
		assertTrue(html.contains("filtro activo"));
	}

	@Test
	void muestraUnMensajeCuandoNoHayCursosParaElNivel() throws Exception {
		String html = obtener("/cursos?nivel=Experto").body();

		assertTrue(html.contains("No hay cursos para este nivel."));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void elDetalleMuestraTemarioEInstructor() throws Exception {
		String html = obtener("/cursos/java-desde-cero").body();

		assertTrue(html.contains("Java desde cero"));
		assertTrue(html.contains("Lo que aprenderás"));
		assertTrue(html.contains("Temario"));
		assertTrue(html.contains("Tu instructor"));
		assertTrue(html.contains("Miguel Gómez"));
		assertTrue(html.contains("Dominar clases, objetos y herencia"));
		assertTrue(html.contains("POO"));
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
	void laRutaMuestraLasTresFases() throws Exception {
		String html = obtener("/ruta").body();

		assertTrue(html.contains("Tu ruta de aprendizaje"));
		assertTrue(html.contains("Bases de programación"));
		assertTrue(html.contains("Elige tu camino"));
		assertTrue(html.contains("Construye y publica"));
	}

	@Test
	void laPaginaAcercaMuestraLaMisionYLaTecnologia() throws Exception {
		String html = obtener("/acerca").body();

		assertTrue(html.contains("Acerca de CodeLab"));
		assertTrue(html.contains("Nuestra misión"));
		assertTrue(html.contains("Tres principios"));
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
