package com.royalspring.app.data;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Transactional
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {



    @Override
    public void run(String... args) throws Exception {

    }
}
