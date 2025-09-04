package game;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class HazelnutTree extends Tree {

    public HazelnutTree() {

        super('A', "Hazeulnut Tree", 10);

    }

    @Override
    protected Item createFruit() {
        return new Hazelnut();
    }

}
