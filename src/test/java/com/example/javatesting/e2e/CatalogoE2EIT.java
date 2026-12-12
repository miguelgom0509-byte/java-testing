package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.AcercaPage;
import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.CursoDetallePage;
import com.example.javatesting.e2e.pages.InicioPage;
import com.example.javatesting.e2e.pages.RutaPage;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoE2EIT extends E2EBase {

	@Test
	void navegaPorElCatalogoFiltraYAbreUnCurso() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();
			assertTrue(inicio.tituloDocumento().contains("CodeLab"));

			CatalogoPage catalogo = inicio.irACursos();
			assertEquals("Cursos de programación", catalogo.titulo());

			catalogo.filtrarPorNivel("Principiante");
			assertTrue(catalogo.contieneCurso("Java desde cero"));
			assertTrue(catalogo.contieneCurso("Git y GitHub"));
			assertFalse(catalogo.contieneCurso("Python para datos"));

			CursoDetallePage detalle = catalogo.abrirCurso("java-desde-cero");
			assertEquals("Java desde cero", detalle.titulo());
			assertTrue(detalle.fuente().contains("Temario"));
			assertTrue(detalle.fuente().contains("Tu instructor"));
			assertTrue(detalle.fuente().contains("Requisitos"));
			assertTrue(detalle.fuente().contains("Lo que vas a construir"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo");
			throw ex;
		}
	}

	@Test
	void buscaCursosPorTextoYCombinaConElNivel() {
		try {
			CatalogoPage catalogo = new CatalogoPage(driver, baseUrl()).abrir();

			catalogo.buscar("python");
			assertEquals(1, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("Python para datos"));
			assertFalse(catalogo.contieneCurso("Java desde cero"));

			catalogo.limpiarFiltros();
			catalogo.filtrarPorNivel("Intermedio");
			catalogo.buscar("testing");
			assertEquals(1, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("Testing automatizado"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo-busqueda");
			throw ex;
		}
	}

	@Test
	void despliegaElTemarioYLosRequisitosDelCurso() {
		try {
			CursoDetallePage detalle = new CursoDetallePage(driver, baseUrl()).abrir("java-desde-cero");

			assertTrue(detalle.cantidadModulos() > 1);
			assertFalse(detalle.moduloAbierto(1));

			detalle.abrirModulo(1);
			assertTrue(detalle.moduloAbierto(1));
			assertTrue(detalle.contenidoModulo(1).contains("Clases, objetos y constructores"));

			detalle.compartir();
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("detalle-curso");
			throw ex;
		}
	}

	@Test
	void navegaPorLaRutaYLaPaginaAcerca() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();

			RutaPage ruta = inicio.irARuta();
			assertEquals("Tu ruta de aprendizaje", ruta.titulo());
			assertTrue(ruta.fuente().contains("Bases de programación"));

			AcercaPage acerca = new InicioPage(driver, baseUrl()).abrir().irAAcerca();
			assertEquals("Acerca de CodeLab", acerca.titulo());
			assertTrue(acerca.fuente().contains("Nuestra misión"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("paginas");
			throw ex;
		}
	}

	@Test
	void enviaElFormularioDeContacto() {
		try {
			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			assertEquals("Hablemos", contacto.titulo());

			contacto.completar("Ana E2E", "ana.e2e@example.com",
					"Quiero información sobre el curso de Java.").enviar();

			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));
			assertTrue(contacto.urlActual().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto");
			throw ex;
		}
	}

}
