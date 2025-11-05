# Game

A small text-based adventure game about surviving administrative chaos. Navigate locations, talk to characters, pick up and drop items, and complete tasks before your blood pressure explodes.

> **Student:** Saeid Shahriari — Applied Computer Sciences at VUB  

---

## ✨ Features
- **Exploration:** Move between locations with cardinal directions (north/south/east/west).  
- **Inventory & Items:** Pick up, drop, and list items to solve tasks.  
- **NPC Interactions:** Talk to characters for hints or to progress.  
- **Progress & Win/Lose:** Finish all required tasks to win; reaching critical blood pressure results in a game over. fileciteturn0file0

---

## 🕹️ Gameplay & Commands
From the in-game help and project report, the supported commands include:  
`look`, `go <north|south|east|west>`, `take <item>`, `drop <item>`, `talk <character>`, `inventory`, `help`, `quit`.  
Example flow: start with `help`, `take passport`, `go east`, `talk help`, then `progress fill form a37` when conditions are met. Win by completing all tasks; lose if blood pressure hits 200. fileciteturn0file0

---

## 🧱 Project Structure
```
src/
   Character.java     # NPC definition & behavior
   Direction.java     # Direction enum (no magic strings)
   Game.java          # Main loop, command parsing, world orchestration
   Item.java          # Item model
   Location.java      # Rooms/places and connections
   Player.java        # Player state, inventory, stats (e.g., blood pressure)
```
Design choices emphasize **Single Responsibility**, **encapsulation** (private fields + getters/setters), **enums** for strong typing, and **input validation** for robustness. Static constants (e.g., `MAX_INVENTORY_SIZE`) centralize fixed values. fileciteturn0file0

---

## 🚀 Run Locally (No build tool)
> Requires **JDK 11+** (JDK 17 recommended). On Windows paths with spaces, always use quotes.

**From project root (where `src/` lives):**
```powershell
# Windows PowerShell
cd "D:\Java\..."
mkdir out
javac -d out src...\*.java
java -cp out Game
```

**macOS/Linux:**
```bash
cd "/path/to/..."
mkdir -p out
javac -d out src/.../*.java
java -cp out Game
```

---

## 🧪 Manual Test Ideas
- Move through all directions from the start room and verify expected transitions.  
- Try invalid commands (`go up`, `take unknown`) to confirm graceful error messages.  
- Inventory edge cases: pick up to max capacity; dropping an item frees capacity.  
- Blood-pressure boundary: verify losing at threshold and winning after final task.

---

## 📦 Repository Layout
- `src/` — game source code (Java).  
- `.gitignore` — IDE/build/OS ignores.  
- `LICENSE` — choose MIT/Apache-2.0 as appropriate.

---

## 🔐 License
See `LICENSE`
