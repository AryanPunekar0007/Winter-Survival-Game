package game;

import edu.monash.fit2099.engine.items.Item;

public class Bedroll {
    private PortableItem portableItem;

    // Constructor
    public Bedroll() {
        this.portableItem = new PortableItem("Bedroll", '=');
    }

    // Getter
    public PortableItem getPortableItem() {
        return portableItem;
    }

}
