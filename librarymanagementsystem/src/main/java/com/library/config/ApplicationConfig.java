package com.library.config;

import com.library.observer.NotificationObserver;
import com.library.observer.ReservationSubject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import lombok.extern.slf4j.Slf4j;

/**
 * Spring configuration class for application-wide bean definitions.
 * Demonstrates dependency injection and component configuration.
 */
@Slf4j
@Configuration
public class ApplicationConfig {
    
    /**
     * Configure ReservationSubject bean and attach observers.
     */
    @Bean
    public ReservationSubject reservationSubject(NotificationObserver notificationObserver) {
        log.info("Configuring ReservationSubject bean");
        ReservationSubject subject = new ReservationSubject();
        subject.attach(notificationObserver);
        return subject;
    }
}
