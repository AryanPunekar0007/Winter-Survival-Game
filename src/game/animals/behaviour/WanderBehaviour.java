package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class WanderBehaviour implements Behaviour {
    private final Random num = new Random();


    @Override
    public Action generateAction(Actor actor, GameMap map) {
        List<Exit> exits = new ArrayList<>(map.locationOf(actor).getExits());

        // try random exits until a free one is found
        while (!exits.isEmpty()) {
            Exit exitChosen = exits.get(new Random().nextInt(exits.size()));

            if (!exitChosen.getDestination().containsAnActor()) {
                return new MoveActorAction(exitChosen.getDestination(), exitChosen.getName());

            } else {
                exits.remove(exitChosen); // remove occupied exit and try again
            }

        }
        return null; // no free exits
    }
}