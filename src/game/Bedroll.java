package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public class Bedroll extends  Item {

    public Bedroll() {
        super("Bedroll", '=', true);
    }

    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = new ActionList();


        //only sleep when bedroll is on the ground
        if (!actor.getItemInventory().contains(this))   {   //doesnt contain bedroll, meaning on the ground
            actions.add(new Sleep());
        }

        return actions;
    }

}
