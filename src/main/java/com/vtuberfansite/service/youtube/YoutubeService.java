package com.vtuberfansite.service.youtube;

import org.springframework.stereotype.Service;

@Service
public class YoutubeService {

    public String getStats(String channelId) {
        // TODO: YouTube API 호출
        return "구독자: 1000, 조회수: 50000 (가짜 데이터)";
    }
}
