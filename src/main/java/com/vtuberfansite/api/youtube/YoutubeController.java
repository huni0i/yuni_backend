package com.vtuberfansite.api.youtube;

import com.vtuberfansite.service.youtube.YoutubeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/youtube")
public class YoutubeController {

    private final YoutubeService youtubeService;

    public YoutubeController(YoutubeService youtubeService) {
        this.youtubeService = youtubeService;
    }

    @GetMapping("/stats")
    public String getStats(@RequestParam String channelId) {
        return youtubeService.getStats(channelId);
    }
}
