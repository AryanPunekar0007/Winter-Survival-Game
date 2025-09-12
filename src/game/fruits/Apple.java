package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.player.actions.TamingItem;
import game.player.abilities.Abilities;

/**
 *
 * A class to represent an apple item
 * This class extends Fruit and implements TamingItem
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Apple extends Fruit implements TamingItem {

    /**
     *
     * Constructs an apple item
     *
     */
    public Apple() {
        super("Apple", 'a');
    }


    /**
     *
     *
     * Consumes the apple, providing health and hydration benefits to the actor
     *
     * @param actor the actor consuming the item
     * @return a string describing the effects
     */
    @Override
    public String consume(Actor actor) {
        StringBuilder result = new StringBuilder();

        int initialHealth = actor.getAttribute(BaseAttributes.HEALTH);
        actor.heal(4);
        int healedAmount = actor.getAttribute(BaseAttributes.HEALTH) - initialHealth;

        if (healedAmount > 0) {
            result.append(actor).append(" eats an apple and recovers ").
                    append(healedAmount).append(" HP");
        }

        // Check for thirst capability
        if (actor.hasStatistic(Abilities.HYDRATION)) {
            int initialHydration = actor.getAttribute(Abilities.HYDRATION);

            actor.modifyAttribute(Abilities.HYDRATION, ActorAttributeOperation.INCREASE, 3);

            int hydrationGained = actor.getAttribute(Abilities.HYDRATION) - initialHydration;


            //if health was also restored
            if (hydrationGained > 0) {

                if (!result.isEmpty())

                    result.append(" and "); // if both health and hydration is gained, append in the MIDDLE

                else result.append(actor).append(" eats an apple and ");

            }
            result.append("gains ").append(hydrationGained).append(" hydration");
        }
        return result.append("!").toString();
    }
}

