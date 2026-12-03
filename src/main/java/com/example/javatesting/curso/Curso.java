package com.example.javatesting.curso;

import java.util.List;

public record Curso(String slug, String titulo, String descripcion, String nivel, int horas, double rating,
		int modulos, String icono, String estilo, String instructor, List<String> temas,
		List<String> aprendizajes) {

	public Curso {
		temas = List.copyOf(temas);
		aprendizajes = List.copyOf(aprendizajes);
	}

}
