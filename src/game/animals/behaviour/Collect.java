package game.animals.behaviour;

import edu.monash.fit2099.engine.positions.GameMap;

/**
 *
 * Interface for animals that can collect items from the environment
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public interface Collect {

    /**
     *
     * Collects items from the surrounding environment
     *
     * @param map the game map
     */
    void collectItems(GameMap map);

    /**
     *
     *
     * Gives collected items to the owner
     *
     */
    void giveItems(); //to the camper

}
