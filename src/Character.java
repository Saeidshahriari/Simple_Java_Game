package bureaucracy;


/** The Character class represents a non-player character (NPC) in a location.
 * It holds a name and a simple dialog that the NPC will say when interacted with.
 * Using a class for NPCs makes it easy to extend with more behaviors if needed.
 */
public class Character {
    private final String name;
    private final String dialogue;

    /** Constructs an NPC with a name and a dialogue line.
     * @param name the character's name
     * @param dialogue a message the character says when talked to
     */
    public Character(String name, String dialogue) {
        this.name = name;
        this.dialogue = dialogue;
    }

    /** @return the character's name */
    public String getName() {
        return name;
    }

    /**
     * Interact via talking to the character.
     * @return the dialogue line of this character (what they say in response)
     */
    public String talk() {
        return dialogue;
    }
}

/*
 * References
 * Oracle – Javadoc: https://www.oracle.com/technical-resources/articles/java/javadoc-tool.html
 * Oracle – Classes & Objects: https://docs.oracle.com/javase/tutorial/java/javaOO/classes.html
 * Oracle – Constructors: https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html
 * W3Schools – Encapsulation: https://www.w3schools.com/java/java_encapsulation.asp
 */