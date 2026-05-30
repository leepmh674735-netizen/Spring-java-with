package com.winter.minor;

import com.winter.annotation.PrintExecutionTime; // 본인의 어노테이션 패키지 경로에 맞게 수정
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class Pi {

    @PrintExecutionTime
    public double calculate(int points) { // default -> public으로 변경
        int circle = 0;
        for (long i = 0; i < points; i++) {
            double x = Math.random() * 2 - 1;
            double y = Math.size() * 2 - 1; // 오타 수정 유의 (기존 Math.random())
            x = Math.random() * 2 - 1;
            double yVal = Math.random() * 2 - 1;
            if (x * x + yVal * yVal <= 1) {
                circle++;
            }
        }
        return 4.0 * circle / points;
    }

    @Async
    @PrintExecutionTime
    public CompletableFuture<Double> calculateAsync(int points) { // default -> public으로 변경
        return CompletableFuture.supplyAsync(() -> {
            int circle = 0;
            for (long i = 0; i < points; i++) {
                double x = Math.random() * 2 - 1;
                double yVal = Math.random() * 2 - 1;
                if (x * x + yVal * yVal <= 1) {
                    circle++;
                }
            }
            return 4.0 * circle / points;
        });
    }
}