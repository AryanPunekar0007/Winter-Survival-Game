package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 */
public class Player extends Actor {
    private int hydration = 20;
    private int warmth = 30;
    private Bottle bottle;
    private Bedroll bedroll;
    private boolean hasBedroll = true;
    private boolean hasBedrollDropped = false;
    private boolean isSleeping = false;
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
        this.bottle = new Bottle();
        this.bedroll = new Bedroll();
        addItemToInventory(bottle.getPortableItem());
        addItemToInventory(bedroll.getPortableItem());
    }

    // Getters
    public int getDrinkBottle() {
        return drinkBottle;
    }


    // Setter for methods (so each time player moves, these could be called)
    public void decreaseHydration() {
        hydration -= 1;
    }

    public void decreaseWarmth() {
        warmth -= 1;
    }

    public void drink() {
        if (drinkBottle > 0) {

            hydration += 4;     //increase thirst level by 4
            drinkBottle -= 1;

            if (hydration > 20) {   // cap at 20
                hydration = 20;
            }

        }
    }

    public void checkSleep(boolean sleeping) {  // need to pass as a parameter for boolean
        isSleeping = sleeping;
    }

    public void dropBedroll() {
        hasBedroll = false;
        hasBedrollDropped = true;
    }



    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // implement logic for dead actor
        if (hydration <= 0 || warmth <= 0) {
            display.println("Explorer is unconscious! You lost.");

            DoNothingAction gameOver = new DoNothingAction();
            return gameOver;
        }

        // only decrease warmth and hydration when not sleeping
        if (!isSleeping) {
            decreaseHydration();
            decreaseWarmth();
        }

        // need drinking action
        if (drinkBottle > 0) {
            actions.add(new Drink(this));
        }


        // need sleeping action
//        actions.add(new Sleep(this));


        // need bedroll action



        // Display stats
        display.println("Hitpoints: " + "Hydration: " + hydration + ", Warmth: " + warmth);

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}