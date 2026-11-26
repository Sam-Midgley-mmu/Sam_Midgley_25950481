package uk.ac.mmu.game.game;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.factories.BasicGameFactory;
import uk.ac.mmu.game.game.factories.ExactEndGameFactory;
import uk.ac.mmu.game.game.factories.LargeBoardGameFactory;
import uk.ac.mmu.game.rules.endRules.EndRule;

@Configuration
public class GameFactoryConfig {

    @Bean
    public BasicGameFactory basicGameFactory(
            BoardFactory boardFactory,
            DiceShakerFactory diceShakerFactory,
            EndRule endRule) {
        return new BasicGameFactory(boardFactory, diceShakerFactory, endRule);
    }

    @Bean
    public ExactEndGameFactory exactEndGameFactory(
            BoardFactory boardFactory,
            DiceShakerFactory diceShakerFactory,
            @Qualifier("exactEndRule") EndRule endRule) {
        return new ExactEndGameFactory(boardFactory, diceShakerFactory, endRule);
    }

    @Bean
    public LargeBoardGameFactory largeBoardGameFactory(
            @Qualifier("largeBoardFactory") BoardFactory boardFactory,
            DiceShakerFactory diceShakerFactory,
            EndRule endRule) {
        return new LargeBoardGameFactory(boardFactory, diceShakerFactory, endRule);
    }
}
