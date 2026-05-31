package com.winter.minor.lombok;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class LogApplication implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.trace("application started");
        log.debug("application started");
        log.info("application started");
        log.warn("application started");
        log.error("application started");
    }

    @Scheduled(cron = "0/5 * * * * *")
    public void scheduleWithFixedDelay() {
        log.trace("scheduled task");
        log.debug("scheduled task");
        log.info("scheduled task");
        log.warn("scheduled task");
        log.error("scheduled task");  
    }
}