package com.winter.burst;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CafeConfig {

	@Bean
	public CoffeeMachine coffeeMachine() {
		String coffeeMachine = System.getenv("COFFEE_MACHINE");
		if ("ESPRESSO".equals(coffeeMachine)) {
			return new EspressoMachine();
		}
		return new DripCoffeeMachine();
	}
}