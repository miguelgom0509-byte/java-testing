package com.example.javatesting.curso;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;

class CursoServiceTest {

	private final CursoService service = new CursoService();

	@Test
	void listaSeisCursos() {
		assertEquals(6, service.listar().size());
	}

	@Test
	void buscaUnCursoPorSuSlug() {
		Curso curso = service.buscarPorSlug("java-desde-cero");

		assertEquals("Java desde cero", curso.titulo());
		assertEquals("Principiante", curso.nivel());
		assertEquals("Miguel Gómez", curso.instructor());
	}

	@Test
	void fallaAlBuscarUnSlugInexistente() {
		assertThrows(CursoNoEncontradoException.class, () -> service.buscarPorSlug("curso-fantasma"));
	}

	@Test
	void filtraPorNivelSinImportarMayusculasNiEspacios() {
		List<Curso> cursos = service.listarPorNivel("  principiante ");

		assertEquals(2, cursos.size());
		assertTrue(cursos.stream().allMatch(curso -> curso.nivel().equals("Principiante")));
	}

	@Test
	void devuelveTodosLosCursosCuandoElNivelEstaVacio() {
		assertEquals(6, service.listarPorNivel(null).size());
		assertEquals(6, service.listarPorNivel("   ").size());
	}

	@Test
	void devuelveUnaListaVaciaParaUnNivelDesconocido() {
		assertTrue(service.listarPorNivel("Experto").isEmpty());
	}

	@Test
	void listaLosNivelesSinRepetir() {
		assertEquals(List.of("Principiante", "Intermedio", "Avanzado"), service.niveles());
	}

	@Test
	void devuelveTresCursosDestacados() {
		List<Curso> destacados = service.destacados();

		assertEquals(3, destacados.size());
		assertEquals("java-desde-cero", destacados.get(0).slug());
	}

	@Test
	void losSlugsSonUnicos() {
		Set<String> slugs = service.listar().stream().map(Curso::slug).collect(Collectors.toSet());

		assertEquals(service.listar().size(), slugs.size());
	}

	@Test
	void todosLosCursosTienenTemasAprendizajesYProyecto() {
		assertTrue(service.listar()
			.stream()
			.allMatch(curso -> !curso.temas().isEmpty() && !curso.aprendizajes().isEmpty()
					&& !curso.requisitos().isEmpty() && !curso.dirigidoA().isEmpty()
					&& !curso.temario().isEmpty() && !curso.proyecto().isBlank()));
	}

	@Test
	void buscaPorTituloSinImportarAcentosNiMayusculas() {
		List<Curso> cursos = service.buscar(null, "PROGRAMACION");

		assertFalse(cursos.isEmpty());
		assertTrue(cursos.stream().anyMatch(curso -> curso.slug().equals("java-desde-cero")));
	}

	@Test
	void buscaPorTecnologiaInstructorYModulo() {
		assertEquals(1, service.buscar(null, "pandas").size());
		assertEquals(2, service.buscar(null, "Miguel Gomez").size());
		assertEquals(1, service.buscar(null, "GitHub Actions").size());
	}

	@Test
	void combinaNivelYTextoDeBusqueda() {
		List<Curso> cursos = service.buscar("Intermedio", "datos");

		assertEquals(2, cursos.size());
		assertTrue(cursos.stream().allMatch(curso -> curso.nivel().equals("Intermedio")));
	}

	@Test
	void calculaLasEstadisticasDelCatalogo() {
		Estadisticas estadisticas = service.estadisticas();

		assertEquals(6, estadisticas.cursos());
		assertEquals(service.listar().stream().mapToInt(Curso::estudiantes).sum(), estadisticas.estudiantes());
		assertEquals(service.listar().stream().mapToInt(Curso::horas).sum(), estadisticas.horas());
		assertTrue(estadisticas.rating() >= 4.7 && estadisticas.rating() <= 5.0);
	}

	@Test
	void elTemarioEsCoherenteConLosModulosYLecciones() {
		assertTrue(service.listar().stream().allMatch(curso -> curso.modulos() == curso.temario().size()
				&& curso.lecciones() == curso.temario().stream().mapToInt(Modulo::totalLecciones).sum()
				&& curso.lecciones() >= curso.modulos()));
	}

}
