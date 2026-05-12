package com.stt.marketshoptesttask;

import com.stt.marketshoptesttask.service.MainService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@RequiredArgsConstructor
@SpringBootApplication
public class MarketShopTestTaskApplication implements CommandLineRunner {
    private final MainService mainService;

    public static void main(String[] args) {
        SpringApplication.run(MarketShopTestTaskApplication.class, args);
    }
    @Override
    public void run(String[] args){
        mainService.startMarketShop();
    }
}
