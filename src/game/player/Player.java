package game.player;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.animals.behaviour.TamingAbility;
import game.player.abilities.Abilities;
import game.player.actions.BareFist;
import game.player.actions.Drink;
import game.player.items.Bedroll;
import game.player.items.Bottle;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 */
public class Player extends Actor {

    private int drinkBottle = 5;


    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());
        this.addItemToInventory(new Bedroll());
        this.addItemToInventory(new Bottle());
        this.addNewStatistic(Abilities.HYDRATION, new BaseActorAttribute(20)); // Add hydration
        this.addNewStatistic(Abilities.WARMTH, new BaseActorAttribute(30)); // Add warmth
        this.addNewStatistic(Abilities.HITPOINTS, new BaseActorAttribute(100));
        this.enableAbility(TamingAbility.HOSTILE);
    }

    /**
     * Gets the current amount of water in the obttle
     * @return drink bottle
     */
    public int getDrinkBottle() {
        return drinkBottle;
    }


    /**
     * Decreases the players hydration level by one each turn (unless sleeping)
     * Increase thirst level, which in turn decreases hydration
     */
    public void decreaseHydration() {
        this.modifyAttribute(Abilities.HYDRATION, ActorAttributeOperation.DECREASE, 1);
    }

    /**
     * Decreases the players warmth level by one each turn (unless sleeping)
     */
    public void decreaseWarmth() {
        this.modifyAttribute(Abilities.WARMTH, ActorAttributeOperation.DECREASE, 1);
    }

    /**
     * Allows the player to drink from their bottle, restoring hydration
     * The player can use this at most 5 times
     */
    public void drink() {
        if (getDrinkBottle() > 0) {
            this.modifyAttribute(Abilities.HYDRATION, ActorAttributeOperation.INCREASE, 5);
            drinkBottle -= 1;

            // Cap at maximum of 20
            if (getHydration() > 20) {
                this.modifyAttribute(Abilities.HYDRATION, ActorAttributeOperation.UPDATE, 20);
            }

        }
    }


    /**
     *
     * Getter for hitpoints
     *
     * @return hitpoints
     */
    public int getHitpoints() {
        return this.getAttribute(Abilities.HITPOINTS);
    }

    /**
     *
     * Getter for hydration
     *
     * @return hydration
     */
    public int getHydration() {
        return this.getAttribute(Abilities.HYDRATION);
    }

    /**
     *
     * Getter for warmth level
     *
     * @return warmth level
     */
    public int getWarmth() {
        return this.getAttribute(Abilities.WARMTH);
    }

    /**
     * Handles the players turn logic
     * Checks conditions of hydration/warmth levels
     * Adds available actions
     * Decreases hydration and warmth while moving
     * Displays/updated stats
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return main menu
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // implement logic for dead actor
        if (getHydration() <= 0 || getWarmth() <= 0 || !isConscious() ) {
            display.println("Explorer is unconscious!");
            System.exit(0);
        }


        // Display stats
        display.println("Hitpoints: " + getHitpoints() + " Hydration: " + getHydration() + ", Warmth: " + getWarmth());


        // need drinking action
        if (getDrinkBottle() > 0) {
            actions.add(new Drink(this));
        }



        // need sleeping action USED AI FOR THIS NEED TO ACKNOWLEDGE
        if (lastAction.getNextAction() == null) {
            decreaseHydration();
            decreaseWarmth();
        }


        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}