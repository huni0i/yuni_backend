package com.vtuberfansite.api.banners;

import com.vtuberfansite.service.banners.BannerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/banners")
public class BannerController {

    private final BannerService bannerService;

    public BannerController(BannerService bannerService) {
        this.bannerService = bannerService;
    }

    @GetMapping
    public String getBanners() {
        return bannerService.getBanners();
    }
}
