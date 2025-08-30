package game;

import edu.monash.fit2099.engine.positions.Location;

public abstract class YewberryTree extends Tree {

    public YewberryTree() {

        super('Y', "Yewberry Tree", 5);

    }

    @Override
    protected void dropItem(Location location) {

        location.addItem(new Yewberry());

    }

}
