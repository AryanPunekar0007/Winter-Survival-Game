package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

public abstract class Animal extends Actor {

    public Animal(String name, char dispChar, int hitPoints) {

        super(name, dispChar, hitPoints);
    }

    // need to add wander around DONT IMPORT WANDER FROM DEMO CLASS
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new WanderBehaviour().getAction(this.map);
    }
}
