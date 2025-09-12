package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;

/**
 *
 * A class to represent yewberry item
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class YewBerry extends Fruit {

    /**
     *
     * Creates a new yewberry item
     *
     */
    public YewBerry() {
        super("Yew Berry", 'x');
    }

    /**
     * Consumes the yewberry, killing the actor instantly
     *
     * @param actor the actor consuming the item
     * @return a string describing the outcome
     */
    @Override
    public String consume(Actor actor) {

        // Instantly kill the actor by reducing health to 0
        int currentHealth = actor.getAttribute(BaseAttributes.HEALTH);
        actor.hurt(currentHealth);

        return actor + " eats a yew berry and dies! (Fatal)"; }


}
