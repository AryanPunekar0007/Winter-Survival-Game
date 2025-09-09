package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.actions.AttackAction;

public class AttackBehaviour implements Behaviour {


    @Override
    public Action generateAction(Actor actor, GameMap map) {

        for (Exit exit : map.locationOf(actor).getExits()) {

            if (exit.getDestination().containsAnActor()) {
                Actor target = exit.getDestination().getActor();


                if (target != actor && target.hasAbility(TamingAbility.HOSTILE)) {
                    return new AttackAction(target, actor.getIntrinsicWeapon());
                }

            }

            }

        return null;
    }

}
