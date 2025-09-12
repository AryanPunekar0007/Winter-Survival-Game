package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.player.actions.TamingItem;

/**
 *
 * A class to represent a hazelnut item
 *
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Hazelnut extends Fruit implements TamingItem {


    /**
     *
     * Creates a new hazelnut item
     *
     */
    public Hazelnut() {

        super("Hazelnut", 'n');

    }

    /**
     *
     * Consumes the hazelnut, permanently increasing the actors maximum health by 1
     *
     * @param actor the actor consuming the item
     * @return a string describing the outcome
     */
    @Override
    public String consume(Actor actor) {

        int currentHealth = actor.getAttribute(BaseAttributes.HEALTH); //current health
        int oldMaxHealth = actor.getMaximumAttribute(BaseAttributes.HEALTH);    //current health

        // Increase maximum health by 1
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, 1);

        int newMaxHealth = actor.getMaximumAttribute(BaseAttributes.HEALTH);

        //restore original health
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, currentHealth);


        return actor + " eats a hazelnut and feels stronger! (Max HP increased from " +
                oldMaxHealth + " to " + newMaxHealth + ")";

    }

}
