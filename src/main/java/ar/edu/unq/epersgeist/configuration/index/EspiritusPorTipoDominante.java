package ar.edu.unq.epersgeist.configuration.index;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.ravendb.client.documents.indexes.AbstractIndexCreationTask;

public class EspiritusPorTipoDominante extends AbstractIndexCreationTask {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor
    public static class Resultado {
        private String realidadId;
        private String tipoDominante;
        private Integer count;

    }

    public EspiritusPorTipoDominante() {
        map = """
            from realidad in docs.RealidadParalelas
            from espiritu in realidad.espiritus
            where espiritu.tipoDominante != null
            select new {
                realidadId = realidad.Id,
                tipoDominante = espiritu.tipoDominante,
                count=1
            }
        """;

        reduce = """
            from resultado in resultados
            group resultado by new { resultado.realidadId, resultado.tipoDominante } into r
            select new {
                realidadId = r.Key.realidadId,
                tipoDominante = r.Key.tipoDominante,
                count = r.Sum(x=>x.count)
            }
        """;
    }
}
