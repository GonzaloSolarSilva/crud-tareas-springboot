package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void deberiaCrearTareaCorrectamenteConEstadoPendiente() {
		Tarea nuevaTarea = new Tarea();

		nuevaTarea.setTitulo("Implementar seguridad en la API");
		nuevaTarea.setDescripcion("Configurar Spring Security para proteger los endpoints");
		nuevaTarea.setCompletada(false);

		assertNotNull(nuevaTarea.getTitulo(), "El título de la tarea no debería ser nulo");
		assertEquals("Implementar seguridad en la API", nuevaTarea.getTitulo());
		assertFalse(nuevaTarea.isCompletada(), "Una tarea nueva debería crearse con estado pendiente (false)");
	}
}