package com.vtuberfansite.service.events;

import org.springframework.stereotype.Service;

@Service
public class EventService {

    public String getEvent(Long id) {
        return "이벤트 " + id + " 조회됨 (가짜)";
    }

    public String createEvent(String body) {
        return "이벤트 생성됨 (가짜)";
    }
}
