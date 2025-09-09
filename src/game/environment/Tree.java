package game.environment;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

public class Tree extends Ground {

    protected final int dropInterval;
    protected int turnCounter = 0;
    protected final Random random = new Random();


    public Tree(char displayChar, String name, int dropInterval) {
        super(displayChar, name);
        this.dropInterval = dropInterval;
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        turnCounter++;

        if (turnCounter % dropInterval == 0) {
            dropFruitInSurroundings(location);
        }

    }

    protected void dropFruitInSurroundings(Location treeLocation) {

        // Use exits to get adjacent locations
        List<Exit> exits = treeLocation.getExits();

        if (!exits.isEmpty()) {
            Exit randomExit = exits.get(random.nextInt(exits.size()));
            Location dropLocation = randomExit.getDestination();
            Item fruit = createFruit();

            if (fruit != null) {
                dropLocation.addItem(fruit);
            }

        }



    }

    protected Item createFruit() {
        return null;
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }


}