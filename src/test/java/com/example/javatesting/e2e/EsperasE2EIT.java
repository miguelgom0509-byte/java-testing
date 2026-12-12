package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Semana 11: sincronización con esperas explícitas. Cada prueba espera una
 * condición real de la interfaz en lugar de usar pausas fijas.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EsperasE2EIT extends E2EBase {

	@Test
	void esperaLaConfirmacionDelFormularioDeContacto() {
		try {
			driver.get(url("/contacto"));
			driver.findElement(By.id("nombre")).sendKeys("Ana Esperas");
			driver.findElement(By.id("email")).sendKeys("ana.esperas@example.com");
			driver.findElement(By.id("mensaje")).sendKeys("Quiero información sobre la ruta de Java.");
			click(By.id("btn-enviar"));

			WebElement exito = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-exito")));
			assertTrue(exito.getText().contains("Mensaje enviado correctamente."));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("espera-contacto");
			throw ex;
		}
	}

	@Test
	void esperaElCambioDeEstadoDeUnaTarea() {
		try {
			driver.get(url("/"));

			String titulo = "Tarea con espera " + System.currentTimeMillis();
			WebElement campo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("titulo")));
			campo.sendKeys(titulo);
			click(By.id("btn-crear"));

			By fila = By.xpath("//li[contains(@class,'tarea')][.//span[normalize-space(text())='" + titulo + "']]");
			espera.until(ExpectedConditions.visibilityOfElementLocated(fila));
			click(driver.findElement(fila).findElement(By.className("btn-completar")));

			espera.until(d -> {
				try {
					return d.findElement(fila).getAttribute("class").contains("completada");
				}
				catch (RuntimeException ex) {
					return false;
				}
			});
			assertTrue(driver.findElement(fila).findElement(By.className("estado")).getText()
				.equalsIgnoreCase("Completada"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("espera-tarea");
			throw ex;
		}
	}

	@Test
	void esperaLosResultadosDeLaBusqueda() {
		try {
			driver.get(url("/cursos"));

			WebElement busqueda = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("busqueda-catalogo")));
			busqueda.sendKeys("python");
			click(By.cssSelector(".catalogo-busqueda .btn"));

			espera.until(ExpectedConditions.urlContains("q=python"));
			espera.until(d -> d.findElements(By.className("curso-card")).size() == 1);
			assertTrue(driver.getPageSource().contains("Python para datos"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("espera-busqueda");
			throw ex;
		}
	}

}
