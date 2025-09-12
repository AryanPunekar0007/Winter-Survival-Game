package game.animals.behaviour;

import edu.monash.fit2099.engine.actors.Actor;

/**
 *
 * Interface for animals that can be tamed by actors
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public interface Tamable {

    /**
     *
     * Checks if the animal has been tamed
     *
     * @return true if tamed, false otherwise
     */
    boolean isTamed();  // check the animal tamed


    /**
     *
     * Tames the animal, making it tamed to the specified actor
     *
     * @param actor the actor taming the animal
     */
    void tame(Actor actor); //tame animal

    /**
     *
     * Gets the actor who tamed this animal
     *
     * @return the actor who tamed the animal
     */
    Actor getTamer();   //get tamer of animal

}
