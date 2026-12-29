package com.ai.dics.medassistan.runners;

import lombok.extern.log4j.Log4j2;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class ProfileLogger implements CommandLineRunner {

    private final Environment env;

    public ProfileLogger(Environment env) {
        this.env = env;
    }

    @Override
    public void run(String... args) {
        log.info("Perfiles activos: {}", String.join(", ", env.getActiveProfiles()));
    }
}
