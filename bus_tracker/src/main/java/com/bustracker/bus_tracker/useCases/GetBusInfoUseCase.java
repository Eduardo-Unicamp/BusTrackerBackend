package com.bustracker.bus_tracker.useCases;


import com.bustracker.bus_tracker.BusTrackerDTO;
import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import com.bustracker.bus_tracker.util.GpsUtil;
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

    @Autowired
    private BusTrackerDTO response;

    public BusTrackerDTO execute(){
        BusTrackerDTO resultDTO = new BusTrackerDTO();
        //-----------------------
        //logica de processamento
        //  Define o tempo de corte ( dados dos últimos 2 minutos)
        LocalDateTime cincoSegundosAtras = LocalDateTime.now().minusSeconds(5);
        // Busca no banco
        List<Registro> registrosRecentes = repository.findByMeasuringDateAfter(cincoSegundosAtras);

        if (registrosRecentes.isEmpty()) {
            return null;
        }
        //em um dado intervalo minimo pega o dado que se repete mais
        //por ex 3 pessoas mandaram uma loc e 1 mandou uma diferente

        //checa se o ponto tá a menos de X metros da rota do onibus
        //se não estiver, remove ele da List
        double maxDistance = 50.0;
        String nomeRota = "principal";
        for(int i = 0;i<registrosRecentes.size();i++){
            Point location = registrosRecentes.get(i).getLocalizacao();
            boolean closeToRoute = rotaPrincipalOnibusRepository.closerThanLimitToRoute(location,nomeRota,maxDistance);
            if(!closeToRoute){
                registrosRecentes.remove(registrosRecentes.get(i));
            }
        }
        //remove pontos que estão isolados
        GpsUtil.removePointsTooFarFromCluster(registrosRecentes,100);


        RotaPrincipalOnibus busRoute = rotaPrincipalOnibusRepository.findByNomeRota(nomeRota);
        Point busLocation = GpsUtil.closestRoutePointToCluster(registrosRecentes, busRoute.getCaminho());

        //Montagem do objeto DTO
        response.setLatitude(busLocation.getY());
        response.setLongitude(busLocation.getX());

        Byte deviceCount = repository.countDistinctSenderIdByBusRouteAndMeasuringDateAfter("principal",cincoSegundosAtras);
        response.setNumberActiveFeeders(deviceCount);


        //ainda tem que substituir lat lon por ponto em varios lugares


        //função defineOficialLocation baseada em uma lista de dados dos ultimos x segundos
        //talvez: pra cada Quanta ve se tem info,se tem ve se ela faz sentido,
        // se tem mtas faz algo() pra definir a oficial
        //futuramente pensar em alguma suavização da rota talvez pensar em aceleração seila





        //-----------------------



        return resultDTO;
    }
}
