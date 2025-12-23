package com.pictet.client_portfolio.Portfolio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pictet.client_portfolio.ApiResponse.ApiResponse;
import com.pictet.client_portfolio.Client.Client;

@Service
public class PortfolioService {
    
    @Autowired
    private PortfolioRepository repo;

    public List<Portfolio> getAll(){
        return repo.findAll();
    }

    public ApiResponse<Portfolio> getClientPortfolio(List<Client> allClients, Long id){
        Portfolio p = null;
        for(Client client : allClients){
            if(client.getId().equals(id)){
                p = repo.findById(id);
            }
        }
        return new ApiResponse<Portfolio>("success", p);
        
    }
}
