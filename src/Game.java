package bureaucracy;

import java.util.Scanner;

/** The Game class sets up the world and contains the main game loop for user interaction.
 * It initializes locations, connects them, populates items and characters, and then listens for player input commands.
 * This class uses minimal static logic (only constants and the main method) and primarily instance methods for game flow.
 */
public class Game {
    private final Player player;
    private boolean gameOver;

    // Constant messages or values (to avoid magic numbers or strings in code)
    private static final String WELCOMEEEE = "Welcome to the Game! Type 'help' for commands.";

    public Game() {
        // Initialize game state
        player = new Player("Hero");  // default name; could prompt for name if desired
        gameOver = false;
        // Build the game world
        initializeWorld();
        // Start player at a default location
        player.setLocation(startLocation);
    }

    /** Sets up all locations, their connections, items, and characters. */
    private Location startLocation;
    private void initializeWorld() {
        // Create locations
        Location hall = new Location("Hall", "You are in a grand hallway with portraits on the walls.");
        Location kitchen = new Location("Kitchen", "A kitchen with the smell of old wood and spices.");
        Location garden = new Location("Garden", "You stand in a lush garden with a stone path.");

        // Connect locations (undirected connections for simplicity)
        hall.addConnection(Direction.EAST, kitchen);
        kitchen.addConnection(Direction.WEST, hall);
        hall.addConnection(Direction.SOUTH, garden);
        garden.addConnection(Direction.NORTH, hall);

        // Place items in locations
        kitchen.addItem(new Item("apple"));
        garden.addItem(new Item("key"));

        // Place an NPC in one location
        Character Saeid = new Character("Saeid", "The Saeid says, 'Good day to you.'");
        hall.setNpc(Saeid);

        // Set the starting location for the player
        startLocation = hall;
    }

    /** Starts the main game loop, reading player input and executing commands until game over. */
    public void start() {
        System.out.println(WELCOMEEEE);
        System.out.println(player.getLocation().getFullDescription());

        Scanner scanner = new Scanner(System.in);
        while (!gameOver) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;  // skip empty input
            }
            // Process the input command
            processCommand(input);
        }
        scanner.close();
        System.out.println("Thank you for playing. Goodbye!");
    }

    /** Processes a single player input command.
     * @param input the full input string from the player
     */
    private void processCommand(String input) {
        String[] parts = input.split("\\s+", 2);  // split into command and remainder
        String command = parts[0].toLowerCase();
        String argument = (parts.length > 1 ? parts[1].trim() : "");

        switch(command) {
            case "go":
            case "move":
                // Expect an argument for direction
                handleMove(argument);
                break;
            case "north": case "south": case "east": case "west":  // allow direct directions
                handleMove(command);
                break;
            case "look":
                doLook();
                break;
            case "take":
            case "grab":
                handleTake(argument);
                break;
            case "inventory":
            case "inv":
            case "i":
                showInventory();
                break;
            case "talk":
                handleTalk(argument);
                break;
            case "help":
            case "h":
                printHelp();
                break;
            case "quit":
            case "q":
                gameOver = true;
                System.out.println("Quitting the game...");
                break;
            default:
                System.out.println("I don't understand that command. Type 'help' to see available commands.");
        }
    }

    /** Handles movement commands by direction name. */
    private void handleMove(String directionInput) {
        if (directionInput == null || directionInput.isEmpty()) {
            System.out.println("Go where? (north, south, east, west)");
            return;
        }
        Direction dir = Direction.fromString(directionInput);
        if (dir == null) {
            System.out.println("Invalid direction. Try north, south, east, or west.");
            return;
        }
        Location current = player.getLocation();
        Location next = current.getConnection(dir);
        if (next != null) {
            player.setLocation(next);
            System.out.println("You go " + dir.getName() + " to the " + next.getName() + ".");
            System.out.println(next.getFullDescription());
        } else {
            System.out.println("You can't go that way.");
        }
    }

    /** Prints the description of the current location (and contents). */
    private void doLook() {
        Location loc = player.getLocation();
        System.out.println(loc.getFullDescription());
    }

    /** Handles the take command to pick up an item. */
    private void handleTake(String itemName) {
        if (itemName == null || itemName.isEmpty()) {
            System.out.println("Take what?");
            return;
        }
        Location loc = player.getLocation();
        if (!loc.hasItem(itemName)) {
            System.out.println("There is no '" + itemName + "' here to take.");
        } else {
            Item item = loc.removeItem(itemName);
            if (item != null) {
                player.addItem(item);
                System.out.println("You take the " + item.getName() + ".");
            }
        }
    }

    /** Displays the player's inventory. */
    private void showInventory() {
        System.out.println("You are carrying: " + player.getInventoryString());
    }

    /** Handles talking to an NPC. */
    private void handleTalk(String targetName) {
        if (targetName == null || targetName.isEmpty()) {
            System.out.println("Talk to whom?");
            return;
        }
        Character npc = player.getLocation().getNpc();
        if (npc == null || !npc.getName().equalsIgnoreCase(targetName)) {
            System.out.println("There is no one named '" + targetName + "' here to talk to.");
        } else {
            // Interaction
            System.out.println(npc.getName() + " says: \"" + npc.talk() + "\"");
        }
    }

    /** Prints the list of available commands (help text). */
    private void printHelp() {
        System.out.println("Available commands:");
        System.out.println("  go <direction> (or just type north/south/east/west) - move to another area");
        System.out.println("  look - examine your surroundings");
        System.out.println("  take <item> - pick up an item in the area");
        System.out.println("  inventory (or i) - check your inventory");
        System.out.println("  talk <name> - talk to a character in the area");
        System.out.println("  help - display this help message");
        System.out.println("  quit - exit the game");
    }

    /** Program entry point. Starts a new Game. */
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}


/*
 * References:
 * Oracle – Classes/Objects: https://docs.oracle.com/javase/tutorial/java/javaOO/classes.html
 * Oracle – Scanner (User Input): https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html
 * Oracle – String.split (regex): https://docs.oracle.com/javase/8/docs/api/java/lang/String.html#split-java.lang.String-
 * Oracle – Enum basics: https://docs.oracle.com/javase/tutorial/java/javaOO/enum.html
 * Oracle – StringBuilder: https://docs.oracle.com/javase/8/docs/api/java/lang/StringBuilder.html
 */
