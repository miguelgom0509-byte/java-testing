package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Semana 12: errores controlados y diagnóstico. Las pruebas validan los
 * mensajes de la aplicación y, si algo falla, E2EBase guarda HTML y captura.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ErroresE2EIT extends E2EBase {

	@Test
	void muestraLosErroresDelFormularioDeContacto() {
		try {
			driver.get(url("/contacto"));

			driver.findElement(By.id("nombre")).sendKeys("Ana");
			driver.findElement(By.id("email")).sendKeys("ana@example.com");
			driver.findElement(By.id("mensaje")).sendKeys("Corto");
			click(By.id("btn-enviar"));

			WebElement error = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-error")));
			assertTrue(error.getText().contains("El mensaje debe tener al menos 10 caracteres."));
			assertTrue(driver.getCurrentUrl().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("errores-contacto");
			throw ex;
		}
	}

	@Test
	void muestraUnaPagina404Amigable() {
		try {
			driver.get(url("/cursos/curso-que-no-existe"));

			assertEquals("Página no encontrada", driver.findElement(By.tagName("h1")).getText());
			assertEquals("404", driver.findElement(By.className("error-codigo")).getText());
			assertTrue(driver.getPageSource().contains("Volver al inicio"));
			assertTrue(driver.getPageSource().contains("Ruta de aprendizaje"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("errores-404");
			throw ex;
		}
	}

	@Test
	void muestraUnErrorAlCrearUnaTareaSinTitulo() {
		try {
			driver.get(url("/"));
			click(By.id("btn-crear"));

			WebElement error = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-error")));
			assertTrue(error.getText().contains("El título es obligatorio"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("errores-tarea");
			throw ex;
		}
	}

}
