package game.environment;

import edu.monash.fit2099.engine.items.Item;
import game.fruits.Hazelnut;

/**
 *
 * HazelnutTree class to represent a hazelnut tree
 * Extends Tree class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */

public class HazelnutTree extends Tree {


    /**
     *
     * Constructs a hazelnut tree
     *
     */
    public HazelnutTree() {

        super('A', "Hazeulnut Tree", 11); //every 10

    }


    /**
     *
     * Creates a new hazelnut item to be dropped by the tree
     *
     * @return a new Hazelnut Item
     */
    @Override
    protected Item createFruit() {
        return new Hazelnut();
    }

}
