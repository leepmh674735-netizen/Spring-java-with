package com.winter.minor.scheduler;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@ConditionalOnProperty(
    prefix = "minor.scheduler.cancel-unpaid-orders",
    name = "enabled",
    havingValue = "true"
)
public class CancelUnpaidOrdersScheduler {

	@Scheduled(cron = "${minor.scheduler.cancel-unpaid-orders.cron}")
	public void cancelUnpaidOrders() {
		log.info("Canceling unpaid orders ...");
	}
}