import re

with open(r'C:\Users\LENOVO\Documents\Proyecto predeterminado\src\main\java\com\example\javatesting\personaje\PersonajeService.java', 'r', encoding='utf-8') as f:
    content = f.read()

# Fix universe for characters that should not be "Marvel 616"
replacements = [
    # Storm -> Mutante
    ('new Personaje("storm", "Ororo Munroe", "Tormenta",\n\t\t\t\t\t"La diosa del clima, reina de Wakanda, líder de los X-Men y una de las mutantes más poderosas del planeta.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("storm", "Ororo Munroe", "Tormenta",\n\t\t\t\t\t"La diosa del clima, reina de Wakanda, líder de los X-Men y una de las mutantes más poderosas del planeta.",\n\t\t\t\t\t"Mutante",'),
    
    # Wolverine -> Mutante
    ('new Personaje("wolverine", "James Howlett / Logan", "Lobezno",\n\t\t\t\t\t"El mutante indestructible con garras de adamantium, factor de curación y siglos de historia.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("wolverine", "James Howlett / Logan", "Lobezno",\n\t\t\t\t\t"El mutante indestructible con garras de adamantium, factor de curación y siglos de historia.",\n\t\t\t\t\t"Mutante",'),
    
    # Scarlet Witch -> Mutante
    ('new Personaje("scarlet-witch", "Wanda Maximoff", "Bruja Escarlata",\n\t\t\t\t\t"La mutante alteradora de realidad, hija de Magneto, capaz de reescribir el universo con un pensamiento.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("scarlet-witch", "Wanda Maximoff", "Bruja Escarlata",\n\t\t\t\t\t"La mutante alteradora de realidad, hija de Magneto, capaz de reescribir el universo con un pensamiento.",\n\t\t\t\t\t"Mutante",'),
    
    # Deadpool -> Mutante
    ('new Personaje("deadpool", "Wade Wilson", "Deadpool",\n\t\t\t\t\t"El mercenario bocazas con factor de curación, cuarta pared rota y chimichangas infinitas.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("deadpool", "Wade Wilson", "Deadpool",\n\t\t\t\t\t"El mercenario bocazas con factor de curación, cuarta pared rota y chimichangas infinitas.",\n\t\t\t\t\t"Mutante",'),
    
    # Gamora -> Cosmico
    ('new Personaje("gamora", "Gamora Zen Whoberi Ben Titan", "La mujer más letal de la galaxia",\n\t\t\t\t\t"La última de su especie, adoptada por Thanos y entrenada como arma viviente, ahora Guardiana de la Galaxia.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("gamora", "Gamora Zen Whoberi Ben Titan", "La mujer más letal de la galaxia",\n\t\t\t\t\t"La última de su especie, adoptada por Thanos y entrenada como arma viviente, ahora Guardiana de la Galaxia.",\n\t\t\t\t\t"Cosmico",'),
    
    # Rocket Raccoon -> Cosmico
    ('new Personaje("rocket-raccoon", "Subject 89P13", "Rocket Raccoon",\n\t\t\t\t\t"El mapache genéticamente modificado, maestro en armas, táctica y pilotaje, con un corazón más grande de lo que admite.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("rocket-raccoon", "Subject 89P13", "Rocket Raccoon",\n\t\t\t\t\t"El mapache genéticamente modificado, maestro en armas, táctica y pilotaje, con un corazón más grande de lo que admite.",\n\t\t\t\t\t"Cosmico",'),
    
    # Groot -> Cosmico
    ('new Personaje("groot", "Groot", "Groot",\n\t\t\t\t\t"La flora colosal de Planeta X, cuyo vocabulario se limita a \'Yo soy Groot\' pero cuyo corazón no tiene límites.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("groot", "Groot", "Groot",\n\t\t\t\t\t"La flora colosal de Planeta X, cuyo vocabulario se limita a \'Yo soy Groot\' pero cuyo corazón no tiene límites.",\n\t\t\t\t\t"Cosmico",'),
    
    # Venom -> Simbionte
    ('new Personaje("venom", "Eddie Brock / Simbionte", "Venom",\n\t\t\t\t\t"El protector letal: periodista caído fusionado con un simbionte alienígena, anti-héroe letal de San Francisco.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("venom", "Eddie Brock / Simbionte", "Venom",\n\t\t\t\t\t"El protector letal: periodista caído fusionado con un simbionte alienígena, anti-héroe letal de San Francisco.",\n\t\t\t\t\t"Simbionte",'),
    
    # Doctor Strange -> Mistico
    ('new Personaje("doctor-strange", "Stephen Strange", "Doctor Extraño",\n\t\t\t\t\t"El neurocirujano arrogante que se convirtió en Hechicero Supremo y defensor de la realidad.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("doctor-strange", "Stephen Strange", "Doctor Extraño",\n\t\t\t\t\t"El neurocirujano arrogante que se convirtió en Hechicero Supremo y defensor de la realidad.",\n\t\t\t\t\t"Mistico",'),
    
    # Captain Marvel -> Cosmico
    ('new Personaje("captain-marvel", "Carol Danvers", "Capitana Marvel",\n\t\t\t\t\t"La piloto de la Fuerza Aérea convertida en heroína cósmica con el poder de una estrella.",\n\t\t\t\t\t"Marvel 616",', 
     'new Personaje("captain-marvel", "Carol Danvers", "Capitana Marvel",\n\t\t\t\t\t"La piloto de la Fuerza Aérea convertida en heroína cósmica con el poder de una estrella.",\n\t\t\t\t\t"Cosmico",'),
]

for old, new in replacements:
    content = content.replace(old, new)

# Add Ant-Man as 18th character
ant_man = '''
		new Personaje("ant-man", "Scott Lang", "Ant-Man",
				"El ladrón reformado que se encoge al tamaño de una hormiga pero golpea con la fuerza de un gigante.",
				"Marvel 616", "Vengadores, Guardianes de la Galaxia, Thunderbolts", 1962, 8.9, 1876,
				"https://cdn.marvel.com/content/1x/ant-man.png", "tecnologico", "Épico",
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
				"Scott Lang: 'Mira hacia el futuro, no hacia el pasado.'"),

'''

# Find the last Personaje entry and add ant-man after it
# Find the venom entry and add ant-man after it
venom_end = content.rfind('new Personaje("venom"')
if venom_end != -1:
    # Find the end of the venom entry (the closing ))), )
    # We'll insert after the venom entry's closing brace
    insert_pos = content.find('),\n', content.rfind('"Scott Lang:'))  # Find after the last character description
    if insert_pos == -1:
        # Try another approach - find the end of the list
        insert_pos = content.rfind(');')  # End of the list
        if insert_pos != -1:
            content = content[:insert_pos] + ant_man + content[insert_pos:]

with open(r'C:\Users\LENOVO\Documents\Proyecto predeterminado\src\main\java\com\example\javatesting\personaje\PersonajeService.java', 'w', encoding='utf-8') as f:
    f.write(content)

print("Done")
