package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.Apple;
import game.Claw;
import game.Hazelnut;
import game.TameAction;
import game.animals.behaviour.AttackBehaviour;
import game.animals.behaviour.FollowBehaviour;
import game.animals.behaviour.Tamable;
import game.animals.behaviour.WanderBehaviour;

public class Bear extends Animal implements Tamable {

    private boolean isTamed = false;
    private Actor tamer = null;
    private Behaviour followBehaviour = null;
    private final Actor prey;


    public Bear(Actor prey) {
        super("bear", 'B', 200);
        this.prey = prey;
        behaviours.put(2, new WanderBehaviour());
        behaviours.put(1, new AttackBehaviour(prey));
    }

    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new Claw();
    }

    @Override
    public boolean isTamed() {
        return isTamed;
    }

    public void tame(Actor tamer) {
        this.isTamed = true;
        this.tamer = tamer;
        this.followBehaviour = new FollowBehaviour(tamer);

        this.behaviours.remove(1);  //remove attack
        this.behaviours.put(1, followBehaviour);  //addd follow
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

        if (isTamed && followBehaviour != null) {
            Action followAction = followBehaviour.generateAction(this, map);

            if (followAction != null) {
                return followAction;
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

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        System.out.println("Checking tame action for animal:");
        System.out.println("Is tamed: " + isTamed);
        System.out.println("Player inventory: " + otherActor.getItemInventory());
        System.out.println("Has apple: " + hasApple(otherActor));

        if (!isTamed && (hasApple(otherActor) || hasHazelnut(otherActor)) ) {
            System.out.println("Adding TameAction");
            Item tamingItem = getTamingItem(otherActor);
            actions.add(new TameAction(this, otherActor, tamingItem));
        }
        return actions;
    }


}
