package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;

public class YewBerry extends Fruit {

    public YewBerry() {
        super("Yew Berry", 'x');
    }

    @Override
    public String consume(Actor actor) {
        // Instantly kill the actor by reducing health to 0
        int currentHealth = actor.getAttribute(BaseAttributes.HEALTH);
        actor.hurt(currentHealth);

        return actor + " eats a yew berry and dies! (Fatal)"; }


}
