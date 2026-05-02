package tower;

/**
 * Represents a projectile fired by a tower.
 */
public class Projectile {
    private String nom;
    private int degat;
    /** The type of effect. */
    public Effect typeEffet;

   /**
     * Constructs a new Projectile.
     * @param nom       The name or description.
     * @param degat     The amount of damage.
     * @param typeEffet The type of effect.
     */
    public Projectile(String nom, int degat, Effect typeEffet) {
        this.nom = nom;
        this.degat = degat;
        this.typeEffet = typeEffet;
    }

    /**
     * Returns the damage.
     * @return the amount of damage.
     */
    public int getDegat() { return degat; }

    /**
     * Returns the effect.
     * @return the effect type.
     */
    public Effect getTypeEffet() { return typeEffet; }
    
    /**
     * Increases damage.
     */
    public void levelUpDegat(){
        this.degat +=1;
    }

    /**
     * Decreases damage.
     */
    public void levelDownDegat(){
        this.degat -=1; 
    }
}