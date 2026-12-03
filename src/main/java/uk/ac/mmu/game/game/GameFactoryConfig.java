package uk.ac.mmu.game.game;

import java.util.List;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uk.ac.mmu.game.board.BoardFactory;
import uk.ac.mmu.game.dice.factories.DiceShakerFactory;
import uk.ac.mmu.game.game.factories.ConfigurableGameFactory;
import uk.ac.mmu.game.game.factories.GameFactory;
import uk.ac.mmu.game.player.PlayerFactory;
import uk.ac.mmu.game.rules.endRules.EndRule;
import uk.ac.mmu.game.rules.hitRules.HitRule;

@Configuration
public class GameFactoryConfig {

  @Bean
  public GameFactory basicGameFactory(
      BoardFactory boardFactory,
      DiceShakerFactory diceShakerFactory,
      EndRule endRule,
      HitRule hitRule) {
    return new ConfigurableGameFactory(
        boardFactory,
        diceShakerFactory,
        endRule,
        hitRule,
        () -> List.of(PlayerFactory.createBluePlayer(25), PlayerFactory.createRedPlayer()));
  }
/*
  @Bean
  public GameFactory exactEndGameFactory(
      BoardFactory boardFactory,
      DiceShakerFactory diceShakerFactory,
      @Qualifier("exactEndRule") EndRule endRule,
      HitRule hitRule) {
    return new ConfigurableGameFactory(
        boardFactory,
        diceShakerFactory,
        endRule,
        hitRule,
        () -> List.of(PlayerFactory.createBluePlayer(25), PlayerFactory.createRedPlayer()));
  }
*/
  @Bean
  public GameFactory largeBoardGameFactory(
      @Qualifier("largeBoardFactory") BoardFactory boardFactory,
      DiceShakerFactory diceShakerFactory,
      EndRule endRule,
      HitRule hitRule) {
    return new ConfigurableGameFactory(
        boardFactory,
        diceShakerFactory,
        endRule,
        hitRule,
        () ->
            List.of(
                PlayerFactory.createRedPlayer(),
                PlayerFactory.createBluePlayer(31),
                PlayerFactory.createYellowPlayer(),
                PlayerFactory.createGreenPlayer()));
  }

  @Bean
  public GameFactory ruleVariationGameFactory(
      @Qualifier("wormholeBoardFactory") BoardFactory boardFactory,
      @Qualifier("fixedDiceFactory") DiceShakerFactory diceShakerFactory,
      @Qualifier("exactEndRule") EndRule endRule,
      @Qualifier("strictHitRule") HitRule hitRule) {
    return new ConfigurableGameFactory(
        boardFactory,
        diceShakerFactory,
        endRule,
        hitRule,
        () -> List.of(PlayerFactory.createBluePlayer(25), PlayerFactory.createRedPlayer()));
  }

  @Bean
  public GameFactory singleDieGameFactory(
      BoardFactory boardFactory,
      @Qualifier("singleDiceFactory") DiceShakerFactory diceShakerFactory,
      EndRule endRule,
      HitRule hitRule) {
    return new ConfigurableGameFactory(
        boardFactory,
        diceShakerFactory,
        endRule,
        hitRule,
        () -> List.of(PlayerFactory.createBluePlayer(25), PlayerFactory.createRedPlayer()));
  }
}
