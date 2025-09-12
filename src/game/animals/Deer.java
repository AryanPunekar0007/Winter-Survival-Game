package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.fruits.Apple;
import game.player.actions.TameAction;
import game.animals.behaviour.Collect;
import game.animals.behaviour.FollowBehaviour;
import game.animals.behaviour.Tamable;
import game.animals.behaviour.WanderBehaviour;

import java.util.ArrayList;
import java.util.List;


/**
 *
 * Wolf class that represents an animal that can be either hostile or tamed.
 * Implements tamable and collect interfaces
 * They can be tamed with apples
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Deer extends Animal implements Tamable, Collect {

    private boolean isTamed = false;
    private Actor tamer = null;
    private final List<Item> collectedItems = new ArrayList<>();

    private Behaviour followBehaviour = null;


    /**
     *
     * Creates a new deer animal
     *
     */
    public Deer() {
        super("Deer", 'd', 50);
        behaviours.put(1, new WanderBehaviour());
    }

    /**
     *
     * Checks if the deer is tamed
     *
     * @return true if tamed, false otherwise
     *
     */
    @Override
    public boolean isTamed() {
        return isTamed;
    }


    /**
     *
     * Tames the deer, making it friendly to the tamer and changing its behaviors
     * Removes hostile behavior and adds defensive/follow behaviors.
     *
     *
     *
     * @param tamer the actor who tamed the bear
     *
     */
    @Override
    public void tame(Actor tamer) {
        this.isTamed = true;
        this.tamer = tamer;
        this.followBehaviour = new FollowBehaviour(tamer);
    }


    /**
     *
     * Gets the actor who tamed the deer
     *
     *
     * @return the actor who tamed the deer
     */
    @Override
    public Actor getTamer() {
        return tamer;
    }


    /**
     *
     * Collects fruits from the deers current location and adjacent locations
     *
     *
     * @param map the game map
     */
    @Override
    public void collectItems(GameMap map) {

        Location currentLocation = map.locationOf(this);

        // Collect from current location, adjacent locations
        collectFromLocation(currentLocation);

        for (Exit exit : currentLocation.getExits()) {
            collectFromLocation(exit.getDestination());
        }


    }


    /**
     *
     * Collects fruits from a specific location and adds them to the deers collection.
     *
     * @param location the location to collect items from
     */
    public void collectFromLocation(Location location) {

        List<Item> itemsCopy = new ArrayList<>(location.getItems());

        // Collect items from current location
        for (Item item : itemsCopy) {

            if (isFruit(item)) {
                collectedItems.add(item);
                location.removeItem(item);
            }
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



    private boolean isFruit(Item item) {
        String itemName = item.toString().toLowerCase();

        return itemName.contains("apple");
    }


    /**
     *
     * Gives all collected fruits to the tamer and clears the deers collection
     * Only works if deer is tamed and has a tamer
     *
     */
    public void giveItems() {

        // if animal is tamed, or tamer doesn't exist, or no items
        if (!isTamed || tamer == null || collectedItems.isEmpty())
            return;



        System.out.println("\nDeer gives you " + collectedItems.size() + " fruit(s)!");


        for (Item item : collectedItems) {
            tamer.addItemToInventory(item);
        }



        collectedItems.clear();

    }

    /**
     * Deers turn logic: collects items, gives to tamer, and follows when tamed
     * Untamed deers just wander around
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the action to be performed this turn
     */
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        if (isTamed) {
            int itemsBefore = collectedItems.size();    //collect
            collectItems(map);
            giveItems();

            if (collectedItems.size() > itemsBefore) {  //if something was collected, show message
                display.println("Deer collected " + (collectedItems.size() - itemsBefore) +
                        " fruits!");

            }

            // Give items again (in case any were collected during this turn)
            giveItems();

            //follow the tamer if tamed
            if (followBehaviour != null) {

                Action followAction = followBehaviour.generateAction(this, map);

                if (followAction != null) {
                    return followAction;
                }

            }


        }

        //if not tamed
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);

            if (action != null) {
                return action;
            }
        }
        return new DoNothingAction();
    }


    /**
     *
     * Returns actions that other actors can perform on this deer
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return list of allowable actions
     */
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {

        ActionList actions = super.allowableActions(otherActor, direction, map);

        //if not already tamed and actor has an apple, allow tame
        if (!isTamed && hasApple(otherActor)) {
            actions.add(new TameAction(this, otherActor, new Apple()));
        }

        return actions;

    }
}
