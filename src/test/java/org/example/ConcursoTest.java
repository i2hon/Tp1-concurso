package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
public class ConcursoTest {
    // el participante se inscribe al cuncurso 1 dia despues de aver avierto las iscripciones
    @Test
    void participanteSeInscribe()throws Exception{
        Concurso concurso = new Concurso(
                LocalDate.now().minusDays(1),
                LocalDate.now().plusDays(5));

        Participante p = new Participante("Juan","Perez",1234);
        concurso.registrarConcursante(p);

        //comprueba si al participante se inscribio al concurso corectamente
        assertTrue(concurso.getConcursantes().contains(p));
    }

    //el partisipante se iscribe el dia que se abrieron las iscripciones
    @Test
    void participanteSeInscribePrimerDia()throws Exception{
        Concurso concurso = new Concurso(
                LocalDate.now(),
                LocalDate.now().plusDays(3));

        Participante p = new Participante("Juan","Perez",1234);

        concurso.registrarConcursante(p);

        //comprueba si al participante se inscribio al concurso corectamente
        assertTrue(concurso.getConcursantes().contains(p));

        //comprueba si al participante se le acignaron los 10 puntos
        assertEquals(10, p.getPuntaje());
    }

    //el partisipante se iscribe en el concurso pero ya esta cerrada las iscripciones
    @Test
    void participanteSeInscribeEnDiaInvalido() throws Exception {
            Concurso concurso = new Concurso(
                    LocalDate.now().minusDays(4),
                    LocalDate.now().minusDays(3));

            Participante p = new Participante("Juan","Perez",1234);

            //verifica que inscribirse fuera de fecha lanza excepció
            assertThrows(IllegalStateException.class, () -> {
                concurso.registrarConcursante(p);
            });
    }
    @Test
    void participanteYaRegistrado() throws Exception {
        Concurso concurso = new Concurso(
                LocalDate.now(),
                LocalDate.now().plusDays(3));

        Participante p = new Participante("Juan","Perez",1234);

        concurso.registrarConcursante(p);

        assertThrows(IllegalStateException.class, () -> {
            concurso.registrarConcursante(p);
        });
    }

    @Test
    void fechaInscripcionInvalida() {
        assertThrows(Exception.class, () -> {
            new Concurso(
                    LocalDate.now().plusDays(5),
                    LocalDate.now());
        });
    }

    @Test
    void dniInvalido() {
        assertThrows(IllegalStateException.class, () -> {
            new Participante("Juan","Perez",-5);
        });
    }
    @Test
    void puntuacionInvalida() {
        Participante p = new Participante("Juan","Perez",1234);

        assertThrows(IllegalStateException.class, () -> {
            p.sumarPuntuacion(0);
        });
        assertThrows(IllegalStateException.class, () -> {
            p.sumarPuntuacion(-12);
        });
    }
    @Test
    void participanteQueNoExiste()throws Exception{
        Participante p1 = new Participante("Juan","Perez",1234);
        Participante p2 = new Participante("Carlos","Menendes",5334);
        //comprieba que los 2 concursantes son diferentes
        assertFalse(p1.equals(p2));

    }
}
