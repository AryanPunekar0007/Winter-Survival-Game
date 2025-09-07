package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.behaviour.Tamable;

public class TameAction extends Action {

    private final Tamable target;
    private final Actor tamer;

    public TameAction(Tamable target, Actor tamer) {
        this.target = target;
        this.tamer = tamer;
    }


    @Override
    public String execute(Actor actor, GameMap map) {

        if (target.isTamed()) {
            return target + " is already tamed!";
        }

        // Look for an apple in the actor's inventory
        Item appleToRemove = null;
        for (Item item : actor.getItemInventory()) {

            if (item.toString().equals("Apple")) {
                appleToRemove = item;
                break; // stop once apple is found

            }
        }

        if (appleToRemove != null) {
            actor.removeItemFromInventory(appleToRemove);
            target.tame(tamer);

            return tamer + " successfully tamed the " + target + " with an apple!";
        }

    return "";
    }


    @Override
    public String menuDescription(Actor actor) {
        return "Tame " + target + " with an apple";
    }

}
