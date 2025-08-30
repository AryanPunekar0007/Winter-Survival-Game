package game;

import edu.monash.fit2099.engine.positions.Location;

public abstract class HazelnutTree extends Tree {

    public HazelnutTree() {

        super('A', "Hazeulnut Tree", 10);

    }

    @Override
    protected void dropItem(Location location) {

        location.addItem(new Hazelnut());

    }

}
