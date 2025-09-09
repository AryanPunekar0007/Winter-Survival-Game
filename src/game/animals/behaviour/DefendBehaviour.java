package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.animals.actions.AttackAction;

public class DefendBehaviour implements Behaviour {

    private final Actor tamer;

    public DefendBehaviour(Actor tamer) {
        this.tamer = tamer;
    }


    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (tamerInDanger(actor, map)) {
            return defendTamer(actor, map);
        }

        return attackNearbyHostiles(actor, map);
    }

    private boolean hostileToTamer(Actor target) {
        if (target.equals(target))
            return false;

        //tamed animal
        if (target.hasAbility(TamingAbility.TAMED)) {
            return false;
        }

        return target.hasAbility(TamingAbility.HOSTILE);
    }


    private boolean tamerInDanger(Actor defender, GameMap map) {
        Location tamerLocation = map.locationOf(tamer);

        for (Exit exit : tamerLocation.getExits()) {

            if (exit.getDestination().containsAnActor()) {
                Actor localThreat = exit.getDestination().getActor();

                if (hostileToTamer(localThreat)) {
                    return true;
                }
            }
        }

        return false;

    }


    private Action defendTamer(Actor defender, GameMap map) {
        Location tamerLocation = map.locationOf(tamer);

        for (Exit exit : tamerLocation.getExits()) {

            if (exit.getDestination().containsAnActor()) {
                Actor threat = exit.getDestination().getActor();

                if (hostileToTamer(threat)) {
                    return new AttackAction(threat, defender.getIntrinsicWeapon());
                }
            }
        }
        return null;

    }

    private Action attackNearbyHostiles(Actor defender, GameMap map) {
        Location defenderLocation = map.locationOf(defender);


        for (Exit exit : defenderLocation.getExits()) {
            if (exit.getDestination().containsAnActor()) {
                Actor target = exit.getDestination().getActor();

                if (hostileToTamer(target)) {
                    return new AttackAction(target, defender.getIntrinsicWeapon());
                }
            }
        }
        return null;
    }



}
