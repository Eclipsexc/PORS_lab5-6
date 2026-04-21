package dev.honcharov.versioning;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class FlywayConfig {

    @Bean
    public Flyway flywayShipment(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas("SHIPMENT_SCHEMA")
                .locations("classpath:db/migration/shipment")
                .baselineOnMigrate(true)
                .load();
        flyway.migrate();
        return flyway;
    }

    @Bean
    public Flyway flywayWarehouse(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas("WAREHOUSE_SCHEMA")
                .locations("classpath:db/migration/warehouse")
                .baselineOnMigrate(true)
                .load();
        flyway.migrate();
        return flyway;
    }

    @Bean
    public Flyway flywayRouting(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas("ROUTING_SCHEMA")
                .locations("classpath:db/migration/routing")
                .baselineOnMigrate(true)
                .load();
        flyway.migrate();
        return flyway;
    }

    @Bean
    public Flyway flywayTracking(DataSource dataSource) {
        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas("TRACKING_SCHEMA")
                .locations("classpath:db/migration/tracking")
                .baselineOnMigrate(true)
                .load();
        flyway.migrate();
        return flyway;
    }
}
