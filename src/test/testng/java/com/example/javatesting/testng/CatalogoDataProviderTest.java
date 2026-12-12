package com.example.javatesting.testng;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.example.javatesting.curso.Curso;
import com.example.javatesting.curso.CursoService;

/**
 * Demostración de TestNG con DataProvider: el mismo caso se ejecuta con varios
 * conjuntos de datos sin duplicar el código de la prueba.
 */
public class CatalogoDataProviderTest {

	private CursoService servicio;

	@BeforeClass
	public void prepararServicio() {
		servicio = new CursoService();
	}

	@DataProvider(name = "cursos")
	public Object[][] cursos() {
		return new Object[][] {
				{ "java-desde-cero", "Java desde cero", "Principiante" },
				{ "python-para-datos", "Python para datos", "Intermedio" },
				{ "desarrollo-web-full-stack", "Desarrollo Web Full Stack", "Avanzado" },
				{ "sql-y-bases-de-datos", "SQL y bases de datos", "Intermedio" },
				{ "testing-automatizado", "Testing automatizado", "Intermedio" },
				{ "git-y-github", "Git y GitHub", "Principiante" } };
	}

	@Test(dataProvider = "cursos", description = "Cada curso se recupera por su slug")
	public void recuperaCadaCurso(String slug, String titulo, String nivel) {
		Curso curso = servicio.buscarPorSlug(slug);
		assertEquals(curso.titulo(), titulo);
		assertEquals(curso.nivel(), nivel);
		assertFalse(curso.temario().isEmpty());
	}

	@DataProvider(name = "busquedas")
	public Object[][] busquedas() {
		return new Object[][] {
				{ "java", null, 3 },
				{ "python", null, 1 },
				{ "datos", null, 3 },
				{ "testing", "Intermedio", 1 },
				{ "testing", "Principiante", 0 },
				{ "noexiste", null, 0 } };
	}

	@Test(dataProvider = "busquedas", description = "La búsqueda combina texto y nivel")
	public void buscaPorTextoYNivel(String texto, String nivel, int esperados) {
		List<Curso> resultados = servicio.buscar(nivel, texto);
		assertEquals(resultados.size(), esperados);
	}

	@Test(description = "Las estadísticas resumen el catálogo")
	public void calculaEstadisticas() {
		var estadisticas = servicio.estadisticas();
		assertEquals(estadisticas.cursos(), 6);
		assertTrue(estadisticas.estudiantes() > 0);
		assertTrue(estadisticas.horas() > 0);
		assertTrue(estadisticas.rating() >= 4.0);
	}

}
