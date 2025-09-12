package game.environment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

/**
 *
 * A tree class that periodically drops fruits in surrounding locations
 * Extends Ground class from engine
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Tree extends Ground {
    protected final int dropInterval;   // How often the tree drops fruit (in turns)
    protected int turnCounter = 0;      // turn counter
    protected final Random random = new Random();


    /**
     *
     * Creates a new tree
     *
     * @param displayChar the character used to display the tree
     * @param name the name of the tree type
     * @param dropInterval how often the tree drops fruit
     */
    public Tree(char displayChar, String name, int dropInterval) {
        super(displayChar, name);
        this.dropInterval = dropInterval;
    }


    /**
     *
     * Called each turn to update the tree's state
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        turnCounter++;

        if (turnCounter % dropInterval == 0) {  // differs based on tree
            dropFruitInSurroundings(location);
        }

    }

    /**
     *
     * Drops a fruit in one of the adjacent locations around the tree at random
     *
     *
     * @param treeLocation the location of the tree itself
     */
    protected void dropFruitInSurroundings(Location treeLocation) {

        // Use exits to get adjacent locations
        List<Exit> exits = treeLocation.getExits();

        //any locations available
        if (!exits.isEmpty()) {

            //random exit
            Exit randomExit = exits.get(random.nextInt(exits.size()));
            Location dropLocation = randomExit.getDestination();

            //create and drop fruit
            Item fruit = createFruit();

            if (fruit != null) {
                dropLocation.addItem(fruit);
            }

        }



    }

    /**
     *
     * Creates a fruit item to be dropped
     *
     * @return the fruit item to drop
     */
    protected Item createFruit() {
        return null;
    }


    /**
     *
     * Determines if actors can walk through this tree
     *
     * @param actor the Actor to check
     * @return false since actors can't walk through trees
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }


}