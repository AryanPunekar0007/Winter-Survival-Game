package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.player.actions.TamingItem;
import game.player.abilities.Abilities;


public class Apple extends Fruit implements TamingItem {

    public Apple() {
        super("Apple", 'a');
    }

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

            actor.modifyAttribute(Abilities.HYDRATION, ActorAttributeOperation.INCREASE, 2);

            int hydrationGained = actor.getAttribute(Abilities.HYDRATION) - initialHydration;


            if (hydrationGained > 0) {

                if (result.length() > 0)

                    result.append(" and ");

                else result.append(actor).append(" eats an apple and ");

            }
            result.append("gains ").append(hydrationGained).append(" hydration");
        }
        return result.append("!").toString();
    }
}

