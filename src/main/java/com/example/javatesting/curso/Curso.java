package com.example.javatesting.curso;

import java.util.List;

public record Curso(String slug, String titulo, String subtitulo, String descripcion, String nivel, int horas,
		double rating, int resenas, int estudiantes, String icono, String estilo, String insignia, String instructor,
		String instructorRol, String instructorBio, String actualizado, List<String> temas,
		List<String> aprendizajes, List<String> requisitos, List<String> dirigidoA, List<Modulo> temario,
		String proyecto) {

	public Curso {
		temas = List.copyOf(temas);
		aprendizajes = List.copyOf(aprendizajes);
		requisitos = List.copyOf(requisitos);
		dirigidoA = List.copyOf(dirigidoA);
		temario = List.copyOf(temario);
	}

	public int modulos() {
		return temario.size();
	}

	public int lecciones() {
		return temario.stream().mapToInt(Modulo::totalLecciones).sum();
	}

}
