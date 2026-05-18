package com.bustracker.bus_tracker.useCases;

import com.bustracker.bus_tracker.service.BusLocationProcessor;
import com.bustracker.bus_tracker.BusTrackerDTO;
import com.bustracker.bus_tracker.entity.Registro;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import com.bustracker.bus_tracker.repository.RegistrosRepository;
import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import com.bustracker.bus_tracker.service.BusLocationProcessor;
import com.bustracker.bus_tracker.util.GpsUtil;
import org.locationtech.jts.geom.Point;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GetBusInfoUseCase {
    @Autowired
    private BusLocationProcessor busLocationProcessor;


    public BusTrackerDTO execute(){

        BusTrackerDTO response = busLocationProcessor.defineBusLocation();
        return response;

    }
}
