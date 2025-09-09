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
import java.util.Map;

public abstract class Animal extends Actor {

    protected Map<Integer, Behaviour> behaviours = new HashMap<>();


    public Animal(String name, char dispChar, int hitPoints) {

        super(name, dispChar, hitPoints);
    }


    public void addTamingAbility(TamingAbility ability) {
       this.addNewStatistic(ability, new BaseActorAttribute(1));
    }

    public boolean hasTamingAbility(TamingAbility ability) {
        return this.hasStatistic(ability);
    }


    // need to add wander around DONT IMPORT WANDER FROM DEMO CLASS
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

    @Override
    public ActionList allowableActions(Actor actor, String direction, GameMap map) {
        ActionList actions = new ActionList();


        if (actor != this) {
            Weapon weapon = actor.getIntrinsicWeapon();

            if (weapon != null) {
                actions.add(new AttackAction(this, weapon));
            }

        }

        return actions;
    }

}
