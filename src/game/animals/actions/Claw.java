package game.animals.actions;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;


/**
 *
 * Claw class that represents when a bear claws an actor
 * Extends IntrsitcWeapon class
 *
 * @author Aryan Punekar
 * @version 1.0.0
 *
 */
public class Claw extends IntrinsicWeapon {

    /**
     *
     * Constructs a Claw
     *
     */
    public Claw() {
        super(75, "claws", 80, "claw");
    }
}
