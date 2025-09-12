package game.player.actions;

import edu.monash.fit2099.engine.actors.Actor;

/**
 *
 * Interface for items that can be consumed by actors
 *
 * @author Aryan Punekar
 * @version 1.0.0
 */
public interface Consumable {
    /**
     * Consume the item and apply its effects
     * @param actor the actor consuming the item
     */
    String consume(Actor actor);


}
