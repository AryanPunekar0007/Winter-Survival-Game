package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class Bedroll extends  Item {

    public Bedroll() {
        super("Bedroll", '=', true);
    }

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
