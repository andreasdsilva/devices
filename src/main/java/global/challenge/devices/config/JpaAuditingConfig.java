package global.challenge.devices.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Configuration class to enable JPA Auditing.
 * Activates @CreatedDate and @LastModifiedDate annotations.
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
}
