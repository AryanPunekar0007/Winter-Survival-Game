package game.environment;

import edu.monash.fit2099.engine.items.Item;
import game.fruits.Apple;


/**
 *
 * AppleTree class to represent an apple tree
 * Extends Tree class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class AppleTree extends Tree {

    /**
     *
     * Constructs an apple tree
     *
     */
    public AppleTree() {

        super('T', "Apple Tree", 4); //every 3 turns

    }

    /**
     *
     * Creates a new apple item to be dropped by the tree
     *
     * @return a new Apple Item
     */
    @Override protected Item createFruit() {
        return new Apple();
    }

}
