package com.bustracker.bus_tracker.useCases;


import com.bustracker.bus_tracker.BusTrackerDTO;
import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import org.locationtech.jts.geom.Point;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GetBusInfoUseCase {
    @Autowired
    private RegistrosRepository repository;


    @Autowired
    private RotaPrincipalOnibusRepository rotaPrincipalOnibusRepository;

    public BusTrackerDTO execute(){
        BusTrackerDTO resultDTO = new BusTrackerDTO();
        //-----------------------
        //logica de processamento
        //  Define o tempo de corte ( dados dos últimos 2 minutos)
        LocalDateTime doisMinutosAtras = LocalDateTime.now().minusMinutes(2);
        // Busca no banco
        List<Registro> registrosRecentes = repository.findByMeasuringDateAfter(doisMinutosAtras);

        if (registrosRecentes.isEmpty()) {
            return null;
        }
        //em um dado intervalo minimo pega o dado que se repete mais
        //por ex 3 pessoas mandaram uma loc e 1 mandou uma diferente

        //checa se o ponto tá a menos de X metros da rota
        double maxDistance = 30.0;
        String rota = "principal";
        for(Registro registro:registrosRecentes) {
            Point location = registro.getLocalizacao();
            boolean closeToRoute = rotaPrincipalOnibusRepository.closerThanLimitToRoute(location,rota,maxDistance);
            if(closeToRoute){
                //montar lista ou algo assim de dados validos
            }
        }

        //função defineOficialLocation baseada em uma lista de dados dos ultimos x segundos
        //talvez: pra cada Quanta ve se tem info,se tem ve se ela faz sentido,
        // se tem mtas faz algo() pra definir a oficial
        //futuramente pensar em alguma suavização da rota talvez pensar em aceleração seila
        //ainda tem que substituir lat lon por ponto em tudo




        //-----------------------



        return resultDTO;
    }
}
