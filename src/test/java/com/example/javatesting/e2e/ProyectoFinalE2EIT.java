package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.javatesting.e2e.pages.CatalogoPage;
import com.example.javatesting.e2e.pages.ContactoPage;
import com.example.javatesting.e2e.pages.CursoDetallePage;
import com.example.javatesting.e2e.pages.InicioPage;
import com.example.javatesting.e2e.pages.TareasPage;

/**
 * Prueba de aceptación del proyecto final: un estudiante busca un curso, lo
 * consulta, envía una solicitud y usa el gestor de tareas.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProyectoFinalE2EIT extends E2EBase {

	@Test
	void recorridoCompletoDeUnEstudiante() {
		try {
			InicioPage inicio = new InicioPage(driver, baseUrl()).abrir();
			assertTrue(inicio.tituloDocumento().contains("CodeLab"));

			CatalogoPage catalogo = inicio.buscar("python");
			assertEquals("Cursos de programación", catalogo.titulo());
			assertEquals(1, catalogo.cantidadCursos());
			assertTrue(catalogo.contieneCurso("Python para datos"));

			CursoDetallePage detalle = catalogo.abrirCurso("python-para-datos");
			assertEquals("Python para datos", detalle.titulo());
			detalle.abrirModulo(1);
			assertTrue(detalle.moduloAbierto(1));
			assertTrue(detalle.contenidoModulo(1).contains("Datos con Pandas"));

			ContactoPage contacto = new ContactoPage(driver, baseUrl()).abrir();
			contacto.completar("Estudiante Final", "final@example.com",
					"Quiero empezar la ruta de Python.").enviar();
			assertTrue(contacto.mensajeExito().contains("Mensaje enviado correctamente."));

			TareasPage tareas = new TareasPage(driver, baseUrl()).abrir();
			String titulo = "Proyecto final " + System.currentTimeMillis();
			tareas.crear(titulo);
			assertTrue(tareas.existe(titulo));

			tareas.completar(titulo);
			assertTrue(tareas.estado(titulo).equalsIgnoreCase("Completada"));

			tareas.eliminar(titulo);
			assertTrue(tareas.listaVacia());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("proyecto-final");
			throw ex;
		}
	}

}
