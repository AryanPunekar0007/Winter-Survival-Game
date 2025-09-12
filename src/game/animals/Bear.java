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
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.animals.actions.DefendAction;
import game.fruits.Apple;
import game.animals.actions.Claw;
import game.fruits.Hazelnut;
import game.player.actions.TameAction;
import game.animals.behaviour.*;

/**
 *
 * Bear class that represents an animal that can be either hostile or tamed.
 * Implements tamable and hostile interfaces
 * They can be tamed with either apples or hazelnuts
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Bear extends Animal implements Tamable, Hostile {

    private boolean isTamed = false;
    private Actor tamer = null;
    private Behaviour followBehaviour = null;
    private boolean hasActedThisTurn = false;


    /**
     *
     * Constructs a bear animal
     *
     */
    public Bear() {
        super("Bear", 'B', 200);
        behaviours.put(2, new WanderBehaviour());
        behaviours.put(1, new AttackBehaviour());
        this.enableAbility(TamingAbility.HOSTILE);
    }


    /**
     * Gets bear weapon
     *
     * @return claw weapon
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new Claw();
    }

    /**
     *
     * Checks if the bear is tamed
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
     * Tames the bear, making it friendly to the tamer and changing its behaviors
     * Removes hostile behavior and adds defensive/follow behaviors.
     *
     *
     *
     * @param tamer the actor who tamed the bear
     *
     */
    public void tame(Actor tamer) {
        this.isTamed = true;
        this.tamer = tamer;
        this.followBehaviour = new FollowBehaviour(tamer);

        this.removeCapability(TamingAbility.HOSTILE);
        this.addCapability(TamingAbility.TAMED);

        this.behaviours.clear();


//        this.behaviours.put(1, new DefendBehaviour(tamer));
        this.behaviours.put(2, followBehaviour);  //addd follow
    }

    public void setHasActedThisTurn(boolean value) {
        this.hasActedThisTurn = value;
    }


    /**
     *
     * Gets the actor who tamed the bear
     *
     *
     * @return the actor who tamed the bear
     */
    @Override
    public Actor getTamer() {
        return tamer;
    }



    private boolean hasApple(Actor actor) {
        for (Item item : actor.getItemInventory()) {

            if ("Apple".equals(item.toString())) {
                return true;
            }

        }
        return false;
    }

    private boolean hasHazelnut(Actor actor) {
        for (Item item : actor.getItemInventory()) {

            if ("Hazelnut".equals(item.toString())) {
                return true;
            }

        }
        return false;
    }


    private Item getTamingItem(Actor actor) {

        for (Item item : actor.getItemInventory()) {
            if ("Apple".equals(item.toString())) {
                return new Apple();
            }
        }

        for (Item item : actor.getItemInventory()) {
            if ("Hazelnut".equals(item.toString())) {
                return new Hazelnut();
            }
        }

        return new Apple();


    }

    /**
     *
     * Determines the bear's next action based on its current state
     * Uses different behaviors depending on whether it's tamed or hostile
     *
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the action to be performed this turn
     */

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        if (hasActedThisTurn) {

            // Bear already acted skip turn
            hasActedThisTurn = false;

            return new DoNothingAction();

        }

        return super.playTurn(actions, lastAction, map, display);

    }

    /**
     *
     * Returns actions that other actors can perform on this bear
     * Allows attacking (if hostile) and taming (if untamed and actor has fruit)
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // If bear not tamed AND actor has fruit, add tame option
        if (!isTamed && (hasApple(otherActor) || hasHazelnut(otherActor)) ) {

            Item tamingItem = getTamingItem(otherActor);
            actions.add(new TameAction(this, otherActor, tamingItem));

        }

        //FOR COMMANDING
        if (isTamed && otherActor.equals(tamer)) {
            Location bearLocation = map.locationOf(this);

            for (Exit exit : bearLocation.getExits()) {
                if (exit.getDestination().containsAnActor()) {

                    Actor target = exit.getDestination().getActor();

                    if (target.hasAbility(TamingAbility.HOSTILE)) {
                        actions.add(new DefendAction(this, target, tamer));

                    }
                }


            }
        }



        return actions;
    }

}
