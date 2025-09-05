package game;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class YewberryTree extends Tree {

    public YewberryTree() {

        super('Y', "Yewberry Tree", 5);

    }

    @Override
    protected Item createFruit() {
        return new YewBerry();
    }

}
