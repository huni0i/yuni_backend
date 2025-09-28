package com.vtuberfansite.api.events;

import com.vtuberfansite.service.events.EventService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/{id}")
    public String getEvent(@PathVariable Long id) {
        return eventService.getEvent(id);
    }

    @PostMapping
    public String createEvent(@RequestBody String body) {
        return eventService.createEvent(body);
    }
}
