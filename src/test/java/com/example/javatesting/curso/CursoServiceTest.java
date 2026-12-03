package com.example.javatesting.curso;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
	void todosLosCursosTienenTemasYAprendizajes() {
		assertTrue(service.listar()
			.stream()
			.allMatch(curso -> !curso.temas().isEmpty() && !curso.aprendizajes().isEmpty()));
	}

}
