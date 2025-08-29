package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

/**
 * An Action that allows an actor to sleep
 * Continues to run until there are no turns left
 */
public class Sleep extends Action {

    private int turnsLeft;

    /**
     * Constructs a new sleep action with random duration of 6-10 turns
     */
    public Sleep() {
        Random random = new Random();
        this.turnsLeft = 6 + random.nextInt(5); // 6–10
    }


    /**
     * Performs the sleep action for one turn and decreases the sleep duration
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return
     */
    public String execute(Actor actor, GameMap map) {

        if (turnsLeft > 0) {
            turnsLeft -= 1;
            return "\nShhh... " + actor + " is sleeping right now. You've got " + turnsLeft + " turns left";

        }

        return "Well look at that. Looks like " + actor + " is fully rested.";
    }


    /**
     * Displays the action that is happening
     * @param actor The actor performing the action.
     * @return
     */
    public String menuDescription(Actor actor) {
        return "Sleep on bedroll";
    }

    /**
     * After the sleep turn, it gets the next action to be done
     * @return
     */
    public Action getNextAction() {
        if (turnsLeft > 0) {
            return this;    // keep sleeping
        }
        return null;        // done sleeping
    }
}
