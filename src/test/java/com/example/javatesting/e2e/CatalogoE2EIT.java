package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CatalogoE2EIT {

	@LocalServerPort
	private int puerto;

	private WebDriver driver;

	private WebDriverWait espera;

	@BeforeEach
	void abrirChrome() {
		ChromeOptions opciones = new ChromeOptions();
		opciones.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage",
				"--window-size=1280,900");
		driver = new ChromeDriver(opciones);
		espera = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	@AfterEach
	void cerrarChrome() {
		if (driver != null) {
			driver.quit();
		}
	}

	@Test
	void navegaPorElCatalogoFiltraYAbreUnCurso() {
		try {
			driver.get(url("/"));
			assertTrue(driver.getTitle().contains("CodeLab"));

			driver.findElement(By.id("nav-cursos")).click();
			espera.until(ExpectedConditions.urlContains("/cursos"));
			assertEquals("Cursos de programación", driver.findElement(By.tagName("h1")).getText());

			driver.findElement(By.linkText("Principiante")).click();
			espera.until(ExpectedConditions.urlContains("nivel=Principiante"));
			assertTrue(driver.getPageSource().contains("Java desde cero"));
			assertTrue(driver.getPageSource().contains("Git y GitHub"));
			assertFalse(driver.getPageSource().contains("Python para datos"));

			driver.findElement(By.id("curso-java-desde-cero")).click();
			espera.until(ExpectedConditions.urlContains("/cursos/java-desde-cero"));
			assertEquals("Java desde cero", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Temario"));
			assertTrue(driver.getPageSource().contains("Tu instructor"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("catalogo");
			throw ex;
		}
	}

	@Test
	void navegaPorLaRutaYLaPaginaAcerca() {
		try {
			driver.get(url("/"));

			driver.findElement(By.id("nav-ruta")).click();
			espera.until(ExpectedConditions.urlContains("/ruta"));
			assertEquals("Tu ruta de aprendizaje", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Bases de programación"));

			driver.findElement(By.id("nav-acerca")).click();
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
			driver.findElement(By.id("btn-enviar")).click();

			WebElement exito = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-exito")));
			assertTrue(exito.getText().contains("Mensaje enviado correctamente."));
			assertTrue(driver.getCurrentUrl().endsWith("/contacto"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("contacto");
			throw ex;
		}
	}

	private String url(String ruta) {
		return "http://localhost:" + puerto + ruta;
	}

	private void guardarDiagnostico(String nombre) {
		try {
			Path carpeta = Path.of("target", "e2e-debug");
			Files.createDirectories(carpeta);
			if (driver != null) {
				Files.writeString(carpeta.resolve(nombre + ".html"), driver.getPageSource());
				Files.write(carpeta.resolve(nombre + ".png"),
						((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
			}
		}
		catch (IOException ignored) {
			// El diagnóstico no debe ocultar el error original.
		}
	}

}
