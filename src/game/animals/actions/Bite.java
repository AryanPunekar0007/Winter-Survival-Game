package game.animals.actions;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;


/**
 *
 * Bite class that represents when a wolf bites an actor
 * Extends IntrsitcWeapon class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Bite extends IntrinsicWeapon {

    /**
     *
     * Constructs a Bite
     *
     */
    public Bite() {
        super(50, "bites", 50, "bite");
    }
}
