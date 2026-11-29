package com.priceradar.radarservice.configuration.db;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.db")
record DatabaseDetails(
        String driver,
        String username,
        String password,
        String database,
        int port,
        String host
) {
}
