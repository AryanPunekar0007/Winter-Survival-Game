package game;

import edu.monash.fit2099.engine.items.Item;

/**
 * A subclass of Item just to instantiate it
 * Adds no new logic and only exists because Item is abstract.
 */
public class PortableItem extends Item {
    public PortableItem(String name, char displayChar) {
        super(name, displayChar, true); // Always portable
    }
}
