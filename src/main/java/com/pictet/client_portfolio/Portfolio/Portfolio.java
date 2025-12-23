package com.pictet.client_portfolio.Portfolio;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Portfolio {

    private Long id;
    private Long clientId;
    private String name;
    private int balance;

}
