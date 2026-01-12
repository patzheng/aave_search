package com.aavesearch.example;

import com.aavesearch.entity.TokenHolder;
import com.aavesearch.service.AaveTokenService;

import java.util.List;

public class AaveTokenServiceExample {

    public static void main(String[] args) {
        String etherscanApiKey = "YOUR_ETHERSCAN_API_KEY";
        
        AaveTokenService service = new AaveTokenService(etherscanApiKey);
        
        List<TokenHolder> top1000Holders = service.getTop1000TokenHolders();
        
        System.out.println("Top 10 AAVE Token Holders:");
        System.out.println("================================");
        
        for (int i = 0; i < Math.min(10, top1000Holders.size()); i++) {
            TokenHolder holder = top1000Holders.get(i);
            System.out.printf("%d. Address: %s, Balance: %s AAVE%n",
                    holder.getRank(),
                    holder.getAddress(),
                    holder.getBalance());
        }
        
        System.out.println("\nTotal holders retrieved: " + top1000Holders.size());
    }
}
