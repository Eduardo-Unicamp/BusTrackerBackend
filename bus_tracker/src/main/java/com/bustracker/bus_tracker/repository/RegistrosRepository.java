package com.bustracker.bus_tracker.repository;

import com.bustracker.bus_tracker.entity.Registro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface RegistrosRepository extends JpaRepository<Registro, UUID> {
    List<Registro> findByMeasuringDateAfter( LocalDateTime measuringDateAfter);
    Integer countDistinctSenderIdByBusRouteAndMeasuringDateAfter(String busRoute, LocalDateTime dataCorte);
    


}
