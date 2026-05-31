package com.winter.minor.scheduler;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private SchedulerProperties scheduler;
	
    @Data
    public static class SchedulerProperties {
        private TaskProperties orderFulfilment;
        private TaskProperties cancelUnpaidOrders;
        private TaskProperties requestPostPurchaseReview;
    }
	
    @Data
    public static class TaskProperties {
        private boolean enabled;
        private String cron;	
    }
}