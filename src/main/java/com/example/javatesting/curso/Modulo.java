package com.example.javatesting.curso;

import java.util.List;

public record Modulo(String titulo, String descripcion, int duracionMin, List<String> lecciones) {

	public Modulo {
		lecciones = List.copyOf(lecciones);
	}

	public int totalLecciones() {
		return lecciones.size();
	}

}
