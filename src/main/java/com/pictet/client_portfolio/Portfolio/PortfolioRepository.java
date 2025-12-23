package com.pictet.client_portfolio.Portfolio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class PortfolioRepository {

    private List<Portfolio> portfolios; 

    public PortfolioRepository(){
        this.portfolios = new ArrayList<>();

        this.portfolios.add(new Portfolio(1L, 1L, "portfolio 1", 100));
        this.portfolios.add(new Portfolio(2L, 2L, "portfolio 2", 1000));

    }

    public Portfolio findById(Long id){
        for(Portfolio p : this.portfolios){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    public List<Portfolio> findAll(){
        return this.portfolios;
    }
    
}
