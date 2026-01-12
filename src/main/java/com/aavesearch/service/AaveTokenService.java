package com.aavesearch.service;

import com.aavesearch.entity.TokenHolder;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.util.ArrayList;
import java.util.List;

public class AaveTokenService {

    private static final String AAVE_TOKEN_CONTRACT = "0x7Fc66500c84A76Ad7e9c93437bFc5Ac33E2DDaE9";
    private static final String ETHERSCAN_API_URL = "https://api.etherscan.io/api";
    private String etherscanApiKey;

    private final OkHttpClient client;
    private final Gson gson;

    public AaveTokenService(String etherscanApiKey) {
        this.etherscanApiKey = etherscanApiKey;
        this.client = new OkHttpClient();
        this.gson = new Gson();
    }

    public AaveTokenService() {
        this.client = new OkHttpClient();
        this.gson = new Gson();
    }

    public List<TokenHolder> getTopTokenHolders(int limit) {
        List<TokenHolder> holders = new ArrayList<>();
        
        try {
            String url = String.format("%s?module=token&action=tokenholderlist&contractaddress=%s&page=1&offset=%d&apikey=%s",
                    ETHERSCAN_API_URL, AAVE_TOKEN_CONTRACT, limit, etherscanApiKey);

            Request request = new Request.Builder()
                    .url(url)
                    .get()
                    .build();

            Response response = client.newCall(request).execute();
            String responseBody = response.body().string();

            JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);
            
            if (jsonResponse.get("status").getAsString().equals("1")) {
                JsonArray resultArray = jsonResponse.getAsJsonArray("result");
                
                for (int i = 0; i < resultArray.size(); i++) {
                    JsonObject holderJson = resultArray.get(i).getAsJsonObject();
                    
                    TokenHolder holder = new TokenHolder();
                    holder.setAddress(holderJson.get("TokenHolderAddress").getAsString());
                    holder.setBalance(holderJson.get("TokenHolderQuantity").getAsString());
                    holder.setRank(i + 1);
                    
                    holders.add(holder);
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return holders;
    }

    public List<TokenHolder> getTop1000TokenHolders() {
        return getTopTokenHolders(1000);
    }

    public String getEtherscanApiKey() {
        return etherscanApiKey;
    }

    public void setEtherscanApiKey(String etherscanApiKey) {
        this.etherscanApiKey = etherscanApiKey;
    }
}
