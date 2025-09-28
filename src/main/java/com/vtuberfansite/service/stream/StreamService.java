package com.vtuberfansite.service.stream;

import org.springframework.stereotype.Service;

@Service
public class StreamService {

    public String getStreamStatus(String channelId) {
        // TODO: 네이버 치지직 API 호출
        return "현재 방송중 (가짜)";
    }
}
