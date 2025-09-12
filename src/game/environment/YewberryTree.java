package game.environment;

import edu.monash.fit2099.engine.items.Item;
import game.fruits.YewBerry;


/**
 *
 * Yewberry class to represent a yewberry tree
 * Extends Tree class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class YewberryTree extends Tree {

    /**
     *
     * Constructs a yewberry tree
     *
     */
    public YewberryTree() {

        super('Y', "Yewberry Tree", 6); //every 5

    }


    /**
     *
     * Creates a new yewberry item to be dropped by the tree
     *
     * @return a new Yewberry Item
     */
    @Override
    protected Item createFruit() {
        return new YewBerry();
    }

}
