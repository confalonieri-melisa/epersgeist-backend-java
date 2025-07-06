package ar.edu.unq.epersgeist.configuration.index;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.ravendb.client.documents.indexes.AbstractIndexCreationTask;

public class EventoPorTipo extends AbstractIndexCreationTask  {
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Resultado {
        private String realidadId;
        private String tipo;
        private Integer count;

    }

    public EventoPorTipo() {
        map = """
            from realidad in docs.RealidadParalelas
            from evento in realidad.eventos
            select new {
                realidadId = realidad.Id,
                tipo = evento.tipo,
                count=1
            }
        """;

        reduce = """
            from resultado in resultados
            group resultado by new { resultado.realidadId, resultado.tipo } into r
            select new {
                realidadId = r.Key.realidadId,
                tipo = r.Key.tipo,
                count = r.Sum(x=>x.count)
            }
        """;
    }
}
