package com.example.javatesting.personaje;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

@Service
public class PersonajeService {

	private final List<Personaje> personajes = List.of(
			new Personaje("spider-man", "Peter Parker", "Spider-Man",
					"El trepamuros de Queens que equilibra su vida como estudiante y héroe.",
					"Marvel 616", "Vengadores, Fantastic Four, Guardianes de la Galaxia", 1962, 9.8, 3847,
					"https://static.wikia.nocookie.net/marveldatabase/images/7/71/Peter_Parker_%28Earth-616%29_from_Amazing_Spider-Man_Vol_5_15_Cover.jpg/revision/latest/scale-to-width-down/400?cb=20261121040707", "clasico", "Legendario",
					"Stan Lee, Steve Ditko", "Vigilante urbano",
					"Tras ser mordido por una araña radiactiva, Peter Parker obtiene fuerza, agilidad y sentido arácnido proporcionados. Jura proteger a los inocentes tras la muerte de su tío Ben.",
					"Noviembre 2026",
					List.of("Sentido arácnido", "Fuerza proporcional de araña", "Agilidad sobrehumana", "Trepar paredes", "Disparar telarañas"),
					List.of("Acróbata experto", "Inventor de lanzatelarañas", "Fotógrafo", "Estratega táctico"),
					List.of("Vengadores", "Fantastic Four", "Guardianes de la Galaxia", "Nuevos Vengadores"),
					List.of("Iron Man", "Capitán América", "Black Cat", "Daredevil", "Human Torch"),
					List.of(
							new ArcoArgumental("El origen", "La mordedura que lo cambió todo.", 45, 3,
									List.of("Mordedura radiactiva", "Muerte del tío Ben", "Primera patrulla"),
									List.of("Peter Parker", "Tío Ben", "Tía May")),
							new ArcoArgumental("¡Kraven la caza!", "El cazador definitivo vs la presa perfecta.", 120, 6,
									List.of("Kraven captura a Spider-Man", "Entierro vivo", "Resurrección y venganza"),
									List.of("Spider-Man", "Kraven el Cazador", "Vermin")),
							new ArcoArgumental("Saga del clon", "¿Quién es el verdadero Peter Parker?", 180, 12,
									List.of("Aparición de Ben Reilly", "Pruebas de ADN", "Muerte de Ben Reilly"),
									List.of("Peter Parker", "Ben Reilly", "Jackal", "Kaine")),
							new ArcoArgumental("Un día más", "El pacto con Mefisto.", 90, 4,
									List.of("Identidad revelada", "Trato con el diablo", "Matrimonio borrado"),
									List.of("Spider-Man", "Mary Jane Watson", "Mefisto", "Tía May"))
					),
					"El amigo y vecino Spider-Man: siempre a tiempo, siempre con responsabilidad."),

			new Personaje("iron-man", "Tony Stark", "Iron Man",
					"Genio, millonario, playboy, filántropo. El futurista blindado que lidera a los Vengadores.",
					"Marvel 616", "Vengadores, Illuminati, Fuerza de Defensa de la Tierra", 1963, 9.7, 3521,
					"https://static.wikia.nocookie.net/marveldatabase/images/6/65/Iron_Man_Vol_7_10_Lee_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20261022031515", "tecnologico", "Legendario",
					"Stan Lee, Larry Lieber, Don Heck, Jack Kirby", "Líder de los Vengadores / Director de S.H.I.E.L.D.",
					"Tras ser herido y capturado, Tony Stark construye una armadura para escapar y decide usar su tecnología para proteger al mundo.",
					"Noviembre 2026",
					List.of("Armadura Mark LXXXV", "Vuelo supersónico", "Rayos repulsores", "Misiles micro", "Inteligencia artificial Friday"),
					List.of("Inventor genial", "Multimillonario industrial", "Estratega maestro", "Piloto experto"),
					List.of("Vengadores", "Illuminati", "Fuerza de Defensa de la Tierra", "Stark Industries"),
					List.of("Capitán América", "Thor", "Hulk", "Viuda Negra", "War Machine"),
					List.of(
							new ArcoArgumental("Demonio en la botella", "La lucha de Tony contra el alcoholismo.", 60, 4,
									List.of("Recaída", "Intervención de amigos", "Rehabilitación"),
									List.of("Tony Stark", "James Rhodes", "Bethany Cabe")),
							new ArcoArgumental("Guerra de armaduras", "Tony recupera su tecnología robada.", 150, 8,
									List.of("Descubrimiento del robo", "Desactivación remota", "Conflicto con el Gobierno"),
									List.of("Iron Man", "War Machine", "Justin Hammer", "Controlador")),
							new ArcoArgumental("Extremis", "La evolución del hombre y la máquina.", 100, 6,
									List.of("Inyección de Extremis", "Conexión neural con armaduras", "Nueva humanidad"),
									List.of("Tony Stark", "Maya Hansen", "Aldrich Killian")),
							new ArcoArgumental("Civil War", "El conflicto que dividió a los héroes.", 200, 12,
									List.of("Ley de Registro", "Prisión 42", "Muerte de Goliath", "Rendición"),
									List.of("Iron Man", "Capitán América", "Spider-Man", "Viuda Negra", "Thor clon"))
					),
					"Tony Stark: el futurista que protege el mañana, hoy."),

			new Personaje("captain-america", "Steve Rogers", "Capitán América",
					"El supersoldado de la Segunda Guerra Mundial, símbolo de libertad y líder moral de los Vengadores.",
					"Marvel 616", "Vengadores, Invasores, S.H.I.E.L.D.", 1941, 9.6, 3210,
					"https://static.wikia.nocookie.net/marveldatabase/images/b/b1/Captain_America_Vol_6_2_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20110719042719", "clasico", "Legendario",
					"Joe Simon, Jack Kirby", "Líder de los Vengadores / Agente de S.H.I.E.L.D.",
					"Rechazado por el ejército, Steve Rogers se voluntaria para el Proyecto Renacimiento y se convierte en el primer supersoldado.",
					"Noviembre 2026",
					List.of("Fuerza máxima humana", "Resistencia sobrehumana", "Reflejos perfeccionados", "Escudo de vibranium indestructible"),
					List.of("Estratega táctico supremo", "Experto en combate cuerpo a cuerpo", "Líder nato", "Tirador experto"),
					List.of("Vengadores", "Invasores", "S.H.I.E.L.D.", "Comandos Aulladores"),
					List.of("Iron Man", "Thor", "Bucky Barnes", "Falcon", "Viuda Negra"),
					List.of(
							new ArcoArgumental("El centinela de la libertad", "El origen del símbolo americano.", 50, 3,
									List.of("Proyecto Renacimiento", "Primera misión", "Congelación en el hielo"),
									List.of("Steve Rogers", "Abraham Erskine", "Johann Schmidt")),
							new ArcoArgumental("El invierno del soldado", "El reencuentro con Bucky Barnes.", 140, 8,
									List.of("Asesinato de Red Skull", "Revelación de Bucky", "Restauración de memoria"),
									List.of("Capitán América", "Soldado del Invierno", "Viuda Negra", "Nick Fury")),
							new ArcoArgumental("Civil War", "Defensa de la libertad contra el registro.", 180, 10,
									List.of("Oposición a la Ley", "Formación de Secret Avengers", "Entrega y aparente muerte"),
									List.of("Capitán América", "Iron Man", "Spider-Man", "Punisher", "Halcón")),
							new ArcoArgumental("Imperio Secreto", "Steve Rogers... ¿Hydra?", 160, 10,
									List.of("Realidad alterada por Kobik", "Ascenso al poder", "Caída del imperio"),
									List.of("Capitán América", "Sam Wilson", "Bucky Barnes", "Red Skull", "Kobik"))
					),
					"Steve Rogers: 'Puedo hacer esto todo el día'."),

			new Personaje("thor", "Thor Odinson", "Thor",
					"El Dios del Trueno de Asgard, portador de Mjolnir y protector de los Nueve Reinos.",
					"Marvel 616", "Vengadores, Guerreros Tres, Guardianes de la Galaxia", 1962, 9.5, 2987,
					"https://static.wikia.nocookie.net/marveldatabase/images/f/f2/Immortal_Thor_Vol_1_4_D%C3%A1vila_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20250614002031", "cosmico", "Legendario",
					"Stan Lee, Larry Lieber, Jack Kirby", "Príncipe de Asgard / Rey de Asgard",
					"Desterrado a la Tierra por su padre Odín, Thor aprende humildad y se vuelve digno de Mjolnir, defendiendo ambos mundos.",
					"Noviembre 2026",
					List.of("Fuerza divina", "Control del clima y rayos", "Vuelo", "Inmortalidad", "Mjolnir/Stormbreaker", "Bifrost"),
					List.of("Guerrero milenario", "Maestro del martillo", "Diplomático asgardiano", "Conocedor de magia"),
					List.of("Vengadores", "Guerreros Tres", "Guardianes de la Galaxia", "Asgard"),
					List.of("Iron Man", "Capitán América", "Hulk", "Loki", "Valquiria", "Beta Ray Bill"),
					List.of(
							new ArcoArgumental("Dios del Trueno", "El destierro y la redención.", 55, 3,
									List.of("Destierro a la Tierra", "Recuperación de Mjolnir", "Derrota del Destructor"),
									List.of("Thor", "Odin", "Loki", "Jane Foster")),
							new ArcoArgumental("Ragnarok", "El fin de Asgard y su renacimiento.", 150, 8,
									List.of("Muerte de Odín", "Surtur liberado", "Destrucción de Asgard", "Nuevo Asgard en la Tierra"),
									List.of("Thor", "Loki", "Hela", "Surtur", "Valquiria")),
							new ArcoArgumental("Dios Carnicero", "Gorr el Carnicero de Dioses.", 120, 7,
									List.of("Asesinato de dioses", "Necroespada All-Black", "Tres Thors unidos"),
									List.of("Thor", "Thor joven", "Rey Thor", "Gorr", "Jane Foster")),
							new ArcoArgumental("Guerra de los Reinos", "Malekith invade los Nueve Reinos.", 200, 12,
									List.of("Invasión de la Tierra", "Ejército de héroes", "Sacrificio de Thor"),
									List.of("Thor", "Capitán América", "Iron Man", "Malekith", "Kurse", "Dario Agger"))
					),
					"Thor Odinson: por Asgard, por Midgard, por los Nueve Reinos."),

			new Personaje("hulk", "Bruce Banner", "Hulk",
					"El científico irradiado con gamma que se transforma en la fuerza más poderosa del planeta.",
					"Marvel 616", "Vengadores, Defensores, Fuerza de Defensa de la Tierra", 1962, 9.4, 2876,
					"https://static.wikia.nocookie.net/marveldatabase/images/e/e9/Hulk_Vol_5_1_Carnivore_Comics_Exclusive_Virgin_Variant.jpg/revision/latest/scale-to-width-down/400?cb=20211124211653", "gamma", "Legendario",
					"Stan Lee, Jack Kirby", "Científico / Vengador",
					"Tras salvar a un joven de la explosión de una bomba gamma, Bruce Banner absorbe la radiación y se convierte en Hulk.",
					"Noviembre 2026",
					List.of("Fuerza ilimitada (aumenta con la ira)", "Regeneración instantánea", "Inmortalidad funcional", "Salto intercontinental", "Resistencia a magia y telepatía"),
					List.of("Genio nuclear", "Experto en radiación gamma", "Mediación interna (Banner/Hulk)"),
					List.of("Vengadores", "Defensores", "Fuerza de Defensa de la Tierra", "S.H.I.E.L.D."),
					List.of("Iron Man", "Thor", "She-Hulk", "Rick Jones", "Betty Ross"),
					List.of(
							new ArcoArgumental("El Hulk increíble", "El accidente y la primera transformación.", 40, 3,
									List.of("Explosión gamma", "Primera transformación", "Persecución militar"),
									List.of("Bruce Banner", "Betty Ross", "Thunderbolt Ross", "Rick Jones")),
							new ArcoArgumental("Planet Hulk", "Exiliado a Sakaar, se convierte en rey.", 160, 10,
									List.of("Exilio al espacio", "Gladiador en Sakaar", "Revolución y coronación"),
									List.of("Hulk", "Caiera", "Korg", "Miek", "Rey Rojo")),
							new ArcoArgumental("World War Hulk", "Regresa a la Tierra por venganza.", 100, 5,
									List.of("Destrucción de Sakaar", "Asalto a Nueva York", "Derrota de los Illuminati"),
									List.of("Hulk", "Iron Man", "Doctor Strange", "Reed Richards", "Sentry")),
							new ArcoArgumental("Inmortal Hulk", "El horror cósmico de la puerta verde.", 180, 12,
									List.of("Muerte y resurrección", "La Puerta Verde", "Enfrentamiento con El Que Permanece"),
									List.of("Hulk", "Bruce Banner", "Joe Fixit", "Sasquatch", "Leader", "El Que Permanece"))
					),
					"Hulk: '¡Hulk aplasta!' — la fuerza más pura del Universo Marvel."),

			new Personaje("black-widow", "Natasha Romanoff", "Viuda Negra",
					"La espía definitiva, ex-agente del KGB convertida en Vengadora y directora de S.H.I.E.L.D.",
					"Marvel 616", "Vengadores, S.H.I.E.L.D., Thunderbolts, Viudas Negras", 1964, 9.3, 2654,
					"https://static.wikia.nocookie.net/marveldatabase/images/7/7f/Thunderbolts_Doomstrike_Vol_1_5_Talavera_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20260330202243", "espionaje", "Épico",
					"Stan Lee, Don Rico, Don Heck", "Agente de S.H.I.E.L.D. / Vengadora / Directora interina",
					"Entrenada en la Sala Roja desde niña, Natasha Romanoff desertó a Occidente y se convirtió en la mejor espía del mundo.",
					"Noviembre 2026",
					List.of("Condición física máxima", "Maestra en artes marciales", "Experta en espionaje e infiltración", "Táctica de picadura de viuda", "Inmunidad a envenenamiento"),
					List.of("Políglota", "Experta en armas", "Hackeo táctico", "Psicología de interrogatorio", "Acrobacia olímpica"),
					List.of("Vengadores", "S.H.I.E.L.D.", "Thunderbolts", "Viudas Negras", "Guardianes de la Galaxia"),
					List.of("Capitán América", "Ojo de Halcón", "Iron Man", "Soldado del Invierno", "Yelena Belova"),
					List.of(
							new ArcoArgumental("La espía que me amó", "Orígenes en la Sala Roja.", 45, 3,
									List.of("Entrenamiento en Sala Roja", "Primera misión", "Deserción a S.H.I.E.L.D."),
									List.of("Natasha Romanoff", "Ivan Petrovich", "Dreykov", "Yelena Belova")),
							new ArcoArgumental("Viuda Negra: El fin", "La misión final de Natasha.", 80, 5,
									List.of("Regreso a Rusia", "Destrucción de la Sala Roja", "Sacrificio en Vormir"),
									List.of("Viuda Negra", "Yelena Belova", "Taskmaster", "Guardian Rojo", "Melina Vostokoff")),
							new ArcoArgumental("Secret Avengers", "Operaciones encubiertas.", 120, 7,
									List.of("Equipo secreto de Steve Rogers", "Misiones imposibles", "Memoria borrada"),
									List.of("Viuda Negra", "Capitán América", "Bestia", "Valquiria", "Ant-Man")),
							new ArcoArgumental("Viudas Negras", "La hermandad de asesinas.", 100, 6,
									List.of("Red de Viudas activadas", "Guerra contra la Sala Roja", "Liberación global"),
									List.of("Natasha Romanoff", "Yelena Belova", "Yelena Belova", "Madre Superiora", "Marta"))
					),
					"Natasha Romanoff: 'No juzgo a la gente por sus errores, sino por lo que hacen para enmendarlos.'"),

			new Personaje("wolverine", "James Howlett / Logan", "Lobezno",
					"El mutante indestructible con garras de adamantium, factor de curación y siglos de historia.",
					"Mutante", "X-Men, Vengadores, X-Force, Alpha Flight", 1974, 9.9, 4123,
					"https://static.wikia.nocookie.net/marveldatabase/images/3/35/Wolverine_Vol_8_8_Ope%C3%B1a_Virgin_Variant.jpg/revision/latest/scale-to-width-down/400?cb=20260909095728", "mutante", "Legendario",
					"Len Wein, John Romita Sr., Herb Trimpe", "X-Man / Vengador / Director de la Escuela Jean Grey",
					"Nacido a finales del siglo XIX, Logan ha vivido guerras, experimentos del Arma X y batallas infinitas como el mejor en lo que hace.",
					"Noviembre 2026",
					List.of("Factor de curación regenerativo", "Garras de adamantium", "Sentidos agudizados", "Fuerza y resistencia mejoradas", "Inmunidad a venenos/enfermedades", "Longevidad"),
					List.of("Maestro de todas las artes marciales", "Experto en sigilo y rastreo", "Táctico de combate", "Piloto", "Mecánico"),
					List.of("X-Men", "Vengadores", "X-Force", "Alpha Flight", "Nuevos Vengadores"),
					List.of("Cíclope", "Tormenta", "Jean Grey", "Bestia", "Jubileo", "Laura Kinney", "Dientes de Sable"),
					List.of(
							new ArcoArgumental("Arma X", "El experimento que creó al arma perfecta.", 60, 4,
									List.of("Secuestro", "Inyección de adamantium", "Fuga y matanza"),
									List.of("Logan", "Profesor Cornelius", "Carol Hines", "Dientes de Sable")),
							new ArcoArgumental("El viejo Logan", "Un futuro donde los villanos ganaron.", 140, 8,
									List.of("América dividida", "Negativa a usar garras", "Masacre de la familia", "Venganza final"),
									List.of("Viejo Logan", "Ojo de Halcón", "Hulk Gang", "Cráneo Rojo", "Mysterio")),
							new ArcoArgumental("Muerte de Lobezno", "El fin del mejor en lo que hace.", 100, 6,
									List.of("Pérdida del factor de curación", "Caza de recompensas", "Encasillado en adamantium"),
									List.of("Logan", "X-23", "Dientes de Sable", "Mística", "Nuestra Señora de la Muerte")),
							new ArcoArgumental("Regreso de Lobezno", "La resurrección del mutante indestructible.", 80, 5,
									List.of("Piedra del Infinito del Espacio", "Cuerpo recuperado", "Regreso a los X-Men"),
									List.of("Logan", "Laura Kinney", "Kitty Pryde", "Tormenta", "Persephone"))
					),
					"Logan: 'Soy el mejor en lo que hago, pero lo que hago no es muy bonito.'"),

			new Personaje("doctor-strange", "Stephen Strange", "Doctor Extraño",
					"El neurocirujano arrogante que se convirtió en Hechicero Supremo y defensor de la realidad.",
					"Mistico", "Vengadores, Defensores, Illuminati, Maestros de las Artes Místicas", 1963, 9.2, 2341,
					"https://static.wikia.nocookie.net/marveldatabase/images/c/c9/Doctor_Strange_Vol_8_1_Magic_Connecting_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20251031062124", "mistico", "Legendario",
					"Stan Lee, Steve Ditko", "Hechicero Supremo / Maestro de las Artes Místicas",
					"Un accidente de coche destruye sus manos. Buscando cura, encuentra el Kamar-Taj y aprende las artes místicas.",
					"Noviembre 2026",
					List.of("Manipulación de energía mística", "Apertura de portales", "Proyección astral", "Manipulación del tiempo (Ojo de Agamotto)", "Escudos místicos", "Teletransportación"),
					List.of("Neurocirujano de élite", "Maestro de las artes místicas", "Estratega multidimensional", "Políglota antiguo"),
					List.of("Vengadores", "Defensores", "Illuminati", "Maestros de las Artes Místicas", "Midnight Sons"),
					List.of("Wong", "Barón Mordo", "Anciano", "Cleia", "Espíritu de la Venganza", "Espíritu de la Verdad"),
					List.of(
							new ArcoArgumental("El origen del Hechicero Supremo", "De cirujano a mago.", 50, 3,
									List.of("Accidente de coche", "Llegada a Kamar-Taj", "Derrota de Kaecilius"),
									List.of("Stephen Strange", "Anciano", "Wong", "Barón Mordo", "Kaecilius")),
							new ArcoArgumental("Juramento", "La promesa de proteger la Tierra.", 60, 4,
									List.of("Enfermedad de Wong", "Búsqueda de cura", "Pacto con entidad cósmica"),
									List.of("Doctor Extraño", "Wong", "Night Nurse", "Barón Mordo")),
							new ArcoArgumental("Cirugía Mística", "Operaciones en lo imposible.", 90, 5,
									List.of("Cirugía en el plano astral", "Salvando almas", "Enfrentamiento con Muerte"),
									List.of("Doctor Extraño", "Wong", "Cárdenas", "Muerte", "Mephisto")),
							new ArcoArgumental("La muerte del Doctor Extraño", "El fin del Hechicero Supremo.", 120, 7,
									List.of("Asesinato misterioso", "Investigación mágica", "Nuevo Hechicero Supremo"),
									List.of("Doctor Extraño", "Wong", "Cleia", "Barón Mordo", "Nuevo Hechicero"))
					),
					"Stephen Strange: 'La única forma de ganar es no jugar su juego.'"),

			new Personaje("scarlet-witch", "Wanda Maximoff", "Bruja Escarlata",
					"La mutante alteradora de realidad, hija de Magneto, capaz de reescribir el universo con un pensamiento.",
					"Mutante", "Vengadores, X-Men, Fuerza Unida de Vengadores, Jóvenes Vengadores", 1964, 9.6, 2789,
					"https://static.wikia.nocookie.net/marveldatabase/images/f/fb/Sorcerer_Supreme_Vol_1_10_Dauterman_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20260728152219", "mutante", "Legendario",
					"Stan Lee, Jack Kirby", "Vengadora / Hechicera del Caos / Madre",
					"Nacida en la montaña Wundagore con poderes mutantes y magia del caos, Wanda ha salvado y amenazado al mundo.",
					"Noviembre 2026",
					List.of("Manipulación de probabilidad", "Alteración de realidad", "Magia del caos", "Proyección de energía", "Telequinesis", "Telepatía", "Resurrección"),
					List.of("Bruja entrenada por Agatha Harkness", "Experta en magia caótica", "Manipuladora de realidades alternativas"),
					List.of("Vengadores", "X-Men", "Fuerza Unida de Vengadores", "Jóvenes Vengadores", "Hijos de la Medianoche"),
					List.of("Visión", "Quicksilver", "Wonder Man", "Agatha Harkness", "Billy y Tommy Maximoff", "Doctor Extraño"),
					List.of(
							new ArcoArgumental("La Bruja Escarlata", "Descubrimiento de sus poderes.", 45, 3,
									List.of("Nacimiento en Wundagore", "Unión a la Hermandad", "Cambio a los Vengadores"),
									List.of("Wanda Maximoff", "Pietro Maximoff", "Magneto", "Agatha Harkness")),
							new ArcoArgumental("Dinastía de M", "Tres palabras: 'No más mutantes'.", 120, 8,
									List.of("Colapso mental", "Realidad reescrita", "Desaparición de mutantes", "Restauración"),
									List.of("Bruja Escarlata", "Quicksilver", "Magneto", "Doctor Extraño", "Emma Frost", "Wolverine")),
							new ArcoArgumental("Desunión de los Vengadores", "El colapso que lo cambió todo.", 90, 5,
									List.of("Muerte de Jack of Hearts", "Locura de Wanda", "Disolución de los Vengadores"),
									List.of("Bruja Escarlata", "Visión", "Ojo de Halcón", "Capitán América", "Iron Man")),
							new ArcoArgumental("WandaVision", "El duelo creado en Westview.", 100, 9,
									List.of("Creación del Hex", "Vida suburbana falsa", "Nacimiento de Billy y Tommy", "Liberación"),
									List.of("Bruja Escarlata", "Visión", "Agatha Harkness", "Monica Rambeau", "Jimmy Woo", "Darcy Lewis"))
					),
					"Wanda Maximoff: '¿Qué es el duelo, sino el amor perseverando?'"),

			new Personaje("deadpool", "Wade Wilson", "Deadpool",
					"El mercenario bocazas con factor de curación, cuarta pared rota y chimichangas infinitas.",
					"Mutante", "X-Force, Vengadores, Mercenarios por Dinero, Deadpool Corps", 1991, 9.7, 3156,
					"https://static.wikia.nocookie.net/marveldatabase/images/d/d8/Deadpool_Vol_9_1_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20231219070549", "mutante", "Legendario",
					"Fabian Nicieza, Rob Liefeld", "Mercenario / Anti-héroe / Cuarta Pared",
					"Diagnóstico de cáncer terminal, Wade Wilson se une al Arma X y obtiene factor de curación... pero queda desfigurado e inestable.",
					"Noviembre 2026",
					List.of("Factor de curación regenerativo", "Inmortalidad funcional", "Fuerza y agilidad mejoradas", "Inmunidad a telepatía", "Conciencia de cuarta pared"),
					List.of("Maestro espadachín", "Tirador experto", "Artista marcial", "Especialista en infiltración", "Comediante improvisado"),
					List.of("X-Force", "Vengadores", "Mercenarios por Dinero", "Deadpool Corps", "Heroes for Hire"),
					List.of("Cable", "Domino", "Coloso", "Negasonic Teenage Warhead", "Weasel", "Blind Al", "Taskmaster"),
					List.of(
							new ArcoArgumental("El mercenario bocazas", "Origen y primera serie.", 50, 3,
									List.of("Cáncer terminal", "Arma X", "Fuga y carrera mercenaria"),
									List.of("Deadpool", "Vanessa Carlysle", "Blind Al", "Weasel", "Ajax")),
							new ArcoArgumental("Deadpool Kills the Marvel Universe", "La matanza meta-ficcional.", 80, 4,
									List.of("Lobotomía psíquica", "Asesinato de héroes y villanos", "Enfrentamiento con los autores"),
									List.of("Deadpool", "Taskmaster", "Wolverine", "Hulk", "Thor", "Autores")),
							new ArcoArgumental("Deadpool vs. Thanos", "Por el amor de la Muerte.", 90, 5,
									List.of("Maldición de inmortalidad", "Rivalidad por Lady Death", "Destrucción del universo"),
									List.of("Deadpool", "Thanos", "Muerte", "Mephisto", "Eternidad")),
							new ArcoArgumental("King Deadpool", "Rey de Monster Metropolis.", 100, 6,
									List.of("Corona de monstruos", "Guerra civil monstruosa", "Boda con Shiklah"),
									List.of("Deadpool", "Shiklah", "Drácula", "Frankenstein", "Hombre Lobo", "Hombre Cosa"))
					),
					"Wade Wilson: 'La vida es un chiste, la muerte es la punchline. ¡Chimichangas!'"),

			new Personaje("captain-marvel", "Carol Danvers", "Capitana Marvel",
					"La piloto de la Fuerza Aérea convertida en heroína cósmica con el poder de una estrella.",
					"Cosmico", "Vengadores, Alpha Flight, Guardianes de la Galaxia, Ultimates, Starforce", 1968, 9.3, 2467,
					"https://static.wikia.nocookie.net/marveldatabase/images/8/8d/Avengers_Vol_10_4_Tedesco_Variant.jpg/revision/latest/scale-to-width-down/400?cb=20261122034521", "cosmico", "Legendario",
					"Roy Thomas, Gene Colan", "Vengadora / Coronel USAF / Comandante de Alpha Flight",
					"Explosión de un dispositivo Kree fusiona su ADN con el de Mar-Vell, otorgándole poderes cósmicos ilimitados.",
					"Noviembre 2026",
					List.of("Fuerza cósmica", "Vuelo supersónico", "Proyección de energía fotónica", "Absorción de energía", "Modo Binario (estrella viviente)", "Inmortalidad espacial"),
					List.of("Piloto de élite USAF", "Experta en combate aéreo", "Oficial de inteligencia", "Diplomacia interestelar", "Líder nato"),
					List.of("Vengadores", "Alpha Flight", "Guardianes de la Galaxia", "Ultimates", "Starforce", "A-Force"),
					List.of("Spider-Man", "Iron Man", "Thor", "Monica Rambeau", "Jessica Drew", "Kamala Khan", "Nick Fury"),
					List.of(
							new ArcoArgumental("Ms. Marvel", "El origen de Carol Danvers.", 55, 3,
									List.of("Explosión Psyche-Magnitron", "Poderes Kree", "Identidad de Ms. Marvel"),
									List.of("Carol Danvers", "Mar-Vell", "Yon-Rogg", "Jessica Drew", "Nick Fury")),
							new ArcoArgumental("Capitana Marvel", "Asumir el manto de Mar-Vell.", 100, 6,
									List.of("Viaje al pasado", "Decisión de honrar a Mar-Vell", "Liderazgo de Alpha Flight"),
									List.of("Carol Danvers", "Monica Rambeau", "Mar-Vell", "Iron Man", "Capitán América")),
							new ArcoArgumental("Civil War II", "El conflicto predictivo.", 120, 8,
									List.of("Perfilador Ulysses", "Detención preventiva", "Muerte de War Machine", "Coma de Tony Stark"),
									List.of("Capitana Marvel", "Iron Man", "She-Hulk", "Guardianes", "Inhumanos")),
							new ArcoArgumental("La última Vengadora", "El fin de todos los héroes.", 140, 10,
									List.of("Vengadores caídos", "Última defensa de la Tierra", "Sacrificio final"),
									List.of("Capitana Marvel", "Thor", "Hulk", "Lobezno", "Doctor Extraño", "Kang el Conquistador"))
					),
					"Carol Danvers: 'Más alto, más lejos, más rápido.'"),

			new Personaje("black-panther", "T'Challa", "Pantera Negra",
					"El rey de Wakanda, la nación más avanzada tecnológicamente, protector de la hierba corazón y portador del manto de la Pantera.",
					"Marvel 616", "Vengadores, Illuminati, Dora Milaje, Héroes de Alquiler", 1966, 9.5, 2698,
					"https://static.wikia.nocookie.net/marveldatabase/images/9/99/Black_Panther_Vol_9_5_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20240311030956", "tecnologico", "Legendario",
					"Stan Lee, Jack Kirby", "Rey de Wakanda / Pantera Negra / Miembro de los Illuminati",
					"Tras la muerte de su padre T'Chaka, T'Challa asume el trono y el manto de la Pantera Negra, protegiendo Wakanda y el mundo.",
					"Noviembre 2026",
					List.of("Sentidos agudizados", "Fuerza, velocidad y agilidad mejoradas", "Traje de vibranium con absorción cinética", "Garras de anti-metal", "Conocimiento ancestral de las Panteras pasadas"),
					List.of("Genio táctico", "Diplomático experto", "Maestro de artes marciales africanas", "Científico e inventor", "Políglota"),
					List.of("Vengadores", "Illuminati", "Dora Milaje", "Héroes de Alquiler", "Nuevos Vengadores"),
					List.of("Tormenta", "Shuri", "Okoye", "Nakia", "M'Baku", "Everett Ross", "Capitán América"),
					List.of(
							new ArcoArgumental("¿Quién es la Pantera Negra?", "El origen del rey protector.", 50, 3,
									List.of("Muerte de T'Chaka", "Ritos de paso", "Primera misión como rey"),
									List.of("T'Challa", "T'Chaka", "Shuri", "N'Jobu", "Ulysses Klaw")),
							new ArcoArgumental("Una nación bajo nuestros pies", "La revolución interna de Wakanda.", 150, 12,
									List.of("Levantamiento popular", "Reforma democrática", "Guerra civil wakandiana"),
									List.of("T'Challa", "Shuri", "Okoye", "Zenzi", "Tetu", "Changamire")),
							new ArcoArgumental("Vengadores: Sin rendición", "La defensa cósmica de la Tierra.", 100, 6,
									List.of("Desafiantes", "Orden Negra", "Juego de la vida y la muerte"),
									List.of("Pantera Negra", "Capitán América", "Thor", "Iron Man", "Visión", "Challengers")),
							new ArcoArgumental("Intergaláctico de Wakanda", "El imperio wakandiano en las estrellas.", 180, 12,
									List.of("Imperio interestelar descubierto", "Guerra contra los Skrulls", "Reunificación"),
									List.of("T'Challa", "Shuri", "Okoye", "N'Jadaka", "Bast", "Rey del Imperio"))
					),
					"T'Challa: 'Wakanda por siempre.'"),

			new Personaje("storm", "Ororo Munroe", "Tormenta",
					"La diosa del clima, reina de Wakanda, líder de los X-Men y una de las mutantes más poderosas del planeta.",
					"Mutante", "X-Men, Vengadores, Fantastic Four, Dora Milaje, Realeza Wakandiana", 1975, 9.4, 2834,
					"https://static.wikia.nocookie.net/marveldatabase/images/c/c5/Storm_Vol_5_1_Lee_Virgin_Variant.jpg/revision/latest/scale-to-width-down/400?cb=20241005230535", "mutante", "Legendario",
					"Len Wein, Dave Cockrum", "Reina de Wakanda / Líder de los X-Men / Diosa del Clima",
					"Huérfana en El Cairo, ladrona en las calles, adorada como diosa en África, reclutada por Xavier para los X-Men.",
					"Noviembre 2026",
					List.of("Control total del clima", "Manipulación atmosférica planetaria", "Vuelo", "Inmunidad a temperaturas extremas", "Visión electromagnética", "Conexión espiritual con la Tierra"),
					List.of("Ladrona experta", "Líder nata", "Diplomática", "Combatiente cuerpo a cuerpo", "Conocedora de magia ancestral"),
					List.of("X-Men", "Vengadores", "Fantastic Four", "Dora Milaje", "Realeza Wakandiana", "Marauders"),
					List.of("Pantera Negra", "Cíclope", "Wolverine", "Bestia", "Magneto", "Forge", "Yukio"),
					List.of(
							new ArcoArgumental("La diosa africana", "De ladrona a X-Man.", 45, 3,
									List.of("Vida en El Cairo", "Adorada en Kenia", "Reclutada por Xavier"),
									List.of("Ororo Munroe", "Charles Xavier", "Cíclope", "Jean Grey", "Achmed el Gibar")),
							new ArcoArgumental("La tormenta mohicana", "Pérdida de poderes y renacimiento.", 80, 5,
									List.of("Dispositivo neutralizador", "Vida sin poderes", "Nuevo look punk", "Recuperación"),
									List.of("Tormenta", "Forge", "Nezumi", "Yukio", "Mística")),
							new ArcoArgumental("Reina de Wakanda", "Matrimonio y diplomacia.", 100, 6,
									List.of("Boda con T'Challa", "Regente de Wakanda", "Embajadora mutante"),
									List.of("Tormenta", "Pantera Negra", "Shuri", "Okoye", "Namor", "Reed Richards")),
							new ArcoArgumental("Regreso a los X-Men", "Liderazgo en Krakoa.", 120, 8,
									List.of("Consejo Silencioso", "Marauders", "Rescate mutante", "Gran Anillo de Fuego"),
									List.of("Tormenta", "Cíclope", "Magneto", "Profesor X", "Mística", "Emma Frost"))
					),
					"Ororo Munroe: 'Yo soy la tormenta que se acerca.'"),

			new Personaje("gamora", "Gamora Zen Whoberi Ben Titan", "La mujer más letal de la galaxia",
					"La última de su especie, adoptada por Thanos y entrenada como arma viviente, ahora Guardiana de la Galaxia.",
					"Cosmico", "Guardianes de la Galaxia, Infinity Watch, Vengadores, Nova Corps", 1975, 9.1, 2187,
					"https://static.wikia.nocookie.net/marveldatabase/images/0/02/Gamora_Vol_1_1_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20160920165206", "cosmico", "Épico",
					"Jim Starlin", "Guardiana de la Galaxia / Asesina redimida / Guardiana del Infinito",
					"Su mundo destruido por la Orden Negra, Thanos la cría como hija y arma. Finalmente se rebela y se une a los Guardianes.",
					"Noviembre 2026",
					List.of("Fuerza y agilidad zen-whoberi", "Maestra en armas alienígenas", "Factor de curación mejorado", "Resistencia al veneno", "Táctica interestelar"),
					List.of("Mejor espadachina de la galaxia", "Experta en combate cuerpo a cuerpo", "Navegante interestelar", "Hackeo de tecnología alien"),
					List.of("Guardianes de la Galaxia", "Infinity Watch", "Vengadores", "Nova Corps", "Los Inhumanos"),
					List.of("Star-Lord", "Drax", "Rocket", "Groot", "Nebula", "Adam Warlock", "Thanos"),
					List.of(
							new ArcoArgumental("La hija de Thanos", "Entrenamiento y rebelión.", 50, 3,
									List.of("Destrucción de Zen-Whoberi", "Adopción por Thanos", "Primera misión de asesinato"),
									List.of("Gamora", "Thanos", "Nebula", "Ebony Maw", "Proxima Medianoche")),
							new ArcoArgumental("Guardianes de la Galaxia", "Formación del equipo.", 90, 6,
									List.of("Fuga del Kyln", "Orbe del Poder", "Batalla de Xandar"),
									List.of("Gamora", "Star-Lord", "Drax", "Rocket", "Groot", "Yondu", "Ronan")),
							new ArcoArgumental("Infinity Wars", "La Guardiana del Infinito.", 120, 8,
									List.of("Gemas del Infinito reunidas", "Requiem destruye el universo", "Gamora en Soulworld"),
									List.of("Gamora", "Adam Warlock", "Thanos", "Requiem", "Star-Lord", "Doctor Extraño")),
							new ArcoArgumental("La mujer más letal", "Redención final.", 100, 6,
									List.of("Regreso de Soulworld", "Enfrentamiento con su pasado", "Nueva propósito"),
									List.of("Gamora", "Nebula", "Thanos", "Star-Lord", "Hela", "Muerte"))
					),
					"Gamora: 'Soy la mujer más letal de la galaxia. Y ya no trabajo para Thanos.'"),

			new Personaje("rocket-raccoon", "Subject 89P13", "Rocket Raccoon",
					"El mapache genéticamente modificado, maestro en armas, táctica y pilotaje, con un corazón más grande de lo que admite.",
					"Cosmico", "Guardianes de la Galaxia, Vengadores, Nova Corps, Aniquiladores", 1976, 9.3, 2245,
					"https://static.wikia.nocookie.net/marveldatabase/images/f/f3/Rocket_Raccoon_%28Earth-616%29_from_Guardians_of_the_Galaxy_Vol_7_14_cover_001.jpg/revision/latest/scale-to-width-down/400?cb=20210729022735", "cosmico", "Épico",
					"Bill Mantlo, Keith Giffen", "Guardián de la Galaxia / Maestro armero / Piloto / Mapache",
					"Creado en Halfworld como experimento, Rocket escapa y se convierte en mercenario interestelar hasta encontrar familia en los Guardianes.",
					"Noviembre 2026",
					List.of("Inteligencia mejorada genéticamente", "Maestro en ingeniería de armas", "Táctico brillante", "Piloto experto", "Tirador experto", "Fuerza y agilidad mejoradas"),
					List.of("Armero maestro", "Experto en explosivos", "Hacker interestelar", "Mecánico de naves", "Negociador mercenario"),
					List.of("Guardianes de la Galaxia", "Vengadores", "Nova Corps", "Aniquiladores", "Heroes for Hire"),
					List.of("Groot", "Star-Lord", "Gamora", "Drax", "Lylla", "Teefs", "Floor", "High Evolutionary"),
					List.of(
							new ArcoArgumental("El mapache de Halfworld", "Origen en el asilo planetario.", 40, 3,
									List.of("Experimentos High Evolutionary", "Fuga de Halfworld", "Vida mercenaria"),
									List.of("Rocket", "Lylla", "Teefs", "Floor", "High Evolutionary", "Blackjack O'Hare")),
							new ArcoArgumental("Guardianes de la Galaxia", "Familia encontrada.", 90, 6,
									List.of("Encuentro con Quill", "Fuga del Kyln", "Batalla de Xandar"),
									List.of("Rocket", "Groot", "Star-Lord", "Gamora", "Drax", "Yondu")),
							new ArcoArgumental("Guerra de los Reinos", "Armas para los dioses.", 100, 6,
									List.of("Forja de armas asgardianas", "Armamento de los Guardianes", "Batalla en la Tierra"),
									List.of("Rocket", "Groot", "Thor", "Iron Man", "Jane Foster", "Malekith")),
							new ArcoArgumental("El último aniquilador", "Fin de una era.", 120, 8,
									List.of("Muerte de Groot", "Última misión", "Legado de los Guardianes"),
									List.of("Rocket", "Groot", "Nova", "Quasar", "Silver Surfer", "Gladiador"))
					),
					"Rocket: '¿Dijiste mapache? ¡Soy un mapache genéticamente modificado, gracias!'"),

			new Personaje("groot", "Groot", "Groot",
					"La flora colosal de Planeta X, cuyo vocabulario se limita a 'Yo soy Groot' pero cuyo corazón no tiene límites.",
					"Cosmico", "Guardianes de la Galaxia, Aniquiladores, Vengadores", 1960, 9.0, 1876,
					"https://static.wikia.nocookie.net/marveldatabase/images/6/60/Groot_%28Earth-616%29_from_Infinity_Countdown_Vol_1_1_001.jpg/revision/latest/scale-to-width-down/400?cb=20180308012708", "cosmico", "Épico",
					"Stan Lee, Larry Lieber, Jack Kirby", "Guardián de la Galaxia / Flora colosal / Mejor amigo de Rocket",
					"Último de su especie, Groot viaja por el cosmos protegiendo a sus amigos con su cuerpo regenerativo y fuerza bruta.",
					"Noviembre 2026",
					List.of("Regeneración celular total", "Control de flora", "Fuerza colosal", "Crecimiento instantáneo", "Resistencia al fuego", "Comunicación telepática limitada"),
					List.of("Protector incondicional", "Sacrificio por amigos", "Comunicación no verbal", "Jardinería interestelar"),
					List.of("Guardianes de la Galaxia", "Aniquiladores", "Vengadores", "Los Inhumanos"),
					List.of("Rocket", "Star-Lord", "Gamora", "Drax", "Rocket (joven)", "Mantis"),
					List.of(
							new ArcoArgumental("El monarca de Planeta X", "Origen aristocrático.", 35, 2,
									List.of("Realeza de Planeta X", "Exilio", "Encuentro con Rocket"),
									List.of("Groot", "Rocket", "Arbórea", "Jefe de los Arboristas")),
							new ArcoArgumental("Guardianes de la Galaxia", "El sacrificio y renacimiento.", 85, 5,
									List.of("Fuga del Kyln", "Sacrificio en Xandar", "Renacimiento de una ramita"),
									List.of("Groot", "Rocket", "Star-Lord", "Gamora", "Drax", "Yondu")),
							new ArcoArgumental("Groot: El pequeño", "Creciendo de nuevo.", 70, 4,
									List.of("Infancia renacida", "Aventuras con Rocket", "Aprendizaje del lenguaje"),
									List.of("Groot (joven)", "Rocket", "Star-Lord", "Mantis", "Cosmo")),
							new ArcoArgumental("Annihilation: Conquest", "La conquista tecnorgánica.", 110, 7,
									List.of("Invasión Phalanx", "Resistencia de los Guardianes", "Sacrificio final"),
									List.of("Groot", "Rocket", "Star-Lord", "Phyla-Vell", "Adam Warlock", "Ultron"))
					),
					"Groot: 'Yo soy Groot.' (Traducción: 'Te quiero, familia.')"),

			new Personaje("venom", "Eddie Brock / Simbionte", "Venom",
					"El protector letal: periodista caído fusionado con un simbionte alienígena, anti-héroe letal de San Francisco.",
					"Simbionte", "Guardianes de la Galaxia, Thunderbolts, Vengadores, Simbiontes", 1988, 9.5, 3012,
					"https://static.wikia.nocookie.net/marveldatabase/images/0/05/Venom_Vol_7_1_Textess.jpg/revision/latest/scale-to-width-down/400?cb=20261014133823", "simbionte", "Legendario",
					"David Michelinie, Todd McFarlane", "Anti-héroe / Periodista / Huésped de simbionte / Rey de la Colmena",
					"Desacreditado por Spider-Man, Eddie Brock se fusiona con el simbionte rechazado por Peter Parker, creando a Venom.",
					"Noviembre 2026",
					List.of("Fuerza y agilidad amplificadas", "Trepar paredes", "Telarañas orgánicas", "Cambio de forma", "Camuflaje", "Factor de curación", "Inmunidad al sentido arácnido", "Conciencia de la Colmena"),
					List.of("Periodista de investigación", "Combate cuerpo a cuerpo", "Táctica de sigilo", "Manejo de simbionte"),
					List.of("Guardianes de la Galaxia", "Thunderbolts", "Vengadores", "Simbiontes", "Sinister Six (temporal)"),
					List.of("Spider-Man", "Carnage", "Toxin", "Scream", "Anti-Venom", "Dylan Brock", "Sleeper"),
					List.of(
							new ArcoArgumental("Protector letal", "El nacimiento de Venom.", 55, 3,
									List.of("Despido del Daily Globe", "Fusión con simbionte", "Primera cacería de Spider-Man"),
									List.of("Eddie Brock", "Simbionte", "Spider-Man", "Ann Weying", "Carlton Drake")),
							new ArcoArgumental("Planeta de los Simbiontes", "El origen de la especie.", 90, 6,
									List.of("Mundo natal Klyntar", "Historia de los simbiontes", "Limpieza de la Colmena"),
									List.of("Venom", "Flash Thompson", "Carnage", "Knull", "Dios de los Simbiontes")),
							new ArcoArgumental("Rey de la Colmena", "El ascenso de Eddie Brock.", 150, 12,
									List.of("Despertar de Knull", "Guerra de los Simbiontes", "Eddie como Rey", "Nuevo orden"),
									List.of("Venom", "Dylan Brock", "Sleeper", "Knull", "Capitán América", "Spider-Man")),
							new ArcoArgumental("Venom: El fin", "La última defensa de la Tierra.", 100, 7,
									List.of("Invasión Knull", "Sacrificio del Rey", "Legado del simbionte"),
									List.of("Venom", "Dylan Brock", "Sleeper", "Knull", "Spider-Man", "Muerte"))
					),
					"Venom: 'Somos Venom.'"),

			new Personaje("ant-man", "Scott Lang", "Ant-Man",
					"El ladrón reformado que se encoge al tamaño de una hormiga pero golpea con la fuerza de un gigante.",
					"Marvel 616", "Vengadores, Guardianes de la Galaxia, Thunderbolts", 1962, 8.9, 1876,
					"https://static.wikia.nocookie.net/marveldatabase/images/7/7c/Astonishing_Ant-Man_Vol_1_10_Mighty_Men_of_Marvel_Cancelled_Variant_Textless.jpg/revision/latest/scale-to-width-down/400?cb=20160319233924", "tecnologico", "Épico",
					"Stan Lee, Larry Lieber, Jack Kirby", "Vengador / Ladrón reformado / Padre",
					"Tras robar el traje de Hank Pym, Scott Lang se convierte en Ant-Man y lucha por redimirse y proteger a su hija.",
					"Noviembre 2026",
					List.of("Cambio de tamaño", "Comunicación con insectos", "Fuerza proporcional", "Traje Pym", "Regulador de tamaño"),
					List.of("Ladrón experto", "Ingeniero eléctrico", "Piloto", "Padre dedicado"),
					List.of("Vengadores", "Guardianes de la Galaxia", "Thunderbolts", "Fundación Futuro"),
					List.of("Avispa", "Hank Pym", "Cassie Lang", "Hawkeye", "Capitán América"),
					List.of(
							new ArcoArgumental("El ladrón que se encogió", "El origen de Scott Lang como Ant-Man.", 45, 3,
									List.of("Robo del traje", "Primera misión", "Redención"),
									List.of("Scott Lang", "Hank Pym", "Hope van Dyne", "Darren Cross")),
							new ArcoArgumental("El hombre hormiga y la avispa", "La búsqueda de Janet van Dyne.", 120, 6,
									List.of("Reino Cuántico", "Rescate de Janet", "Fantasmas del pasado"),
									List.of("Scott Lang", "Hope van Dyne", "Hank Pym", "Janet van Dyne", "Fantasma")),
							new ArcoArgumental("Endgame", "El viaje en el tiempo para salvar al universo.", 150, 8,
									List.of("Máquina del tiempo", "Piedras del Infinito", "Sacrificio de Natasha"),
									List.of("Scott Lang", "Tony Stark", "Steve Rogers", "Natasha Romanoff", "Thor")),
							new ArcoArgumental("Quantumania", "El Reino Cuántico y Kang el Conquistador.", 140, 7,
									List.of("Reino Cuántico", "Encuentro con Kang", "Resistencia"),
									List.of("Scott Lang", "Cassie Lang", "Hope van Dyne", "Kang el Conquistador", "MODOK"))
					),
					"Scott Lang: 'Mira hacia el futuro, no hacia el pasado.'")
	);

	public List<Personaje> listar() {
		return personajes;
	}

	public List<Personaje> buscar(String universo, String texto) {
		String universoBuscado = (universo == null) ? "" : universo.trim();
		String textoBuscado = normalizar((texto == null) ? "" : texto.trim());
		return personajes.stream()
			.filter(p -> universoBuscado.isEmpty() || p.universo().equalsIgnoreCase(universoBuscado))
			.filter(p -> textoBuscado.isEmpty() || normalizar(contenido(p)).contains(textoBuscado))
			.toList();
	}

	public List<Personaje> listarPorUniverso(String universo) {
		return buscar(universo, null);
	}

	public Personaje buscarPorSlug(String slug) {
		return personajes.stream()
			.filter(p -> p.slug().equals(slug))
			.findFirst()
			.orElseThrow(() -> new PersonajeNoEncontradoException(slug));
	}

	public List<String> universos() {
		return personajes.stream().map(Personaje::universo).distinct().toList();
	}

	public List<Personaje> destacados() {
		return personajes.stream().limit(3).toList();
	}

	public Estadisticas estadisticas() {
		int apariciones = personajes.stream().mapToInt(Personaje::apariciones).sum();
		double popularidad = personajes.stream().mapToDouble(Personaje::popularidad).average().orElse(0);
		return new Estadisticas(personajes.size(), apariciones, popularidad);
	}

	private String contenido(Personaje p) {
		String arcos = String.join(" ", p.arcos().stream().map(ArcoArgumental::titulo).toList());
		return String.join(" ", p.nombre(), p.alias(), p.descripcion(), p.universo(), p.afiliacion(),
				String.join(" ", p.poderes()), String.join(" ", p.habilidades()), String.join(" ", p.equipos()),
				String.join(" ", p.aliados()), arcos);
	}

	private String normalizar(String valor) {
		String sinAcentos = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
		return sinAcentos.toLowerCase(Locale.ROOT);
	}

}
