package bureaucracy;

import java.util.List;
import java.util.ArrayList;

/** The Player class represents the game’s player.
 * It tracks the player's name, current location, and the items in their inventory.
 * Encapsulation: fields are private, with public getters/setters to access them:contentReference{index=31}.
 */
public class Player {
    private final String name;
    private Location currentLocation;
    private final List<Item> inventory;

    /** Constructs a Player with a name and empty inventory.
     * @param name the player's name or identifier
     */
    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
    }

    /** @return the player's name */
    public String getName() {
        return name;
    }

    /** @return the current Location the player is in */
    public Location getLocation() {
        return currentLocation;
    }

    /** Sets the player's current location.
     * @param location the Location to move the player to
     */
    public void setLocation(Location location) {
        this.currentLocation = location;
    }

    /** Adds an item to the player's inventory.
     * @param item the Item to add
     */
    public void addItem(Item item) {
        if (item != null) {
            inventory.add(item);
        }
    }

    /** @return a list of item names the player carries (for display) */
    public String getInventoryString() {
        if (inventory.isEmpty()) {
            return "nothing";
        }
        // Join item names with commas
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inventory.size(); i++) {
            sb.append(inventory.get(i).getName());
            if (i < inventory.size() - 1) sb.append(", ");
        }
        return sb.toString();
    }
}

/*
 * References:
 * Oracle – Classes/Objects: https://docs.oracle.com/javase/tutorial/java/javaOO/classes.html
 * Oracle – Constructors: https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html
 * Oracle – List / ArrayList:
   https://docs.oracle.com/javase/8/docs/api/java/util/List.html
   https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
 * W3Schools – Encapsulation: https://www.w3schools.com/java/java_encapsulation.asp
 * Oracle – String (equalsIgnoreCase): https://docs.oracle.com/javase/8/docs/api/java/lang/String.html#equalsIgnoreCase-java.lang.String-
 * Oracle – StringBuilder: https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuilder.html
 */