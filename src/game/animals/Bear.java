package game.animals;

import edu.monash.fit2099.engine.actors.Actor;
import game.animals.behaviour.AttackBehaviour;
import game.animals.behaviour.WanderBehaviour;

public class Bear extends Animal{

    public Bear(Actor prey) {
        super("bear", 'B', 200);
        behaviours.put(1, new WanderBehaviour());
        behaviours.put(2, new AttackBehaviour(prey, 75, 80 ));
    }


}
