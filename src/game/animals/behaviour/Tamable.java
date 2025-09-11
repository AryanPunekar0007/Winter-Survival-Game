package game.animals.behaviour;

import edu.monash.fit2099.engine.actors.Actor;

public interface Tamable {

    boolean isTamed();  // check the animal tamed

    void tame(Actor actor); //tame animal

    Actor getTamer();   //get tamer of animal
    boolean hasAbility(TamingAbility ability);

}
