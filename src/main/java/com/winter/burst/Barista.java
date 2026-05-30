package com.winter.burst;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.winter.minor.CoffeeMachine;

@Component
public class Barista {
	@Autowired
	private List<CoffeeMachine> coffeeMachines;
	
	//@PostConstrut
	public void makeCoffes() {
		for (CoffeeMachine coffeeMachine : coffeeMachines) {
			System.out.println(coffeeMachie.brew());
		}
	}
}