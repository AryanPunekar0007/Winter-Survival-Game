package game;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

public abstract class Tree extends Ground {

    private int turns = 0;

    private final int randomDrops; // when the tree drops something

    public Tree(char displayChar, String name, int randomDrops) {
        super(displayChar, name);
        this.randomDrops = randomDrops;
    }

    @Override
    public void tick(Location location) {

        super.tick(location);  // Call parent tick
        turns++;

        // If interval is > 0 and enough turns have passed, drop the item
        if (randomDrops > 0 &&
                turns % randomDrops == 0) {

            dropItem(location);
        }

    }

    protected abstract void dropItem(Location location);


}
