package com.videojuegos.config;

import com.videojuegos.model.Videojuego;
import com.videojuegos.repository.VideojuegoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner initDatabase(VideojuegoRepository repository) {
        return args -> {
            // Verificar si ya hay datos
            if (repository.count() == 0) {
                logger.info("Inicializando base de datos con datos de ejemplo...");

                // Crear videojuegos de ejemplo
                repository.save(new Videojuego(
                        "The Legend of Zelda: Breath of the Wild",
                        "Aventura",
                        "Nintendo Switch",
                        new BigDecimal("59.99"),
                        LocalDate.of(2017, 3, 3),
                        50
                ));

                repository.save(new Videojuego(
                        "Super Mario Odyssey",
                        "Plataformas",
                        "Nintendo Switch",
                        new BigDecimal("59.99"),
                        LocalDate.of(2017, 10, 27),
                        45
                ));

                repository.save(new Videojuego(
                        "The Witcher 3: Wild Hunt",
                        "RPG",
                        "PC",
                        new BigDecimal("39.99"),
                        LocalDate.of(2015, 5, 19),
                        30
                ));

                repository.save(new Videojuego(
                        "Red Dead Redemption 2",
                        "Acción-Aventura",
                        "PlayStation 4",
                        new BigDecimal("59.99"),
                        LocalDate.of(2018, 10, 26),
                        40
                ));

                repository.save(new Videojuego(
                        "Cyberpunk 2077",
                        "RPG",
                        "PC",
                        new BigDecimal("49.99"),
                        LocalDate.of(2020, 12, 10),
                        25
                ));

                repository.save(new Videojuego(
                        "God of War",
                        "Acción-Aventura",
                        "PlayStation 4",
                        new BigDecimal("39.99"),
                        LocalDate.of(2018, 4, 20),
                        35
                ));

                repository.save(new Videojuego(
                        "Minecraft",
                        "Sandbox",
                        "PC",
                        new BigDecimal("26.95"),
                        LocalDate.of(2011, 11, 18),
                        100
                ));

                repository.save(new Videojuego(
                        "Grand Theft Auto V",
                        "Acción-Aventura",
                        "PC",
                        new BigDecimal("29.99"),
                        LocalDate.of(2013, 9, 17),
                        60
                ));

                repository.save(new Videojuego(
                        "Elden Ring",
                        "RPG",
                        "PC",
                        new BigDecimal("59.99"),
                        LocalDate.of(2022, 2, 25),
                        20
                ));

                repository.save(new Videojuego(
                        "Hollow Knight",
                        "Metroidvania",
                        "Nintendo Switch",
                        new BigDecimal("14.99"),
                        LocalDate.of(2017, 2, 24),
                        15
                ));

                logger.info("Base de datos inicializada con {} videojuegos", repository.count());
            } else {
                logger.info("La base de datos ya contiene {} videojuegos", repository.count());
            }
        };
    }
}

