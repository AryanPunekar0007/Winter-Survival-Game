package game.player.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

/**
 * An Action that allows an actor to sleep
 * Continues to run until there are no turns left
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Sleep extends Action {

    private int turnsLeft;
    private boolean isFirstTurn = true;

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
     * @return null/empty string
     */
    public String execute(Actor actor, GameMap map) {

        if (isFirstTurn) {
            isFirstTurn = false;
            return "\nShhh... " + actor + " is sleeping right now. They'll be awake in " + turnsLeft + " turns";

        }

        if (turnsLeft > 0) {
            turnsLeft -= 1;

            if (turnsLeft > 0) {
                return turnsLeft + " turns left sleeping";
            } else {
                return  actor + " is now awake!";
            }
        }
        return  "";
    }


    /**
     * Displays the action that is happening
     * @param actor The actor performing the action.
     * @return string to display in menu
     */
    public String menuDescription(Actor actor) {
        return "Sleep on bedroll";
    }

    /**
     * After the sleep turn, it gets the next action to be done
     * @return null
     */
    public Action getNextAction() {
        if (turnsLeft > 0) {
            return this;    // keep sleeping
        }
        return null;        // done sleeping
    }
}
