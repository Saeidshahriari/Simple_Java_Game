package bureaucracy;

/** The Item class represents a tangible object in the game that the player can collect.
 * Each item has a name used to identify it in commands.
 * This class is kept minimal as per single-responsibility: it only handles item properties.
 */
public class Item {
    private final String name;

    /** Constructs an Item with the given name.
     * @param name the name of the item (used for identification in commands)
     */
    public Item(String name) {
        this.name = name;
    }

    /** @return the name of this item */
    public String getName() {
        return name;
    }

    /** @return a string representation (the item name) */
    @Override
    public String toString() {
        return name;
    }
}
/*
 * Reference1: https://docs.oracle.com/javase/tutorial/java/javaOO/classes.html
 * Reference2: https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html
 * Reference3: https://www.w3schools.com/java/java_encapsulation.asp
 */