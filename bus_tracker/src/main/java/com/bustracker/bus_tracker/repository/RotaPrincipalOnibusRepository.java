package com.bustracker.bus_tracker.repository;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RotaPrincipalOnibusRepository extends JpaRepository<RotaPrincipalOnibus, Long> {

}
