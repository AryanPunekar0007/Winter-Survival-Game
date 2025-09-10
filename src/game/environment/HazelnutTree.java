package game.environment;

import edu.monash.fit2099.engine.items.Item;
import game.fruits.Hazelnut;

public class HazelnutTree extends Tree {

    public HazelnutTree() {

        super('A', "Hazeulnut Tree", 10);

    }

    @Override
    protected Item createFruit() {
        return new Hazelnut();
    }

}
