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
import game.fruits.Apple;
import game.animals.actions.Bite;
import game.fruits.Hazelnut;
import game.player.actions.TameAction;
import game.animals.actions.DefendAction;
import game.animals.behaviour.*;

public class Wolf extends Animal implements Tamable, Hostile {

    private boolean isTamed = false;
    private Actor tamer = null;
    private Behaviour followBehaviour = null;


    public Wolf() {
        super("Wolf", 'e', 100);
        behaviours.put(2, new WanderBehaviour());
        behaviours.put(1, new AttackBehaviour());
        this.enableAbility(TamingAbility.HOSTILE);
    }


    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new Bite();
    }

    @Override
    public boolean isTamed() {
        return isTamed;
    }

    public void tame(Actor tamer) {
        this.isTamed = true;
        this.tamer = tamer;
        this.followBehaviour = new FollowBehaviour(tamer);

        this.removeCapability(TamingAbility.HOSTILE);
        this.addCapability(TamingAbility.TAMED);


        this.behaviours.clear();

        this.behaviours.put(1, new DefendBehaviour(tamer));
        this.behaviours.put(2, followBehaviour);  //addd follow
    }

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
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);


        if (!isTamed && (hasApple(otherActor) || hasHazelnut(otherActor)) ) {

            Item tamingItem = getTamingItem(otherActor);
            actions.add(new TameAction(this, otherActor, tamingItem));

        }

        return actions;
    }


}
