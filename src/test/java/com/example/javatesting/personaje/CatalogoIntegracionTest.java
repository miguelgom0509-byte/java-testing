package com.example.javatesting.personaje;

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
	void laPaginaPrincipalMuestraLosPersonajesDestacados() throws Exception {
		String html = obtener("/").body();

		assertTrue(html.contains("Personajes del Universo Marvel"));
		assertTrue(html.contains("id=\"personaje-spider-man\""));
		assertTrue(html.contains("id=\"personaje-iron-man\""));
		assertTrue(html.contains("id=\"personaje-captain-america\""));
		assertTrue(html.contains("Ver catálogo completo"));
		assertTrue(html.contains("Explorar personajes"));
		assertTrue(html.contains("popularidad media"));
	}

	@Test
	void elCatalogoListaTodosLosPersonajes() throws Exception {
		HttpResponse<String> respuesta = obtener("/personajes");
		String html = respuesta.body();

		assertEquals(200, respuesta.statusCode());
		assertEquals(18, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Spider-Man"));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Capitán América"));
		assertTrue(html.contains("Thor"));
		assertTrue(html.contains("Hulk"));
		assertTrue(html.contains("Viuda Negra"));
		assertTrue(html.contains("personajes encontrados"));
		assertTrue(html.contains("id=\"busqueda-catalogo\""));
	}

	@Test
	void filtraLosPersonajesPorUniverso() throws Exception {
		String html = obtener("/personajes?universo=" + codificar("Marvel 616")).body();

		assertEquals(8, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Spider-Man"));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Capitán América"));
		assertFalse(html.contains("Gamora"));
		assertTrue(html.contains("Universo: Marvel 616"));
		assertTrue(html.contains("Limpiar filtros"));
	}

	@Test
	void buscaPersonajesPorTextoEnNombreAliasOPoder() throws Exception {
		String htmlSpider = obtener("/personajes?q=spider").body();
		// "spider" coincide con Spider-Man, Venom y otro personaje
		assertEquals(3, contar(htmlSpider, "class=\"curso-card\""));
		assertTrue(htmlSpider.contains("Spider-Man"));
		assertTrue(htmlSpider.contains("Búsqueda: “spider”"));

		String htmlVengadores = obtener("/personajes?q=vengadores").body();
		assertEquals(18, contar(htmlVengadores, "class=\"curso-card\""));
		assertTrue(htmlVengadores.contains("Spider-Man"));
		assertTrue(htmlVengadores.contains("Iron Man"));
	}

	@Test
	void combinaLaBusquedaConElFiltroDeUniverso() throws Exception {
		String html = obtener("/personajes?universo=" + codificar("Marvel 616") + "&q=stark").body();

		assertEquals(1, contar(html, "class=\"curso-card\""));
		assertTrue(html.contains("Iron Man"));
		assertTrue(html.contains("Universo: Marvel 616"));
		assertTrue(html.contains("Búsqueda: “stark”"));
	}

	@Test
	void muestraUnMensajeCuandoNoHayPersonajesParaElUniverso() throws Exception {
		String html = obtener("/personajes?universo=Experto").body();

		assertTrue(html.contains("No hay personajes para este universo."));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void muestraUnMensajeCuandoLaBusquedaNoTieneResultados() throws Exception {
		String html = obtener("/personajes?q=no-existe").body();

		assertTrue(html.contains("No encontramos ese personaje"));
		assertTrue(html.contains("No hay resultados para"));
		assertTrue(html.contains("id=\"sin-resultados\""));
	}

	@Test
	void elDetalleMuestraArcosPoderesEquiposYAliados() throws Exception {
		String html = obtener("/personajes/spider-man").body();

		assertTrue(html.contains("Peter Parker / Spider-Man"));
		assertTrue(html.contains("Poderes principales"));
		assertTrue(html.contains("Habilidades destacadas"));
		assertTrue(html.contains("Equipos principales"));
		assertTrue(html.contains("Aliados y conexiones"));
		assertTrue(html.contains("Arcos argumentales principales"));
		assertTrue(html.contains("Stan Lee, Steve Ditko"));
		assertTrue(html.contains("Sentido arácnido"));
		assertTrue(html.contains("Acróbata experto"));
		assertTrue(html.contains("Vengadores"));
		assertTrue(html.contains("El origen"));
		assertTrue(html.contains("Kraven la caza"));
		assertTrue(html.contains("id=\"btn-compartir\""));
		assertTrue(html.contains("id=\"titulo-relacionados\""));
		assertTrue(html.contains("id=\"personaje-iron-man\""));
	}

	@Test
	void unPersonajeInexistenteDevuelve404() throws Exception {
		HttpResponse<String> respuesta = obtener("/personajes/personaje-fantasma");

		assertEquals(404, respuesta.statusCode());
		assertTrue(respuesta.body().contains("Personaje no encontrado"));
	}

	@Test
	void losUniversosMuestraLasContinuidadesPrincipales() throws Exception {
		String html = obtener("/ruta").body();

		assertTrue(html.contains("Universos y sagas épicas"));
		assertTrue(html.contains("Marvel 616"));
		assertTrue(html.contains("Cósmico"));
		assertTrue(html.contains("Mutante"));
		assertTrue(html.contains("Tecnológico y Místico"));
		assertTrue(html.contains("What If..."));
		assertTrue(html.contains("Eventos crossover"));
	}

	@Test
	void laPaginaAcercaMuestraLaMisionElStackYLosPatrones() throws Exception {
		String html = obtener("/acerca").body();

		assertTrue(html.contains("Acerca de Marvel Catalog"));
		assertTrue(html.contains("El dominio perfecto para aprender testing"));
		assertTrue(html.contains("Tres pilares"));
		assertTrue(html.contains("Stack técnico"));
		assertTrue(html.contains("Patrones de arquitectura"));
		assertTrue(html.contains("Aggregate Root"));
		assertTrue(html.contains("Page Object Model"));
	}

	@Test
	void laNavegacionIncluyeTodasLasSecciones() throws Exception {
		String html = obtener("/").body();

		assertTrue(html.contains("id=\"nav-personajes\""));
		assertTrue(html.contains("id=\"nav-ruta\""));
		assertTrue(html.contains("id=\"nav-proyecto\""));
		assertTrue(html.contains("id=\"nav-contacto\""));
		assertTrue(html.contains("id=\"nav-acerca\""));
	}

	@Test
	void lasPaginasIncluyenMetadatosYRecursosCompartidos() throws Exception {
		String html = obtener("/personajes/spider-man").body();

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

	private String codificar(String valor) {
		try {
			return java.net.URLEncoder.encode(valor, java.nio.charset.StandardCharsets.UTF_8);
		} catch (Exception e) {
			return valor;
		}
	}

	private long contar(String texto, String buscado) {
		return (texto.length() - texto.replace(buscado, "").length()) / buscado.length();
	}

}
