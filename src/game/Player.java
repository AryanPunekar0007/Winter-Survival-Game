package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 */
public class Player extends Actor {
    private int hydration = 20;
    private int warmth = 30;
    private int hitpoints = 100;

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
    }

    /**
     * Gets the current amount of water in the obttle
     * @return
     */
    public int getDrinkBottle() {
        return drinkBottle;
    }


    /**
     * Decreases the players hydration level by one each turn (unless sleeping)
     */
    public void decreaseHydration() {
        hydration -= 1;
    }

    /**
     * Decreases the players warmth level by one each turn (unless sleeping)
     */
    public void decreaseWarmth() {
        warmth -= 1;
    }

    /**
     * Allows the player to drink from their bottle, restoring hydration
     * The player can use this at most 5 times
     */
    public void drink() {
        if (drinkBottle > 0) {

            hydration += 5;     //increase thirst level by 5, cancelling out the 1
            drinkBottle -= 1;

            if (hydration > 20) {   // cap at 20
                hydration = 20;
            }

        }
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
     * @return
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // implement logic for dead actor
        if (hydration <= 0 || warmth <= 0) {
            display.println("Explorer is unconscious! You lost.");
            System.exit(0);
        }


        // Display stats
        display.println("Hitpoints: " + hitpoints + " Hydration: " + hydration + ", Warmth: " + warmth);


        // need drinking action
        if (drinkBottle > 0) {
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