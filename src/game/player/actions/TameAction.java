package game.player.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.behaviour.Tamable;

public class TameAction extends Action {

    private final Tamable target;
    private final Actor tamer;
    private final Item requiredItem;

    public TameAction(Tamable target, Actor tamer, Item requiredItem) {
        this.target = target;
        this.tamer = tamer;
        this.requiredItem = requiredItem;
    }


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


    @Override
    public String menuDescription(Actor actor) {
        return "Tame " + target + " with a " + requiredItem;
    }

}
