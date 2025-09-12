package game.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.player.actions.Consumable;
import game.player.actions.ConsumeAction;

/**
 *
 * Abstract base class for all fruit items
 * This class extends Item and implements Consumable
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public abstract class Fruit extends Item implements Consumable {

    /**
     *
     * Creates a new fruit
     *
     * @param name the name of the fruit
     * @param displayChar the character used to display the fruit
     */
    public Fruit(String name, char displayChar) {
        super(name, displayChar, true);
    }


    /**
     *
     * Provides the list of actions that can be performed on this fruit
     *
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return an ActionList containing the Consume action
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

}
