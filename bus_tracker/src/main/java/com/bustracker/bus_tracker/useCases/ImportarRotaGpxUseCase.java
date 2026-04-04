package com.bustracker.bus_tracker.useCases;

import com.bustracker.bus_tracker.entity.RotaPrincipalOnibus;
import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import com.bustracker.bus_tracker.util.GpxParserUtil;
import org.locationtech.jts.geom.LineString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ImportarRotaGpxUseCase {

    @Autowired
    private RotaPrincipalOnibusRepository repository;

    public String execute(String caminhoAbsolutoArquivo, String nomeDaRota) {
        try {
            // 1. Usa a sua ferramenta Utils para extrair a matemática do arquivo
            LineString linhaEspacial = GpxParserUtil.extrairLinhaDoGpx(caminhoAbsolutoArquivo);

            // 2. Monta a entidade
            RotaPrincipalOnibus rotaPrincipalOnibus = new RotaPrincipalOnibus();
            rotaPrincipalOnibus.setNomeRota(nomeDaRota);
            rotaPrincipalOnibus.setCaminho(linhaEspacial);

            // 3. Salva no banco
            repository.save(rotaPrincipalOnibus);

            return "Sucesso! Rota '" + nomeDaRota + "' importada com " + linhaEspacial.getNumPoints() + " pontos.";

        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar o arquivo GPX: " + e.getMessage());
        }
    }
}