package org.example.notification.messaging.kafka;

import org.example.notification.messaging.EngineerCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class EngineerCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(EngineerCreatedListener.class);

    @KafkaListener(topics = "software-engineer-created")
    public void onEngineerCreated(EngineerCreatedEvent event) {
        log.info("New engineer {}: {} ({})", event.id(), event.name(), event.techStack());
    }
}
