package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.animals.actions.AttackAction;
import game.animals.behaviour.TamingAbility;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * An abstract base class for animals that can be tamed and have various behaviors.
 * Extends the Actor class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 */
public abstract class Animal extends Actor {

    protected Map<Integer, Behaviour> behaviours = new HashMap<>();
    protected Set<TamingAbility> capabilities = new HashSet<>();


    /**
     *
     * Constructs a new animal
     *
     * @param name name of animal
     * @param dispChar display character representing the animal
     * @param hitPoints the initial health points of the animal
     */
    public Animal(String name, char dispChar, int hitPoints) {

        super(name, dispChar, hitPoints);
    }

    /**
     * Adds a new taming capability to this animal
     *
     * @param ability the taming ability
     */
    public void addCapability(TamingAbility ability) {
        this.capabilities.add(ability);
        this.addNewStatistic(ability, new BaseActorAttribute(1));
    }

    /**
     * Removes taming capability
     *
     * @param ability the taming ability
     */
    public void removeCapability(TamingAbility ability) {
        this.capabilities.remove(ability);
    }

    /**
     * Checks if animal has capability
     *
     * @param ability the ability
     * @return true if it has, false otherwise
     */
    public boolean hasAbility(TamingAbility ability) {
        return capabilities.contains(ability);
    }


    public void addTamingAbility(TamingAbility ability) {
        this.addCapability(ability);
    }

    public boolean hasTamingAbility(TamingAbility ability) {
        return this.hasAbility(ability);
    }



    /**
     *
     * Determines the animal's next action by checking all registered behaviors in order.
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return the action to perform
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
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
     * Returns the list of actions that other actors can perform on this animal
     * If actors have a weapon, they can attack the animal
     *
     * @param actor the Actor that might be performing attack
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        // only allow actions for people, not animals
        if (actor != this) {
            Weapon weapon = actor.getIntrinsicWeapon();

            //attack
            if (weapon != null) {
                actions.add(new AttackAction(this, weapon));
            }

        }

        return actions;
    }

}
