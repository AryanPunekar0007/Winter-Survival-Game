package game.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.player.actions.TamingItem;

public class Hazelnut extends Fruit implements TamingItem {


    public Hazelnut() {

        super("Hazelnut", 'n');

    }

    @Override
    public String consume(Actor actor) {

        // Increase maximum health by 1
        int oldMaxHealth = actor.getMaximumAttribute(BaseAttributes.HEALTH);
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, 1);
        int newMaxHealth = actor.getMaximumAttribute(BaseAttributes.HEALTH);


        return actor + " eats a hazelnut and feels stronger! (Max HP increased from " +
                oldMaxHealth + " to " + newMaxHealth + ")";

    }

}
