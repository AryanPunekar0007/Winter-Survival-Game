package game.animals.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

import java.util.Random;

public class AttackAction extends Action {
    private final Actor prey;
    private final Weapon weapon;


    public AttackAction(Actor prey, Weapon weapon) {
        this.prey = prey;
        this.weapon = weapon;
    }


    @Override
    public String execute(Actor actor, GameMap map) {
        String result = weapon.attack(actor, prey, map);
        if (!prey.isConscious()) { map.removeActor(prey);

            result += "\n" + prey.unconscious(actor, map);
        }

        return result;

    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + prey + " with " + weapon;
    }


}


