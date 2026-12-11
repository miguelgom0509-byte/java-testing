package com.example.javatesting.e2e;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TareasE2EIT extends E2EBase {

	@Test
	void flujoCompletoCrearCompletarYEliminar() {
		try {
			driver.get(url("/"));
			assertTrue(driver.getTitle().contains("CodeLab"));

			String titulo = "Tarea E2E " + System.currentTimeMillis();
			WebElement campo = espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("titulo")));
			campo.sendKeys(titulo);
			click(By.id("btn-crear"));

			By fila = By.xpath("//li[contains(@class,'tarea')][.//span[normalize-space(text())='" + titulo + "']]");
			WebElement tarea = espera.until(ExpectedConditions.visibilityOfElementLocated(fila));
			assertTrue(tarea.findElement(By.className("estado")).getText().equalsIgnoreCase("Pendiente"));

			click(tarea.findElement(By.className("btn-completar")));
			espera.until(d -> {
				try {
					return d.findElement(fila).getAttribute("class").contains("completada");
				}
				catch (Exception ex) {
					return false;
				}
			});
			assertTrue(driver.findElement(fila)
				.findElement(By.className("estado"))
				.getText()
				.equalsIgnoreCase("Completada"));

			click(driver.findElement(fila).findElement(By.className("btn-eliminar")));
			espera.until(ExpectedConditions.invisibilityOfElementLocated(fila));
		}
		catch (RuntimeException ex) {
			guardarDiagnostico("tareas");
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
			guardarDiagnostico("tareas-error");
			throw ex;
		}
	}

}
