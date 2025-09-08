package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.TameAction;
import game.animals.behaviour.Collect;
import game.animals.behaviour.FollowBehaviour;
import game.animals.behaviour.Tamable;
import game.animals.behaviour.WanderBehaviour;

import java.util.ArrayList;
import java.util.List;

public class Deer extends Animal implements Tamable, Collect {

    private boolean isTamed = false;
    private Actor tamer = null;
    private final List<Item> collectedItems = new ArrayList<>();

//    private final Behaviour wanderBehaviour = new WanderBehaviour();

    private Behaviour followBehaviour = null;


    public Deer() {
        super("Deer", 'd', 50);
        behaviours.put(1, new WanderBehaviour());
    }

    @Override
    public boolean isTamed() {
        return isTamed;
    }

    @Override
    public void tame(Actor tamer) {
        this.isTamed = true;
        this.tamer = tamer;
        this.followBehaviour = new FollowBehaviour(tamer);
    }

    @Override
    public Actor getTamer() {
        return tamer;
    }


    @Override
    public void collectItems(GameMap map) {

        Location currentLocation = map.locationOf(this);
        List<Item> itemsCopy = new ArrayList<>(currentLocation.getItems());

        // Collect items from current location
        for (Item item : itemsCopy) {
            collectedItems.add(item);
            currentLocation.removeItem(item);
        }
    }



    private boolean hasApple(Actor actor) {
        for (Item item : actor.getItemInventory()) {

            if (item.toString().equals("Apple")) {
                return true;
            }

        }

        return false;

    }



    public void giveItems() {

        // if animal is tamed, or tamer doesn't exist, or no items
        if (!isTamed || tamer == null || collectedItems.isEmpty())
            return;


        for (Item item : collectedItems) {
            tamer.addItemToInventory(item);
        }

        collectedItems.clear();

    }

    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        if (isTamed) {
            collectItems(map);
            giveItems();

            //follow the tamer
            if (followBehaviour != null) {

                Action followAction = followBehaviour.generateAction(this, map);

                if (followAction != null) {
                    return followAction;
                }

            }


        }

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);

            if (action != null) {
                return action;
            }
        }
        return new DoNothingAction();
    }


    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {

        ActionList actions = super.allowableActions(otherActor, direction, map);

        //if not already tamed
        if (!isTamed && hasApple(otherActor)) {
            actions.add(new TameAction(this, otherActor));
        }

        return actions;

    }
}
