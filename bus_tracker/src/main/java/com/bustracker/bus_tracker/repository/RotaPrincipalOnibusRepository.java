package com.bustracker.bus_tracker.repository;
import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RotaPrincipalOnibusRepository extends JpaRepository<RotaPrincipalOnibus, Long> {
    // Retorna true se o ponto do GPS estiver a menos de X metros do caminho salvo
    @Query(value = "SELECT COUNT(*) > 0 FROM rota_principal_onibus rpo " +
            "WHERE rpo.nome_rota = :nomeRota " +
            "AND ST_DWithin(CAST(:pontoUsuario AS geography), CAST(rpo.caminho AS geography), :raioMetros)",
            nativeQuery = true)
    boolean closerThanLimitToRoute(
            @Param("pontoUsuario") Point pontoUsuario,
            @Param("nomeRota") String nomeRota,
            @Param("raioMetros") double raioMetros
    );

    RotaPrincipalOnibus findByNomeRota(String nomeRota);

}
