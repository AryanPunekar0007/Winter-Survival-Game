package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;


/**
 * A Bedroll item that allows an Actor to sleep when dropped
 * It is portable and is represented by the character '='
 */
public class Bedroll extends  Item {

    /**
     * Constructs a new bedroll item
     */
    public Bedroll() {
        super("Bedroll", '=', true);
    }

    /**
     * Determines the allowable actions for Bedroll based on it's dropped location
     * If an actor is standing on a bedroll, they can sleep
     *
     * @param location the location of the ground on which the item lies
     * @return
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();


        //only sleep when the actor is standing on it
        if (location.containsAnActor()) {
            actions.add(new Sleep());
        }
        return actions;
    }

}
