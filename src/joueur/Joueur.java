package joueur;
import cell.Cell;
import java.util.HashMap;
import java.util.Map;
import tower.Tour;

/**
 * Represents a player in the game.
 * A player has money, lives and owned towers.
 */
public class Joueur {

    /** Current amount of money. */
    private int money;

    /** Current number of lives. */
    private int vie;

    /** Towers owned by the player. */
    private HashMap<Cell, Tour> tours;

    /**
     * Creates a new player with default values.
     * Money starts at 2500 and lives start at 20.
     */
    public Joueur() {
        this.money = 2500;
        this.vie = 20;
        this.tours = new HashMap<>();
    }

    /**
     * Returns the current amount of money.
     *
     * @return player money
     */
    public int getMoney() {
        return this.money;
    }

    /**
     * Returns the current number of lives.
     *
     * @return player lives
     */
    public int getVie() {
        return this.vie;
    }

    /**
     * Returns the player's towers.
     *
     * @return map of towers
     */
    public HashMap<Cell, Tour> getTours() {
        return this.tours;
    }

    /**
     * Adds money to the player.
     *
     * @param value amount to add
     */
    public void addMoney(int value) {
        if (value > 0) {
            this.money += value;
        }
    }

    /**
     * Removes money from the player if possible.
     *
     * @param value amount to remove
     * @return true if money was removed
     */
    public boolean removeMoney(int value) {
        if (value < 0) {
            return false;
        }
        if (this.money < value) {
            return false;
        }
        this.money -= value;
        return true;
    }

    /**
     * Removes lives from the player.
     *
     * @param value number of lives to remove
     */
    public void loseLife(int value) {
        if (value > 0) {
            this.vie -= value;
            if (this.vie < 0) {
                this.vie = 0;
            }
        }
    }

    /**
     * Old name kept for compatibility.
     *
     * @param value number of lives to remove
     */
    public void looseLife(int value) {
        loseLife(value);
    }

    /**
     * Checks if the player is dead.
     *
     * @return true if lives are 0 or less
     */
    public boolean isDead() {
        return this.vie <= 0;
    }

    /**
     * Checks if there is a tower at the given position.
     *
     * @param x x coordinate
     * @param y y coordinate
     * @return true if a tower exists
     */
    public boolean hasTowerAt(int x, int y) {
        return getTowerAt(x, y) != null;
    }

    /**
     * Returns the tower at the given position.
     *
     * @param x x coordinate
     * @param y y coordinate
     * @return the tower at this position, or null
     */
    public Tour getTowerAt(int x, int y) {
        for (Map.Entry<Cell, Tour> entry : this.tours.entrySet()) {
            Cell c = entry.getKey();
            if (c.getIndex1() == x && c.getIndex2() == y) {
                return entry.getValue();
            }
        }
        return null;
    }

    /**
     * Buys a tower if possible.
     *
     * @param t tower to buy
     * @return true if the tower was bought
     */
    public boolean buyTower(Tour t) {
        if (t == null) {
            return false;
        }

        Cell pos = t.getPosition();

        if (hasTowerAt(pos.getIndex1(), pos.getIndex2())) {
            return false;
        }

        if (!removeMoney(t.getCost())) {
            return false;
        }

        this.tours.put(pos, t);
        return true;
    }

    /**
     * Sells a tower.
     *
     * @param t tower to sell
     * @return true if the tower was sold
     */
    public boolean sellTower(Tour t) {
        if (t == null) {
            return false;
        }

        Cell keyToRemove = null;

        for (Map.Entry<Cell, Tour> entry : this.tours.entrySet()) {
            if (entry.getValue() == t) {
                keyToRemove = entry.getKey();
                break;
            }
        }

        if (keyToRemove == null) {
            return false;
        }

        this.tours.remove(keyToRemove);
        addMoney(t.getCost()-100);
        return true;
    }

    /**
     * Returns a text description of the player.
     *
     * @return player state
     */
    @Override
    public String toString() {
        return "money = " + this.money + ", vie = " + this.vie + ", tours = " + this.tours.size();
    }
}