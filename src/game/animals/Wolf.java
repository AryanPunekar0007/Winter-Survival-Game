package game.animals;

import edu.monash.fit2099.engine.actors.Actor;
import game.animals.behaviour.AttackBehaviour;
import game.animals.behaviour.WanderBehaviour;

public class Wolf extends Animal{

    public Wolf(Actor prey) {
        super("wolf", 'e', 100);
        behaviours.put(1, new WanderBehaviour());
        behaviours.put(2, new AttackBehaviour(prey, 50, 50));
    }

}
