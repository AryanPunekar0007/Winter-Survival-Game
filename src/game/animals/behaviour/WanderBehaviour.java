package game.animals.behaviour;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.List;
import java.util.Random;

public class WanderBehaviour implements Behaviour {
    private final Random num = new Random();


    @Override
    public Action generateAction(Actor actor, GameMap map) {
        List<Exit> exits = map.locationOf(actor).getExits();

        if (exits.isEmpty()) {
            return null;
        }

        Exit exitChosen = exits.get(num.nextInt(exits.size()));
        return new MoveActorAction(exitChosen.getDestination(), exitChosen.getName());


    }
}
