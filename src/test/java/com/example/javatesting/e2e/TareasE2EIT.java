package com.example.javatesting.e2e;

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
import org.openqa.selenium.StaleElementReferenceException;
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
class TareasE2EIT {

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
	void flujoCompletoCrearCompletarYEliminar() {
		try {
			driver.get("http://localhost:" + puerto + "/");
			assertTrue(driver.getTitle().contains("CodeLab"));

			String titulo = "Tarea E2E " + System.currentTimeMillis();
			WebElement campo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("titulo")));
			campo.sendKeys(titulo);
			driver.findElement(By.id("btn-crear")).click();

			By fila = By.xpath("//li[contains(@class,'tarea')][.//span[normalize-space(text())='" + titulo + "']]");
			WebElement tarea = espera.until(ExpectedConditions.visibilityOfElementLocated(fila));
			assertTrue(tarea.findElement(By.className("estado")).getText().equalsIgnoreCase("Pendiente"));

			tarea.findElement(By.className("btn-completar")).click();
			espera.until(d -> {
				try {
					return d.findElement(fila).getAttribute("class").contains("completada");
				}
				catch (StaleElementReferenceException ex) {
					return false;
				}
			});
			assertTrue(driver.findElement(fila)
				.findElement(By.className("estado"))
				.getText()
				.equalsIgnoreCase("Completada"));

			driver.findElement(fila).findElement(By.className("btn-eliminar")).click();
			espera.until(ExpectedConditions.invisibilityOfElementLocated(fila));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico();
			throw ex;
		}
	}

	@Test
	void muestraUnErrorAlCrearUnaTareaSinTitulo() {
		try {
			driver.get("http://localhost:" + puerto + "/");
			driver.findElement(By.id("btn-crear")).click();

			WebElement error = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje-error")));
			assertTrue(error.getText().contains("El título es obligatorio"));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico();
			throw ex;
		}
	}

	private void guardarDiagnostico() {
		try {
			Path carpeta = Path.of("target", "e2e-debug");
			Files.createDirectories(carpeta);
			if (driver != null) {
				Files.writeString(carpeta.resolve("page.html"), driver.getPageSource());
				Files.write(carpeta.resolve("screenshot.png"),
						((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
			}
		}
		catch (IOException ignored) {
			// El diagnóstico no debe ocultar el error original.
		}
	}

}
