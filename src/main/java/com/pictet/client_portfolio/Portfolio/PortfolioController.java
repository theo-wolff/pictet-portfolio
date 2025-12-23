package com.pictet.client_portfolio.Portfolio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.UriSpec;

import com.pictet.client_portfolio.ApiResponse.ApiResponse;
import com.pictet.client_portfolio.Client.Client;

import reactor.core.publisher.Mono;

@RestController
public class PortfolioController {

    private WebClient client = WebClient.create("http://localhost:8080");

    @Autowired
    private PortfolioService service;

    @GetMapping("/portfolios/client/{id}")
    public Mono<ResponseEntity<ApiResponse<Portfolio>>> getClientPortfolio(@PathVariable Long id){
        return client.get()
            .uri("/clients")    
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<ApiResponse<List<Client>>>() {})
            .map(apiResponse -> {
                List<Client> clients = apiResponse.getData();
                return ResponseEntity.ok(service.getClientPortfolio(clients, id));
            });
    }
    

    


    
}