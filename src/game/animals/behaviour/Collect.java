package game.animals.behaviour;

import edu.monash.fit2099.engine.positions.GameMap;

public interface Collect {

    void collectItems(GameMap map);

    void giveItems(); //to the camper

}
