package game.player.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.behaviour.Tamable;

/**
 *
 * A class that allows an actor to tame an animal using an item
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class TameAction extends Action {

    private final Tamable target;
    private final Actor tamer;
    private final Item requiredItem;

    /**
     *
     * Creates a new tame action
     *
     * @param target the animal trying to be tamed
     * @param tamer the person trying to tame
     * @param requiredItem the item required to tame
     */
    public TameAction(Tamable target, Actor tamer, Item requiredItem) {
        this.target = target;
        this.tamer = tamer;
        this.requiredItem = requiredItem;
    }


    /**
     *
     *Executes the taming action, consuming the required item and taming the animal
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string describing the taming resul
     */
    @Override
    public String execute(Actor actor, GameMap map) {

        if (target.isTamed()) {
            return target + " is already tamed!";
        }


        // Look for the item in inventory
        Item itemToRemove = null;
        for (Item item : actor.getItemInventory()) {

            if (item.getClass().equals(requiredItem.getClass())) {
                itemToRemove = item;
                break; // stop once apple is found

            }
        }

        if (itemToRemove != null) {
            actor.removeItemFromInventory(itemToRemove);
            target.tame(tamer);

            return tamer + " successfully tamed the " + target + " with a " + requiredItem + "!";
        }

    return "";
    }


    /**
     *
     * Provides a description of this action for menu display
     *
     * @param actor The actor performing the action.
     * @return a string describing the taming
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Tame " + target + " with a " + requiredItem;
    }

}
