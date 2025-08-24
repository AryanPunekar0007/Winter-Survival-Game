package game.animals;

import game.animals.behaviour.WanderBehaviour;

public class Deer extends Animal{

    public Deer() {
        super("Deer", 'd', 50);
        behaviours.put(1, new WanderBehaviour());
    }


}
