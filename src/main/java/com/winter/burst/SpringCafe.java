package com.winter.burst;

import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class SpringCafe implements ApplicationRunner {

    // 만약 Barista 빈(Bean)이 프로젝트 내에 구현되어 있다면 아래와 같이 주입받아 사용해야 합니다.
    // private final Barista barista;
    // public SpringCafe(Barista barista) { this.barista = barista; }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // barista.makeCoffees(); // 사용하려면 위에 주입 설정이 필요하므로 현재는 주석 처리합니다.

        List<String> optionValues = args.getOptionValues("name");
        if (optionValues != null) {
            for (String optionValue : optionValues) {
                System.out.println("option arg(name) = " + optionValue);
            }
        }

        List<String> nonOptionArgs = args.getNonOptionArgs();
        for (String nonOptionArg : nonOptionArgs) {
            System.out.println("non option arg = " + nonOptionArg);
        }
    }
}