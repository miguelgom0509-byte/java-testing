package com.example.javatesting.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Catálogo de cursos: búsqueda por texto, filtros por nivel y apertura de un
 * curso.
 */
public class CatalogoPage extends PaginaBase {

	private static final By TARJETAS = By.className("curso-card");

	private static final By LIMPIAR = By.linkText("Limpiar filtros");

	private static final By FILTRO_ACTIVO = By.className("catalogo-filtro-activo");

	private static final By RESULTADO = By.cssSelector(".resultado strong");

	public CatalogoPage(WebDriver driver, String baseUrl) {
		super(driver, baseUrl);
	}

	public CatalogoPage abrir() {
		driver.get(baseUrl + "/cursos");
		return this;
	}

	public CatalogoPage filtrarPorNivel(String nivel) {
		click(By.xpath("//nav[contains(@class,'filtros')]//a[normalize-space()='" + nivel + "']"));
		espera.until(ExpectedConditions.urlContains("nivel=" + nivel));
		espera.until(ExpectedConditions.textToBePresentInElementLocated(FILTRO_ACTIVO, "Nivel: " + nivel));
		esperarConteoEstable();
		return this;
	}

	public CatalogoPage buscar(String texto) {
		escribir(By.id("busqueda-catalogo"), texto);
		click(By.cssSelector(".catalogo-busqueda .btn"));
		espera.until(ExpectedConditions.urlContains("q="));
		espera.until(ExpectedConditions.textToBePresentInElementLocated(FILTRO_ACTIVO, texto));
		esperarConteoEstable();
		return this;
	}

	public CatalogoPage limpiarFiltros() {
		click(LIMPIAR);
		espera.until(ExpectedConditions.urlToBe(baseUrl + "/cursos"));
		espera.until(ExpectedConditions.invisibilityOfElementLocated(FILTRO_ACTIVO));
		return this;
	}

	private void esperarConteoEstable() {
		espera.until(d -> {
			try {
				int tarjetas = d.findElements(TARJETAS).size();
				String resultado = d.findElement(RESULTADO).getText();
				return String.valueOf(tarjetas).equals(resultado);
			}
			catch (RuntimeException ex) {
				return false;
			}
		});
	}

	public CursoDetallePage abrirCurso(String slug) {
		click(By.id("curso-" + slug));
		espera.until(ExpectedConditions.urlContains("/cursos/" + slug));
		return new CursoDetallePage(driver, baseUrl);
	}

	public int cantidadCursos() {
		return driver.findElements(TARJETAS).size();
	}

	public boolean contieneCurso(String titulo) {
		return fuente().contains(titulo);
	}

	public boolean sinResultados() {
		return espera.until(ExpectedConditions.visibilityOfElementLocated(By.id("sin-resultados"))).isDisplayed();
	}

}
