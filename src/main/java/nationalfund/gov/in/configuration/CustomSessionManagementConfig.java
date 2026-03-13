package nationalfund.gov.in.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.session.HttpSessionEventPublisher;
import org.springframework.security.web.session.SessionManagementFilter;

public class CustomSessionManagementConfig {
	 // Register the session registry to manage active sessions
    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    // Custom session management filter to handle expired sessions
    @Bean
    public SessionManagementFilter sessionManagementFilter(SessionRegistry sessionRegistry) {
        return new SessionManagementFilter((SecurityContextRepository) sessionRegistry);
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }
}
