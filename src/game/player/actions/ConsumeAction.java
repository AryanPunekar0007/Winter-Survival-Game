package game.player.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 *
 * An action that allows an actor to consume a consumable item
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class ConsumeAction extends Action {

    private final Consumable consumable;
    private final Item item;


    /**
     *
     * Creates a new consume action
     *
     * @param consumable the item being consumed
     */
    public ConsumeAction(Consumable consumable) {
        this.consumable = consumable;
        this.item = (Item) consumable;
    }


    /**
     *
     * Executes the consumption action
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string describing the consumption
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = consumable.consume(actor);


        actor.removeItemFromInventory(item);
        return result;
    }

    /**
     *
     * Provides a description of this action for menu display
     *
     * @param actor The actor performing the action.
     * @return a string describing what is being consumed
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Consume " + item.toString();
    }


}
