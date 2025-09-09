package game.environment;

import edu.monash.fit2099.engine.items.Item;
import game.fruits.Apple;

public class AppleTree extends Tree {
    public AppleTree() {

        super('T', "Apple Tree", 3);

    }

    @Override protected Item createFruit() {
        return new Apple();
    }

}
