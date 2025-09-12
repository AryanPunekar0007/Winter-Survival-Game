package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class FollowBehaviour implements Behaviour {
    private final Actor target;


    public FollowBehaviour(Actor target) {
        this.target = target;
    }

    private int calculateDistance(Location loc1, Location loc2) {

        return Math.abs(loc1.x() - loc2.x()) + Math.abs(loc1.y() - loc2.y());

    }



    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        Location targetLocation = map.locationOf(target);

        if (actorLocation == null || targetLocation == null) {
            return null;
        }

        //if already within 2 spaces of the actor
        if (calculateDistance(actorLocation, targetLocation) <= 1) {
            return null;
        }

        for (Exit exit: actorLocation.getExits()) {

            Location destination = exit.getDestination();

            if (destination.canActorEnter(actor)) {
                int newDistance = calculateDistance(destination, targetLocation);
                int currentDistance = calculateDistance(actorLocation, targetLocation);


                if (newDistance < currentDistance) {
                    return new MoveActorAction(destination, exit.getName());
                }

            }

        }
        return null;
    }

}
