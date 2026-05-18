package com.bustracker.bus_tracker.useCases;


import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.exceptions.RequiredFieldsAreNullException;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistroDadosUseCase {
    @Autowired
    private RegistrosRepository registrosRepository;

    public Registro execute(Registro registro){

        if(registro.getLatitude()==null
                ||registro.getLongitude()==null ||registro.getSenderId()==null ){
            throw new RequiredFieldsAreNullException("Alguns campos obrigatórios não foram preenchidos!");
        }

        // 2. Prepara a fábrica (SRID 4326 = Padrão GPS)
        GeometryFactory factory = new GeometryFactory(new PrecisionModel(), 4326);

        // 3. Fabrica o ponto (Lembrete: Longitude é o eixo X, Latitude é o eixo Y)
        Point pontoPostGis = factory.createPoint(new Coordinate(registro.getLongitude(), registro.getLatitude()));

        registro.setLocalizacao(pontoPostGis);

        registro =registrosRepository.save(registro);
        return registro;
    }
}
