package ar.edu.unq.epersgeist.servicios.impl;

import ar.edu.unq.epersgeist.modelo.ClosenessResult;
import ar.edu.unq.epersgeist.persistencia.dao.UbicacionNeoDAO;
import ar.edu.unq.epersgeist.servicios.DataService;
import jakarta.transaction.Transactional;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional
@Service
public class DataServiceImpl implements DataService {
    UbicacionNeoDAO ubicacionNeoDAO;

    public DataServiceImpl(UbicacionNeoDAO ubicacionNeoDAO) {
        this.ubicacionNeoDAO = ubicacionNeoDAO;
    }

    @Override
    public void crear100Ubicaciones() {
        ubicacionNeoDAO.cargar100Ubicaciones();
    }

    @Override
    public void conectar100ubicacionesA10UbicacionesAleatorias() {
        for (int i = 0; i < 100; i++) {
            conectarHardcodeadoA10Ubicaciones(Long.valueOf(i));
        }
    }

    private void conectarHardcodeadoA10Ubicaciones(Long idOrigen) {
        for (int i = 0; i < 10; i++) {
            var idDestinoRand = RandomUtils.nextLong(0, 100);
            if (idDestinoRand != idOrigen) {
                ubicacionNeoDAO.conectar(idOrigen, idDestinoRand);
            }
        }
    }
    //cargar en sql 100 ubicaciones
    //tomar el id de la primera

    //creo las 100 en neo emepzando en ese id, temrinadno en id+100
    // 0=id y 100 = id+100
}
