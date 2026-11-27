package uk.ac.mmu.game.dice.factories;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FixedDiceConfig {

    @Bean
    public DiceShakerFactory fixedDiceFactory() {
        return new FixedDiceFactory(List.of(4,6));
    }
}

