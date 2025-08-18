package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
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
    }

    // Getter for each attribute
    public int getHydration() {
        return hydration;
    }

    public int getWarmth() {
        return warmth;
    }

    public boolean getHasBedroll() {
        return hasBedroll;
    }

    public boolean getHasBedrollDropped() {
        return  hasBedrollDropped;
    }

    public boolean isSleeping() {
        return isSleeping;
    }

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
        hydration += 4;     //increase thirst level by 4
        drinkBottle -= 1;   // decrease bottle use by 1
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

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}