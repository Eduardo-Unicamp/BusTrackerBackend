package com.bustracker.bus_tracker.service;

import com.bustracker.bus_tracker.BusTrackerDTO;
import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import com.bustracker.bus_tracker.exceptions.NoActiveFeedersException;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import com.bustracker.bus_tracker.util.GpsUtil;
import org.locationtech.jts.geom.Point;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BusLocationProcessor {

    private final double velocityThreshold = 5.0;
    private String nomeRota = "principal";
    private double maxDistance = 30.0;

    public BusLocationProcessor() {}
    @Autowired
    private RegistrosRepository repository;

    @Autowired
    private RotaPrincipalOnibusRepository rotaPrincipalOnibusRepository;

    //Função principal
    public BusTrackerDTO defineBusLocation(){
        BusTrackerDTO response = new BusTrackerDTO();

        //  Define o tempo de corte (dados dos últimos X segundos)
        LocalDateTime tempoDeCorte = LocalDateTime.now().minusSeconds(5);
        // Busca no banco
        List<Registro> registrosRecentes = repository.findByMeasuringDateAfter(tempoDeCorte);

        registrosRecentes = removedInvalidUsers(registrosRecentes);

        if (registrosRecentes.isEmpty()) {
            throw new NoActiveFeedersException();//se após a filtragem nao sobrou nenhum registro recente válido
        }

        RotaPrincipalOnibus busRoute = rotaPrincipalOnibusRepository.findByNomeRota(nomeRota);
        Point busLocation = GpsUtil.closestRoutePointToCluster(registrosRecentes, busRoute.getCaminho());

        //Montagem do objeto DTO
        response.setLatitude(busLocation.getY());
        response.setLongitude(busLocation.getX());

        Integer deviceCount = repository.countDistinctSenderIdByBusRouteAndMeasuringDateAfter("principal",tempoDeCorte);
        response.setNumberActiveFeeders(deviceCount);

        return response;
    }

    //Funções (privadas) auxiliares
    private List<Registro> removedInvalidUsers(List<Registro> registrosRecentes){

        if (registrosRecentes.isEmpty()) {
            throw new NoActiveFeedersException();//não há registros recentes
        }

        //checa se o ponto tá a menos de X metros da rota do onibus
        //se não estiver, remove ele da List
        for(int i = registrosRecentes.size()-1;i>=0;i--){
            Point location = registrosRecentes.get(i).getLocalizacao();
            boolean isCloseToRoute = rotaPrincipalOnibusRepository.closerThanLimitToRoute(location,nomeRota,maxDistance);
            if(!isCloseToRoute){
                registrosRecentes.remove(registrosRecentes.get(i));
            }
        }
        //remove pontos que estão isolados
        GpsUtil.removePointsTooFarFromCluster(registrosRecentes,100);

        //remove pontos de usuários parados ou lentos a muito tempo
        registrosRecentes = removedBelowVelocityThreshold(registrosRecentes,velocityThreshold);


        //remove pontos de usuários que estão se movendo em direções diferentes da rota

        return registrosRecentes;

    }







    private List<Registro> removedBelowVelocityThreshold(List<Registro> registrosRecentes, double velocityThreshold){
        Set<String> senderIdsUnique = new HashSet<>();
        for(Registro row:registrosRecentes){
            String senderId = row.getSenderId();
            senderIdsUnique.add(senderId);
        }
        for(String senderId:senderIdsUnique){

            double avgVelocity = registrosRecentes.stream()
                    .filter(registro -> registro.getSenderId().equals(senderId))
                    .mapToDouble(Registro::getVelocity)
                    .average()
                    .orElse(0.0);

            if(avgVelocity<velocityThreshold){
                registrosRecentes = registrosRecentes.stream()
                        .filter(registro -> !registro.getSenderId().equals(senderId))
                        .toList();
            }
            }
            return registrosRecentes;
        }

    }



