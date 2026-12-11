package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoE2EIT extends E2EBase {

	@Test
	void navegaPorElCatalogoFiltraYAbreUnCurso() {
		try {
			driver.get(url("/"));
			assertTrue(driver.getTitle().contains("CodeLab"));

			click(By.id("nav-cursos"));
			espera.until(ExpectedConditions.urlContains("/cursos"));
			assertEquals("Cursos de programación", driver.findElement(By.tagName("h1")).getText());

			click(By.xpath("//nav[contains(@class,'filtros')]//a[normalize-space()='Principiante']"));
			espera.until(ExpectedConditions.urlContains("nivel=Principiante"));
			assertTrue(driver.getPageSource().contains("Java desde cero"));
			assertTrue(driver.getPageSource().contains("Git y GitHub"));
			assertFalse(driver.getPageSource().contains("Python para datos"));

			click(By.id("curso-java-desde-cero"));
			espera.until(ExpectedConditions.urlContains("/cursos/java-desde-cero"));
			assertEquals("Java desde cero", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Temario"));
			assertTrue(driver.getPageSource().contains("Tu instructor"));
			assertTrue(driver.getPageSource().contains("Requisitos"));
			assertTrue(driver.getPageSource().contains("Lo que vas a construir"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo");
			throw ex;
		}
	}

	@Test
	void buscaCursosPorTextoYCombinaConElNivel() {
		try {
			driver.get(url("/cursos"));

			WebElement busqueda = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("busqueda-catalogo")));
			busqueda.sendKeys("python");
			click(By.cssSelector(".catalogo-busqueda .btn"));

			espera.until(ExpectedConditions.urlContains("q=python"));
			assertEquals(1, driver.findElements(By.className("curso-card")).size());
			assertTrue(driver.getPageSource().contains("Python para datos"));
			assertFalse(driver.getPageSource().contains("Java desde cero"));

			click(By.linkText("Limpiar filtros"));
			espera.until(ExpectedConditions.urlToBe(url("/cursos")));

			click(By.xpath("//nav[contains(@class,'filtros')]//a[normalize-space()='Intermedio']"));
			espera.until(ExpectedConditions.urlContains("nivel=Intermedio"));
			driver.findElement(By.id("busqueda-catalogo")).sendKeys("testing");
			click(By.cssSelector(".catalogo-busqueda .btn"));

			espera.until(ExpectedConditions.urlContains("q=testing"));
			assertEquals(1, driver.findElements(By.className("curso-card")).size());
			assertTrue(driver.getPageSource().contains("Testing automatizado"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo-busqueda");
			throw ex;
		}
	}

	@Test
	void despliegaElTemarioYLosRequisitosDelCurso() {
		try {
			driver.get(url("/cursos/java-desde-cero"));

			WebElement modulo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modulo")));
			assertTrue(modulo.isDisplayed());

			WebElement segundoModulo = driver.findElements(By.cssSelector(".modulo")).get(1);
			WebElement summary = segundoModulo.findElement(By.tagName("summary"));
			click(summary);
			espera.until(d -> segundoModulo.getAttribute("open") != null);
			assertNotNull(segundoModulo.getAttribute("open"));
			assertTrue(segundoModulo.getText().contains("Clases, objetos y constructores"));

			click(By.id("btn-compartir"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("detalle-curso");
			throw ex;
		}
	}

	@Test
	void navegaPorLaRutaYLaPaginaAcerca() {
		try {
			driver.get(url("/"));

			click(By.id("nav-ruta"));
			espera.until(ExpectedConditions.urlContains("/ruta"));
			assertEquals("Tu ruta de aprendizaje", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Bases de programación"));

			click(By.id("nav-acerca"));
			espera.until(ExpectedConditions.urlContains("/acerca"));
			assertEquals("Acerca de CodeLab", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Nuestra misión"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("paginas");
			throw ex;
		}
	}

	@Test
	void enviaElFormularioDeContacto() {
		try {
			driver.get(url("/contacto"));
			assertEquals("Hablemos", driver.findElement(By.tagName("h1")).getText());

			driver.findElement(By.id("nombre")).sendKeys("Ana E2E");
			driver.findElement(By.id("email")).sendKeys("ana.e2e@example.com");
			driver.findElement(By.id("mensaje")).sendKeys("Quiero información sobre el curso de Java.");
			click(By.id("btn-enviar"));

			WebElement exito = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-exito")));
			assertTrue(exito.getText().contains("Mensaje enviado correctamente."));
			assertTrue(driver.getCurrentUrl().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto");
			throw ex;
		}
	}

}
