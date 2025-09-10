package com.playstore.notification.web;

import com.playstore.notification.model.Outbox;
import com.playstore.notification.repo.OutboxRepo;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/events")
public class NotificationController {
    private final OutboxRepo outbox;
    public NotificationController(OutboxRepo outbox) { this.outbox = outbox; }

    @PostMapping
    public Outbox create(@RequestBody Map<String,Object> body) {
        Outbox o = new Outbox();
        o.setEventType((String) body.getOrDefault("eventType","GENERIC"));
        o.setPayloadJson(body.getOrDefault("payload","{}").toString());
        return outbox.save(o);
    }

    @GetMapping("/pending")
    public List<Outbox> pending() {
        return outbox.findByStatus("PENDING");
    }
}
