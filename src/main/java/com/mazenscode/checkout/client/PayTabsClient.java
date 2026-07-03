package com.mazenscode.checkout.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Component
public class PayTabsClient {

    private final RestClient restClient;

    public PayTabsClient(RestClient.Builder restClient) {
        this.restClient = restClient.build();
    }

    public String post(
            String url,
            HttpHeaders headers,
            Object body) {

        HttpEntity<Object> entity =
                new HttpEntity<>(body, headers);

        ResponseEntity<String> response =
                restClient.(
                        url,
                        HttpMethod.POST,
                        entity,
                        String.class);

        return response.getBody();
    }

}