package com.bustracker.bus_tracker.repository;

import com.bustracker.bus_tracker.entity.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RegistrosRepository extends JpaRepository<Registro, UUID> {
}
