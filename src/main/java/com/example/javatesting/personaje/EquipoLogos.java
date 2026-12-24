package com.example.javatesting.personaje;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Map;

/**
 * Resuelve la ruta del logo local de cada equipo a partir del nombre visible.
 * Los equipos sin logo disponible devuelven {@code null} para mostrar las
 * iniciales como respaldo, sin provocar peticiones 404.
 */
public final class EquipoLogos {

	private static final Map<String, String> LOGOS = Map.ofEntries(
			Map.entry("vengadores", "/img/teams/avengers.png"),
			Map.entry("nuevos vengadores", "/img/teams/r-logo.png"),
			Map.entry("jovenes vengadores", "/img/teams/young-avengers.png"),
			Map.entry("fuerza unida de vengadores", "/img/teams/avengers.png"),
			Map.entry("vengadores secretos", "/img/teams/avengers.png"),
			Map.entry("vengadores sobrenaturales", "/img/teams/avengers.png"),
			Map.entry("mighty avengers", "/img/teams/avengers.png"),
			Map.entry("defensores", "/img/teams/oip-1.png"),
			Map.entry("fantastic four", "/img/teams/fantastic-four.png"),
			Map.entry("cuarteto fantastico", "/img/teams/fantastic-four.png"),
			Map.entry("guardianes de la galaxia", "/img/teams/guardians-galaxy.png"),
			Map.entry("illuminati", "/img/teams/illuminati.png"),
			Map.entry("stark industries", "/img/teams/stark-industries.png"),
			Map.entry("x men", "/img/teams/x-men.png"),
			Map.entry("alpha flight", "/img/teams/alpha-flight.svg"),
			Map.entry("dora milaje", "/img/teams/dora-milaje.svg"),
			Map.entry("s h i e l d", "/img/teams/shield.svg"),
			Map.entry("inhumanos", "/img/teams/inhumans.svg"),
			Map.entry("los inhumanos", "/img/teams/inhumans.svg"),
			Map.entry("invasores", "/img/teams/invaders.svg"),
			Map.entry("hijos de la medianoche", "/img/teams/midnight-sons.svg"),
			Map.entry("midnight sons", "/img/teams/midnight-sons.svg"),
			Map.entry("nuevos guerreros", "/img/teams/new-warriors.svg"),
			Map.entry("thunderbolts", "/img/teams/thunderbolts.svg"),
			Map.entry("x force", "/img/teams/x-force.svg"),
			Map.entry("eternals", "/img/teams/eternals.svg"),
			Map.entry("eternos", "/img/teams/eternals.svg"),
			Map.entry("runaways", "/img/teams/runaways.svg"));

	private EquipoLogos() {
	}

	public static String ruta(String equipo) {
		if (equipo == null) {
			return null;
		}
		return LOGOS.get(normalizar(equipo));
	}

	private static String normalizar(String valor) {
		String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
		return sinAcentos.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", " ").trim();
	}

}
