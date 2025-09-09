package game.animals.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class DefendAction extends Action {

    private final Actor tamedAnimal;
    private final Actor target;
    private final Actor commander;


    public DefendAction(Actor tamedAnimal, Actor target, Actor commander) {
        this.tamedAnimal = tamedAnimal;
        this.target = target;
        this.commander = commander;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        AttackAction attackAction = new AttackAction(target, tamedAnimal.getIntrinsicWeapon());
        return attackAction.execute(tamedAnimal, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return commander + " commands " + tamedAnimal + " to attack " + target;
    }

}
