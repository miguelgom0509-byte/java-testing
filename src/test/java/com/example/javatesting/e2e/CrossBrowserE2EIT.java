package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.stream.Stream;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

/**
 * Pruebas E2E que se ejecutan con Chrome, Edge y Firefox. Cada navegador usa su
 * driver de la carpeta {@code driver/} y se omite si no está instalado.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CrossBrowserE2EIT {

	@LocalServerPort
	private int puerto;

	@ParameterizedTest(name = "{0}")
	@MethodSource("navegadores")
	void navegaPorElCatalogoYAbraUnCurso(String navegador) {
		Assumptions.assumeTrue(DriverFactory.disponible(navegador), navegador + " no está instalado");
		WebDriver driver = DriverFactory.crear(navegador);
		try {
			WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(20));
			driver.get(url("/"));
			assertTrue(driver.getTitle().contains("CodeLab"));

			click(driver, driver.findElement(By.id("nav-cursos")));
			espera.until(ExpectedConditions.urlContains("/cursos"));
			assertEquals("Cursos de programación", driver.findElement(By.tagName("h1")).getText());

			click(driver, driver.findElement(By.id("curso-java-desde-cero")));
			espera.until(ExpectedConditions.urlContains("/cursos/java-desde-cero"));
			assertEquals("Java desde cero", driver.findElement(By.tagName("h1")).getText());
			assertTrue(driver.getPageSource().contains("Temario"));
		}
		finally {
			driver.quit();
		}
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("navegadores")
	void enviaElFormularioDeContacto(String navegador) {
		Assumptions.assumeTrue(DriverFactory.disponible(navegador), navegador + " no está instalado");
		WebDriver driver = DriverFactory.crear(navegador);
		try {
			WebDriverWait espera = new WebDriverWait(driver, Duration.ofSeconds(20));
			driver.get(url("/contacto"));
			assertEquals("Hablemos", driver.findElement(By.tagName("h1")).getText());

			driver.findElement(By.id("nombre")).sendKeys("Prueba " + navegador);
			driver.findElement(By.id("email")).sendKeys(navegador + ".e2e@example.com");
			driver.findElement(By.id("mensaje")).sendKeys("Mensaje de prueba desde " + navegador + ".");
			click(driver, driver.findElement(By.id("btn-enviar")));

			WebElement exito = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-exito")));
			assertTrue(exito.getText().contains("Mensaje enviado correctamente."));
		}
		finally {
			driver.quit();
		}
	}

	static Stream<String> navegadores() {
		return DriverFactory.NAVEGADORES.stream();
	}

	private static void click(WebDriver driver, WebElement elemento) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", elemento);
	}

	private String url(String ruta) {
		return "http://localhost:" + puerto + ruta;
	}

}
