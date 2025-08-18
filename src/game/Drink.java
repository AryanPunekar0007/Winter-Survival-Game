package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class Drink extends Action {

    private Player player;

    public Drink(Player player) {
        this.player = player;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (player.getDrinkBottle() > 0) {
            player.drink();
            return "Explorer drinks from the bottle.";
        }
        return "The bottle is empty!";
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Drink from bottle";
    }
}
