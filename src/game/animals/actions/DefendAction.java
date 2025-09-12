package game.animals.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 *
 * An action that allows a commander (actor) to order a tamed animal to attack a target
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class DefendAction extends Action {

    private final Actor tamedAnimal;
    private final Actor target;
    private final Actor commander;


    /**
     *
     * Creates a new defend action
     *
     * @param tamedAnimal the tamed animal
     * @param target the actor that will be attacked
     * @param commander the actor that the tamed animal belongs to
     */
    public DefendAction(Actor tamedAnimal, Actor target, Actor commander) {
        this.tamedAnimal = tamedAnimal;
        this.target = target;
        this.commander = commander;
    }

    /**
     *
     * Executes the defend action by having the tamed animal attack the specified target
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string describing the attack and its outcome
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        AttackAction attackAction = new AttackAction(target, tamedAnimal.getIntrinsicWeapon());
        return attackAction.execute(tamedAnimal, map);
    }

    /**
     *
     * Provides a description of this action for menu display
     *
     * @param actor The actor performing the action.
     * @return a string describing the command
     */
    @Override
    public String menuDescription(Actor actor) {
        return commander + " commands " + tamedAnimal + " to attack " + target;
    }

}
