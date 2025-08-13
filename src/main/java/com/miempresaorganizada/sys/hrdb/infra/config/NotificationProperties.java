package es.soaint.sys.notification.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "smtp")
public class NotificationProperties {
    private String host;
    private int port;
    private String username;
    private String password;
    private String from;
    private boolean tls;
}
