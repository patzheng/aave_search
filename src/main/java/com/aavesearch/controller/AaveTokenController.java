package com.aavesearch.controller;

import com.aavesearch.entity.TokenHolder;
import com.aavesearch.service.AaveTokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/aave")
public class AaveTokenController {

    @Value("${etherscan.api.key:}")
    private String etherscanApiKey;

    @GetMapping("/holders/top1000")
    public List<TokenHolder> getTop1000TokenHolders() {
        AaveTokenService service = new AaveTokenService(etherscanApiKey);
        return service.getTop1000TokenHolders();
    }

    @GetMapping("/holders/top")
    public List<TokenHolder> getTopTokenHolders(int limit) {
        AaveTokenService service = new AaveTokenService(etherscanApiKey);
        return service.getTopTokenHolders(limit);
    }
}
