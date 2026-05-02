import java.util.Scanner;

/**
 * Interactive launcher for livrable 6.
 * The user chooses the game version before the start.
 */
public class Livrable6a {

    /**
     * Reads an integer safely.
     *
     * @param sc  scanner
     * @param msg message
     * @return entered integer
     */
    private static int askInt(Scanner sc, String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print(msg);
        }
        return sc.nextInt();
    }

    /**
     * Main launcher.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choisis la version du jeu :");
        System.out.println("1 plateau a interactif");
        System.out.println("2 plateau b interactif");
        System.out.println("3 plateau a automatique");
        System.out.println("4 plateau b automatique");

        int choice = askInt(sc, "> ");
        int largeur = askInt(sc, "largeur: ");
        int hauteur = askInt(sc, "hauteur: ");

        if (choice == 1) {
            Livrable5a.main(new String[] {
                    String.valueOf(largeur),
                    String.valueOf(hauteur),
                    "15"
            });
        } else if (choice == 2) {
            int nbChemins = askInt(sc, "nombre de chemins: ");
            Livrable5b.main(new String[] {
                    String.valueOf(largeur),
                    String.valueOf(hauteur),
                    String.valueOf(nbChemins)
            });
        } else if (choice == 3) {
            Livrable6b.runAutoA(largeur, hauteur);
        } else if (choice == 4) {
            int nbChemins = askInt(sc, "nombre de chemins: ");
            Livrable6b.runAutoB(largeur, hauteur, nbChemins);
        } else {
            System.out.println("choix invalide");
        }
    }
}