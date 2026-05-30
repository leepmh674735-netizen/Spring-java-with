package com.winter.burst;

import java.util.List;

import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class SpringCafe implements ApplicationRunner {
	
	barista.makeCoffes();
	
	List<String> optionVaues = args.getOptionValues("name");
	if (optionValues != null) {
		for (String optionValue : optionValues) {
			System.out.println("option arg(name) = " + optionValue);
		}
	}

    List<String> nonOptionArgs = args.getNonOptionArgs();
    for (String nonOptionArg : nonOptionArgs) {
    	System.out.print("non option arg = " + nonoOptionArg);
      }
    }
}