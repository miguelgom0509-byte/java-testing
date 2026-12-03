package com.example.javatesting.curso;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CursoNoEncontradoException extends RuntimeException {

	public CursoNoEncontradoException(String slug) {
		super("No existe el curso con slug " + slug);
	}

}
