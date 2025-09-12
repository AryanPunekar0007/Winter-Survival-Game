package game.animals.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

import java.util.Random;


/**
 *
 * An action that allows an actor to attack another actor with a weapon.
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class AttackAction extends Action {
    private final Actor prey;
    private final Weapon weapon;


    /**
     *
     * Creates a new attack action targeting a specific actor with a given weapon
     *
     * @param prey the actor to be attacked
     * @param weapon the weapon use for attack
     */
    public AttackAction(Actor prey, Weapon weapon) {
        this.prey = prey;
        this.weapon = weapon;
    }


    /**
     *
     * Executes the attack action
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string describing the outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = weapon.attack(actor, prey, map);

        if (!prey.isConscious()) {

            map.removeActor(prey); // Remove unconscious target from the map
            result += "\n" + prey.unconscious(actor, map);

        }

        return result;

    }

    /**
     *
     * Provides a description of this action for menu display
     *
     * @param actor The actor performing the action.
     * @return a string describing who attacks whom with what weapon
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + prey + " with " + weapon;
    }


}


