package co.com.odos.onboarding.r2dbc.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "postgresql")
public class PostgresqlConnectionProperties {

    private String host;
    private int port;
    private String database;
    private String schema;
    private String username;
    private String password;
}
