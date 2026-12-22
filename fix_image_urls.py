import re

with open(r'C:\Users\LENOVO\Documents\Proyecto predeterminado\src\main\java\com\example\javatesting\personaje\PersonajeService.java', 'r', encoding='utf-8') as f:
    content = f.read()

# Replace all remaining cdn.marvel.com URLs with wikia URLs
replacements = {
    'https://cdn.marvel.com/content/1x/hulk.png': 'https://static.wikia.nocookie.net/marveldatabase/images/7/7d/Hulk_Bruce_Banner.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/black-widow.png': 'https://static.wikia.nocookie.net/marveldatabase/images/6/62/Black_Widow_Natasha_Romanoff.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/wolverine.png': 'https://static.wikia.nocookie.net/marveldatabase/images/1/1c/Wolverine_James_Howlett.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/doctor-strange.png': 'https://static.wikia.nocookie.net/marveldatabase/images/4/4f/Doctor_Strange_Stephen_Strange.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/scarlet-witch.png': 'https://static.wikia.nocookie.net/marveldatabase/images/d/d9/Scarlet_Witch_Wanda_Maximoff.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/deadpool.png': 'https://static.wikia.nocookie.net/marveldatabase/images/2/2f/Deadpool_Wade_Wilson.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/captain-marvel.png': 'https://static.wikia.nocookie.net/marveldatabase/images/b/b0/Captain_Marvel_Carol_Danvers.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/black-panther.png': 'https://static.wikia.nocookie.net/marveldatabase/images/6/6c/Black_Panther_T%27Challa.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/storm.png': 'https://static.wikia.nocookie.net/marveldatabase/images/8/8c/Storm_Ororo_Munroe.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/gamora.png': 'https://static.wikia.nocookie.net/marveldatabase/images/0/0e/Gamora_Zen_Whoberi_Ben_Titan.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/rocket-raccoon.png': 'https://static.wikia.nocookie.net/marveldatabase/images/7/7a/Rocket_Raccoon.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/groot.png': 'https://static.wikia.nocookie.net/marveldatabase/images/8/88/Groot.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/venom.png': 'https://static.wikia.nocookie.net/marveldatabase/images/b/b9/Venom_Eddie_Brock.png/revision/latest/scale-to-width-down/250',
    'https://cdn.marvel.com/content/1x/ant-man.png': 'https://static.wikia.nocookie.net/marveldatabase/images/2/2f/Ant-Man_Scott_Lang.png/revision/latest/scale-to-width-down/250',
}

for old, new in replacements.items():
    content = content.replace(old, new)

with open(r'C:\Users\LENOVO\Documents\Proyecto predeterminado\src\main\java\com\example\javatesting\personaje\PersonajeService.java', 'w', encoding='utf-8') as f:
    f.write(content)

print("Done")
