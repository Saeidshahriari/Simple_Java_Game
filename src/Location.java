package bureaucracy;

import java.util.*;

/** The Location class represents a place in the game world.
 * It has a name, a description, a list of items, an optional NPC, and connections to neighboring locations.
 * This class provides methods to add/remove items and to get connected locations by direction.
 */
public class Location {
    private final String name;
    private final String description;
    private final List<Item> items;
    private final Map<Direction, Location> connections;
    private Character npc;  // one NPC in this location (null if none)

    /** Constructs a new Location.
     * @param name short name of the location (e.g., "Kitchen")
     * @param description a longer description of the location
     */
    public Location(String name, String description) {
        this.name = name;
        this.description = description;
        this.items = new ArrayList<>();
        this.connections = new HashMap<>();
        this.npc = null;
    }

    /** @return the name of this location */
    public String getName() {
        return name;
    }

    /** Places an item in this location.
     * @param item the Item to add to the location
     */
    public void addItem(Item item) {
        if (item != null) {
            items.add(item);
        }
    }

    /** Removes an item from this location by name (case-insensitive).
     * @param itemName the name of the item to remove
     * @return the Item removed, or null if not found
     */
    public Item removeItem(String itemName) {
        Iterator<Item> it = items.iterator();
        while (it.hasNext()) {
            Item item = it.next();
            if (item.getName().equalsIgnoreCase(itemName)) {
                it.remove();
                return item;
            }
        }
        return null;
    }

    /** @return true if this location contains an item with the given name */
    public boolean hasItem(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return true;
            }
        }
        return false;
    }

    /** Sets a connection from this location to another.
     * @param direction the Direction of the connection (e.g., NORTH)
     * @param neighbor the neighboring Location in that direction
     */
    public void addConnection(Direction direction, Location neighbor) {
        connections.put(direction, neighbor);
    }

    /** Gets the neighboring location in a given direction.
     * @param direction the direction to look
     * @return the Location in that direction, or null if none
     */
    public Location getConnection(Direction direction) {
        return connections.get(direction);
    }

    /** Places a character (NPC) in this location.
     * @param character the Character to set (null to remove any NPC)
     */
    public void setNpc(Character character) {
        this.npc = character;
    }

    /** @return the NPC in this location, or null if none */
    public Character getNpc() {
        return npc;
    }

    /** Provides a full description of the location including items and NPC.
     * @return a string describing the location, its items, and any character present.
     */
    public String getFullDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(description);
        if (!items.isEmpty()) {
            sb.append("\nYou see here: ");
            for (int i = 0; i < items.size(); i++) {
                sb.append(items.get(i).getName());
                if (i < items.size() - 1) sb.append(", ");
            }
            sb.append(".");
        }
        if (npc != null) {
            sb.append("\n").append("There is someone here: ").append(npc.getName()).append(".");
        }
        return sb.toString();
    }
}

/*
 * Reference:
 * Oracle – Classes: https://docs.oracle.com/javase/tutorial/java/javaOO/classes.html
 * Oracle – Map Interface: https://docs.oracle.com/javase/8/docs/api/java/util/Map.html
 * Oracle – List Interface: https://docs.oracle.com/javase/8/docs/api/java/util/List.html
 * Oracle – HashMap Class: https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html
 * Oracle – ArrayList Class: https://docs.oracle.com/javase/8/docs/api/java/util/ArrayList.html
 */