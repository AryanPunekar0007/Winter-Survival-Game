package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.actions.AttackAction;

public class AttackBehaviour implements Behaviour {

    private Actor prey;


    public AttackBehaviour(Actor prey) {
        this.prey = prey;
    }

    @Override
    public Action generateAction(Actor actor, GameMap map) {

        for (Exit exit : map.locationOf(actor).getExits()) {

            if (exit.getDestination().containsAnActor() &&
                    exit.getDestination().getActor().equals(prey)) {

                    // use attackers weapon
                    return new AttackAction(prey, actor.getIntrinsicWeapon());
            }

        }

        return null;
    }

}
