package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.animals.actions.AttackAction;

/**
 *
 * A behavior that makes an actor attack hostile targets in adjacent locations
 * The actor will look for enemies in surrounding squares and attack the first hostile target found
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class AttackBehaviour implements Behaviour {


    /**
     *
     * Generates an attack action against a hostile actor in an adjacent location
     *
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return an AttackAction against a hostile neighbor, or null if no valid targets found
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {

        //check adjacent locations
        for (Exit exit : map.locationOf(actor).getExits()) {

            // If this adjacent location has an actor
            if (exit.getDestination().containsAnActor()) {
                Actor target = exit.getDestination().getActor();


                // should NOT attack itself and check whether target is hostile
                if (target != actor && target.hasAbility(TamingAbility.HOSTILE)) {
                    return new AttackAction(target, actor.getIntrinsicWeapon());
                }

            }

            }
        return null;
    }

}
