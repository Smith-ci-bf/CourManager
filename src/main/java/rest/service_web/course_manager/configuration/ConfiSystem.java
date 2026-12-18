package rest.service_web.course_manager.configuration;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ConfiSystem {

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
    
}
