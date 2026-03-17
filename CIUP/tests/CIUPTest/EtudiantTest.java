package CIUPTest;

import modeles.Etudiant;
import modeles.Maison;

public class EtudiantTest {
    private Etudiant etudiant;
    private Maison maison;

    public static void main(String[] args) {
        EtudiantTest test = new EtudiantTest();
        test.inscrireMaison_MaisonNonPleine_EtudiantAjoute();
        test.inscrireMaison_MaisonPleine_EtudiantNonAjoute();
        test.afficherDetails_EtudiantValide_AucuneException();
        System.out.println("Tous les tests ont réussi !");
    }

    private void setup() {
        etudiant = new Etudiant();
        maison = new Maison();
        maison.setNomDetaille("Maison de Test");
        
        // Initialisation de l'étudiant
        etudiant.setNom("Dupont");
        etudiant.setPrenom("Jean");
        etudiant.setNationalite("Française");
        etudiant.setAnneeInscription(2023);
        etudiant.setDateDeNaissance("01/01/2000");
        etudiant.setNumEtudiant(12345);
        etudiant.setFormation("Informatique");
    }

    private void inscrireMaison_MaisonNonPleine_EtudiantAjoute() {
        setup();
        
        assert maison.getNbEtudiants() == 0 : "La maison devrait être vide initialement";
        
        etudiant.inscrireMaison(maison);
        
        assert maison.getNbEtudiants() == 1 : "La maison devrait contenir 1 étudiant";
        assert maison.contientEtudiant(etudiant) : "La maison devrait contenir l'étudiant inscrit";
        System.out.println("inscrireMaison_MaisonNonPleine_EtudiantAjoute passé.");
    }

    private void inscrireMaison_MaisonPleine_EtudiantNonAjoute() {
        setup();

        for (int i = 0; i < 10; i++) {
            Etudiant tempEtudiant = new Etudiant();
            tempEtudiant.setNom("Etudiant" + i);
            maison.ajouterEtudiant(tempEtudiant);
        }

        assert maison.getNbEtudiants() == 10 : "La maison devrait être pleine (10 étudiants)";
        
        etudiant.inscrireMaison(maison);
        
        assert maison.getNbEtudiants() == 10 : "La maison devrait rester pleine";
        assert !maison.contientEtudiant(etudiant) : "L'étudiant ne devrait pas être dans la maison pleine";
        System.out.println("inscrireMaison_MaisonPleine_EtudiantNonAjoute passé.");
    }

    private void afficherDetails_EtudiantValide_AucuneException() {
        setup();
        try {
            etudiant.afficherDetails();
            System.out.println("afficherDetails_EtudiantValide_AucuneException passé.");
        } catch (Exception e) {
            assert false : "afficherDetails ne devrait pas lever d'exception";
        }
    }
}
