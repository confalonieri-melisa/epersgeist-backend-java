package ar.edu.unq.epersgeist.servicios;

import ar.edu.unq.epersgeist.exception.EventoNoEncontradoException;
import ar.edu.unq.epersgeist.modelo.*;
import ar.edu.unq.epersgeist.testService.TestServiceConfig;
import ar.edu.unq.epersgeist.testService.TestServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Import(TestServiceConfig.class)
public class EventoServiceTest {
    @Autowired
    private EventoService eventoService;
    @Autowired
    private TestServiceImpl testService;

    private Evento eventoDominar;

    @BeforeEach
    public void setUp() {
        eventoDominar = Evento.builder().tipo("TRIGGER").dominadoId(1L).dominanteId(2L).build();
        eventoService.crear(eventoDominar);
    }

    @Test
    public void testCrearEvento() {
        Evento eventoDominar = Evento.builder().tipo("TRIGGER").dominadoId(3L).dominanteId(4L).build();
        eventoService.crear(eventoDominar);

        Evento recuperado = eventoService.recuperar(eventoDominar.getId());

        assertEquals(eventoDominar.getTipo(), recuperado.getTipo());
    }

    @Test
    public void testRecuperarEvento() {
        Evento recuperado = eventoService.recuperar(eventoDominar.getId());

        assertEquals(eventoDominar.getTipo(), recuperado.getTipo());
    }

    @Test
    void testRecuperarEventoInexistente() {
        String id = "nonExistentId";

        assertThrows(EventoNoEncontradoException.class, () -> {
            eventoService.recuperar(id);
        });
    }

    @Test
    void testActualizarEvento() {
        eventoDominar.setNombreDominado("Git");
        eventoService.actualizar(eventoDominar);

        Evento actualizado = eventoService.recuperar(eventoDominar.getId());

        assertEquals("Git", actualizado.getNombreDominado());
    }

    @Test
    void testRecuperarTodosLosEventos() {
        var todosLosEventos = eventoService.recuperarTodos();

        assertEquals(1, todosLosEventos.size());
    }

    @Test
    void eliminarEvento() {
        eventoService.eliminar(eventoDominar.getId());

        assertThrows(EventoNoEncontradoException.class, () -> {
            eventoService.recuperar(eventoDominar.getId());
        });
    }

    @Test
    void testEliminarEventoInexistente() {
        String id = "nonExistentId";

        assertThrows(EventoNoEncontradoException.class, () -> {
            eventoService.eliminar(id);
        });
    }

    @AfterEach
    void cleanUp() {
        testService.cleanUp();
    }
}
