(() => {
	const menu = document.getElementById('btn-menu');
	const nav = document.getElementById('nav-principal');

	const cerrarMenu = () => {
		if (!menu || !nav) {
			return;
		}
		menu.setAttribute('aria-expanded', 'false');
		menu.setAttribute('aria-label', 'Abrir menú de navegación');
		nav.classList.remove('nav-abierta');
	};

	if (menu && nav) {
		menu.addEventListener('click', (evento) => {
			evento.stopPropagation();
			const abierto = menu.getAttribute('aria-expanded') === 'true';
			menu.setAttribute('aria-expanded', String(!abierto));
			menu.setAttribute('aria-label', abierto ? 'Abrir menú de navegación' : 'Cerrar menú de navegación');
			nav.classList.toggle('nav-abierta', !abierto);
		});

		nav.addEventListener('click', (evento) => {
			if (evento.target.closest('a')) {
				cerrarMenu();
			}
		});

		document.addEventListener('click', (evento) => {
			if (!nav.contains(evento.target) && !menu.contains(evento.target)) {
				cerrarMenu();
			}
		});

		document.addEventListener('keydown', (evento) => {
			if (evento.key === 'Escape' && menu.getAttribute('aria-expanded') === 'true') {
				cerrarMenu();
				menu.focus();
			}
		});

		window.addEventListener('resize', () => {
			if (window.innerWidth > 1100) {
				cerrarMenu();
			}
		});
	}

	const compartir = document.getElementById('btn-compartir');
	if (compartir) {
		const textoOriginal = compartir.textContent;
		compartir.addEventListener('click', async () => {
			const enlace = window.location.href;
			try {
				if (navigator.share) {
					await navigator.share({ title: document.title, url: enlace });
				}
				else {
					await navigator.clipboard.writeText(enlace);
					compartir.textContent = '¡Enlace copiado!';
				}
			}
			catch (error) {
				if (error.name !== 'AbortError') {
					compartir.textContent = 'No se pudo compartir';
				}
			}
			window.setTimeout(() => {
				compartir.textContent = textoOriginal;
			}, 2000);
		});
	}
})();
