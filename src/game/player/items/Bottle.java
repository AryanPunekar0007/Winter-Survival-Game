package game.player.items;

import edu.monash.fit2099.engine.items.Item;

/**
 * A Bottle item that can be carried by an Actor
 * It is portable and is represented by the character 'o'
 */
public class Bottle extends Item {

    /**
     * Constructs a new bottle item
     */
    public Bottle() {
        super("Bottle", 'o', true);
    }

}
