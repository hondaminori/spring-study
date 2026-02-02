package com.example.spring_app;

import org.springframework.stereotype.Service;

@Service
public class ShainService {

    private final ShainRepository shainRepository;

    public ShainService(ShainRepository shainRepository) {
        this.shainRepository = shainRepository;
    }

    public String getName() {
        return shainRepository.getName();
    }
}
