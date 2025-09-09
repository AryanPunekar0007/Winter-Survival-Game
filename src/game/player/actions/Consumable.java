package game.player.actions;

import edu.monash.fit2099.engine.actors.Actor;

public interface Consumable {
    /**
     * Consume the item and apply its effects
     * @param actor the actor consuming the item
     * @return description of the consumption effect
     */
    String consume(Actor actor);


}
