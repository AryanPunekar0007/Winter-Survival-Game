package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public class Bottle {
    private PortableItem PortableItem;

    // constructor
    public Bottle() {
        this.PortableItem = new PortableItem("Bottle", 'o');
    }

    //getter
    public Item getPortableItem() {
        return PortableItem;
    }
}
