package game.animals.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.Random;

public class AttackAction extends Action {

    private final Actor prey;
    private final int damage;
    private final int hitRate;
    private Random num = new Random();

    public AttackAction(Actor prey, int damage, int hitRate) {
        this.prey = prey;
        this.damage = damage;
        this.hitRate = hitRate;
    }

    @Override
    public String execute(Actor actor, GameMap map) {

        // if the number is less than 100, then the animal hits
        if (num.nextInt(100) < hitRate) {
            prey.hurt(damage);

            if(!prey.isConscious()) {
                map.removeActor(prey);
                return actor + " kills " + prey + " with an attack!";   // player dies
            }

            return actor + " attacks " + prey + " for " + damage + " damage!";

        }

        return actor + " misses " + prey + ".";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + prey;
    }
}
