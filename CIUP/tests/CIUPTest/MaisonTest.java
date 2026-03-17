package CIUPTest;

import modeles.Maison;
import modeles.Etudiant;

/**
 * Tests unitaires pour la classe Maison.
 * @author Youcef
 */
public class MaisonTest {

    private Maison maison;

    public static void main(String[] args) {
        MaisonTest test = new MaisonTest();
        test.ajouterEtudiant_EtudiantValide_EtudiantAjoute();
        test.supprimerEtudiant_EtudiantPresent_EtudiantSupprime();
        test.contientEtudiant_EtudiantAjoute_EstContenu();
        test.ajouterEtudiant_MaisonPleine_EtudiantNonAjoute();
        System.out.println("Tous les tests ont réussi.");
    }

    private void setup() {
        maison = new Maison();
        maison.setNomDetaille("Maison Internationale");
        maison.setNbChambres(10); // Ajouté pour correspondre à la capacité par défaut
    }

    private void ajouterEtudiant_EtudiantValide_EtudiantAjoute() {
        setup();
        Etudiant e = new Etudiant("Jean", "Dupont");
        maison.ajouterEtudiant(e);
        assert maison.getNbEtudiants() == 1 : "L'étudiant n'a pas été ajouté.";
        System.out.println("ajouterEtudiant_EtudiantValide_EtudiantAjoute réussi.");
    }

    private void supprimerEtudiant_EtudiantPresent_EtudiantSupprime() {
        setup();
        Etudiant e = new Etudiant("Marie", "Curie");
        maison.ajouterEtudiant(e);
        maison.supprimerEtudiant(e);
        assert maison.getNbEtudiants() == 0 : "L'étudiant n'a pas été supprimé.";
        System.out.println("supprimerEtudiant_EtudiantPresent_EtudiantSupprime réussi.");
    }

    private void contientEtudiant_EtudiantAjoute_EstContenu() {
        setup();
        Etudiant e = new Etudiant("Albert", "Einstein");
        maison.ajouterEtudiant(e);
        assert maison.contientEtudiant(e) : "La maison devrait contenir l'étudiant.";
        System.out.println("contientEtudiant_EtudiantAjoute_EstContenu réussi.");
    }

    private void ajouterEtudiant_MaisonPleine_EtudiantNonAjoute() {
        setup();
        // Remplir la maison (capacité par défaut est 10)
        for (int i = 0; i < 10; i++) {
            maison.ajouterEtudiant(new Etudiant("Etudiant" + i, "Test"));
        }
        Etudiant e = new Etudiant("Extra", "Etudiant");
        maison.ajouterEtudiant(e);
        assert maison.getNbEtudiants() == 10 : "La maison ne devrait pas accepter plus de 10 étudiants.";
        System.out.println("ajouterEtudiant_MaisonPleine_EtudiantNonAjoute réussi.");
    }
}