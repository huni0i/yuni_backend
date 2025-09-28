package com.vtuberfansite.api.stream;

import com.vtuberfansite.service.stream.StreamService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stream")
public class StreamController {

    private final StreamService streamService;

    public StreamController(StreamService streamService) {
        this.streamService = streamService;
    }

    @GetMapping("/status")
    public String getStreamStatus(@RequestParam String channelId) {
        return streamService.getStreamStatus(channelId);
    }
}
