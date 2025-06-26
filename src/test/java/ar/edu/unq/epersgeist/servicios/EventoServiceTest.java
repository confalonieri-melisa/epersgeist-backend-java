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

    private Evento eventoConectar;
    private Evento eventoExorcizar;

    @BeforeEach
    public void setUp() {
        eventoConectar = new EventoConectar(TipoEvento.WHATIF, 1L, 2L);
        eventoService.crear(eventoConectar);

        eventoExorcizar = new EventoExorcizar(TipoEvento.WHATIF, 1L, 2L, 5);
        eventoService.crear(eventoExorcizar);
    }

    @Test
    public void testCrearEvento() {
        Evento nuevoEventoConectar = new EventoConectar(TipoEvento.WHATIF, 3L, 4L);
        eventoService.crear(nuevoEventoConectar);

        Evento recuperado = eventoService.recuperar(nuevoEventoConectar.getId());

        assertEquals(nuevoEventoConectar.getTipo(), recuperado.getTipo());
    }

    @Test
    public void testRecuperarEvento() {
        Evento recuperado = eventoService.recuperar(eventoConectar.getId());

        assertEquals(eventoConectar.getTipo(), recuperado.getTipo());
    }

    @Test
    void testRecuperarEventoInexistente() {
        String id = "nonExistentId";

        assertThrows(EventoNoEncontradoException.class, () -> {
            eventoService.recuperar(id);
        });
    }

    //@Test
    void testRecuperarTodosLosEventos() {
        var todosLosEventos = eventoService.recuperarTodos();

        assertEquals(2, todosLosEventos.size());
    }

    @Test
    void eliminarEvento() {
        eventoService.eliminar(eventoConectar.getId());

        assertThrows(EventoNoEncontradoException.class, () -> {
            eventoService.recuperar(eventoConectar.getId());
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
