package game.player.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.player.Player;


/**
 * An Action that allows an actor to drink
 * Checks if the bottle has water, and if it does, then drinks it
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Drink extends Action {

    private final Player player;

    /**
     * Constructs a new drink action for a player
     * @param player the player who owns the bottle
     */
    public Drink(Player player) {
        this.player = player;
    }


    /**
     * Performs the drink action, if the bottle is not empty
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return string to show when bottle is empty
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (player.getDrinkBottle() > 0) {
            player.drink();
            return "Explorer drinks from the bottle.";
        }
        return "The bottle is empty!";
    }


    /**
     * Displays the action that is happening
     * @param actor The actor performing the action.
     * @return string to display in menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Drink from bottle";
    }
}
