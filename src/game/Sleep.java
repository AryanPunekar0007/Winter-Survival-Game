package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

public class Sleep extends Action {

    private int turnsLeft;

    public Sleep() {
        Random random = new Random();
        this.turnsLeft = 6 + random.nextInt(5); // 6–10
    }

    public String execute(Actor actor, GameMap map) {

        if (turnsLeft > 0) {
            turnsLeft -= 1;
            return "Shhh... " + actor + " is sleeping right now. You've got " + turnsLeft + " turns left";

        }

        return "Well look at that. Looks like " + actor + " is fully rested.";
    }

    public String menuDescription(Actor actor) {
        return "Sleep on bedroll";
    }

    public Action getNextAction() {
        if (turnsLeft > 0) {
            return this;    // keep sleeping
        }
        return null;        // done sleeping
    }
}
