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
		return this;
	}

	public CatalogoPage buscar(String texto) {
		escribir(By.id("busqueda-catalogo"), texto);
		click(By.cssSelector(".catalogo-busqueda .btn"));
		espera.until(ExpectedConditions.urlContains("q="));
		return this;
	}

	public CatalogoPage limpiarFiltros() {
		click(LIMPIAR);
		espera.until(ExpectedConditions.urlToBe(baseUrl + "/cursos"));
		return this;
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
