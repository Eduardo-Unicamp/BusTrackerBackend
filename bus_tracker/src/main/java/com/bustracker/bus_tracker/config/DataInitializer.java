package com.bustracker.bus_tracker.config;

import com.bustracker.bus_tracker.repository.RotaPrincipalOnibusRepository;
import com.bustracker.bus_tracker.useCases.ImportarRotaGpxUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.ResourceUtils;

import java.io.File;

@Configuration
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RotaPrincipalOnibusRepository rotaRepository;

    @Autowired
    private ImportarRotaGpxUseCase importarRotaGpxUseCase;

    @Override
    public void run(String... args) throws Exception {
        // Verifica se a tabela de rotas está vazia para não duplicar dados
        if (rotaRepository.count() == 0) {
            System.out.println(">>> Banco vazio. Iniciando importação automática da rota oficial...");

            try {
                // O Spring pega o arquivo da pasta resources e extrai o caminho absoluto dele em formato String
                File arquivoGpx = ResourceUtils.getFile("classpath:static/gpx/rotaPrincipal.gpx");
                String caminhoAbsoluto = arquivoGpx.getAbsolutePath();

                // Chama o seu UseCase passando a String exata que ele pede
                importarRotaGpxUseCase.execute(caminhoAbsoluto, "principal");

                System.out.println(">>> Rota 'principal' carregada no banco com sucesso!");
            } catch (Exception e) {
                System.err.println(">>> Erro ao carregar a rota na inicialização: " + e.getMessage());
            }
        }
    }
}