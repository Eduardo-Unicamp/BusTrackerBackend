package com.bustracker.bus_tracker.useCases;


import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistroDadosUseCase {
    @Autowired
    private RegistrosRepository registrosRepository;

    public Registro execute(Registro registro){

        if(registro.getLatitude()==null
                ||registro.getLongitude()==null ||registro.getSenderId()==null ){
            throw new IllegalArgumentException("Alguns campos obrigatórios não foram preenchidos!");
        }
        
        
        registro =registrosRepository.save(registro);
        return registro;
    }
}
