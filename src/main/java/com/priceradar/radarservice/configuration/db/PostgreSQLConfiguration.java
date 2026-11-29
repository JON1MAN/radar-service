package com.priceradar.radarservice.configuration.db;

import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration;

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(DatabaseDetails.class)
public class PostgreSQLConfiguration extends AbstractR2dbcConfiguration {

    private final DatabaseDetails databaseDetails;

    @Override
    @Bean
    public ConnectionFactory connectionFactory() {
        return ConnectionFactories.get(
                buildConnectionFactoryOptions()
        );
    }

    private ConnectionFactoryOptions buildConnectionFactoryOptions() {
        return ConnectionFactoryOptions.builder()
                .option(ConnectionFactoryOptions.DRIVER, databaseDetails.driver())
                .option(ConnectionFactoryOptions.HOST, databaseDetails.host())
                .option(ConnectionFactoryOptions.PORT, databaseDetails.port())
                .option(ConnectionFactoryOptions.DATABASE, databaseDetails.database())
                .option(ConnectionFactoryOptions.USER, databaseDetails.username())
                .option(ConnectionFactoryOptions.PASSWORD, databaseDetails.password())
                .build();
    }
}
