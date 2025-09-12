package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 *
 *A behavior that makes an actor follow a target actor
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class FollowBehaviour implements Behaviour {
    private final Actor target;


    /**
     *
     * Creates a new follow behavior targeting a specific actor
     *
     * @param target the actor to follow
     */
    public FollowBehaviour(Actor target) {
        this.target = target;
    }

    private int calculateDistance(Location loc1, Location loc2) {

        //sum of the absolute differences in x and y coordinates.
        return Math.abs(loc1.x() - loc2.x()) + Math.abs(loc1.y() - loc2.y());

    }

    /**
     *
     * Generates a movement action to follow the target actor
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return a MoveActorAction toward the target or null if no movement needed/possible
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        Location targetLocation = map.locationOf(target);

        //if either actor isn't on the map, do nothing
        if (actorLocation == null || targetLocation == null) {
            return null;
        }

        //if already within 1 space of the actor
        if (calculateDistance(actorLocation, targetLocation) == 1) {
            return null;
        }


        Exit bestExit = null;
        int bestDistance = Integer.MAX_VALUE;

        // Check all possible exits from current location
        for (Exit exit: actorLocation.getExits()) {

            Location destination = exit.getDestination();

            // Only consider exits that the actor can actually enter
            if (destination.canActorEnter(actor)) {

                int distanceToTarget = calculateDistance(destination, targetLocation);

                // Find the exit that gets us closest to the target
                if (distanceToTarget < bestDistance && distanceToTarget >= 1) {
                    bestDistance = distanceToTarget;
                    bestExit = exit;
                }

            }

        }
        // If a good action is found, return a move action toward it
        if (bestExit != null) {
            return new MoveActorAction(bestExit.getDestination(), bestExit.getName());
        }
        return null;
    }

}
