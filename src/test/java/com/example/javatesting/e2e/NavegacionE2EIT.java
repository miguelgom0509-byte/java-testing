package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NavegacionE2EIT extends E2EBase {

	@Test
	void validaElFormularioDeContactoMostrandoErrores() {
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
			guardarDiagnostico("contacto-errores");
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
			guardarDiagnostico("pagina-404");
			throw ex;
		}
	}

	@Test
	void elPieDePaginaNavegaAlCatalogoYAlContacto() {
		try {
			driver.get(url("/"));

			WebElement pieInicio = driver.findElement(By.tagName("footer"));
			click(pieInicio.findElement(By.linkText("Todos los cursos")));
			espera.until(ExpectedConditions.urlContains("/cursos"));
			assertEquals("Cursos de programación", driver.findElement(By.tagName("h1")).getText());

			WebElement pieCatalogo = driver.findElement(By.tagName("footer"));
			click(pieCatalogo.findElement(By.linkText("Contacto")));
			espera.until(ExpectedConditions.urlContains("/contacto"));
			assertEquals("Hablemos", driver.findElement(By.tagName("h1")).getText());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("pie-pagina");
			throw ex;
		}
	}

	@Test
	void abreElMenuDeNavegacionEnPantallasPequenas() {
		try {
			driver.get(url("/"));
			driver.manage().window().setSize(new Dimension(900, 800));

			WebElement boton = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-menu")));
			click(boton);

			espera.until(ExpectedConditions.attributeContains(By.id("nav-principal"), "class", "nav-abierta"));
			assertEquals("true", boton.getAttribute("aria-expanded"));

			click(By.id("nav-ruta"));
			espera.until(ExpectedConditions.urlContains("/ruta"));
			assertEquals("Tu ruta de aprendizaje", driver.findElement(By.tagName("h1")).getText());
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("menu-movil");
			throw ex;
		}
	}

	@Test
	void marcaLaSeccionActivaEnLaNavegacion() {
		try {
			driver.get(url("/cursos"));
			assertTrue(driver.findElement(By.id("nav-cursos")).getAttribute("class").contains("activo"));

			driver.get(url("/ruta"));
			assertTrue(driver.findElement(By.id("nav-ruta")).getAttribute("class").contains("activo"));

			driver.get(url("/acerca"));
			assertTrue(driver.findElement(By.id("nav-acerca")).getAttribute("class").contains("activo"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("nav-activa");
			throw ex;
		}
	}

}
