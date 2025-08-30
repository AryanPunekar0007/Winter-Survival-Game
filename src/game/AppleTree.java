package game;

import edu.monash.fit2099.engine.positions.Location;

public abstract class AppleTree extends Tree {
    public AppleTree() {

        super('T', "Apple Tree", 3);

    }

    @Override
    protected void dropItem(Location location) {

        location.addItem(new Apple());

    }

}
