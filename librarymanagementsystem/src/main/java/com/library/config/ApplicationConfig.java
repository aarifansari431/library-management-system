package com.library.config;

import com.library.observer.NotificationObserver;
import com.library.observer.ReservationSubject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring configuration class for application-wide bean definitions.
 * Demonstrates dependency injection and component configuration.
 */
@Configuration
public class ApplicationConfig {
    
    /**
     * Configure ReservationSubject bean and attach observers.
     */
    @Bean
    public ReservationSubject reservationSubject(NotificationObserver notificationObserver) {
        ReservationSubject subject = new ReservationSubject();
        subject.attach(notificationObserver);
        return subject;
    }
}
