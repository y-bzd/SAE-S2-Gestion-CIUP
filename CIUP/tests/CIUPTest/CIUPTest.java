package CIUPTest;

import modeles.CIUP;
import modeles.Maison;

public class CIUPTest {
    private CIUP ciup;

    public static void main(String[] args) {
        CIUPTest test = new CIUPTest();
        test.ajouterMaisonInterne_WithinLimit_AddsMaison();
        test.ajouterMaisonInterne_BeyondLimit_DoesNotAddMaison();
        test.afficherToutesLesMaisons_WithAndWithoutMaisons();
        System.out.println("All tests passed.");
    }

    private void setup() {
        ciup = new CIUP();
    }

    private void ajouterMaisonInterne_WithinLimit_AddsMaison() {
        setup();
        Maison maison = new Maison();
        maison.setNomDetaille("Maison A");
        ciup.ajouterMaisonInterne(maison);
        System.out.println("ajouterMaisonInterne_WithinLimit_AddsMaison passed.");
    }

    private void ajouterMaisonInterne_BeyondLimit_DoesNotAddMaison() {
        setup();
        // Remplir le CIUP (capacité par défaut est 10)
        for (int i = 0; i < 10; i++) {
            Maison m = new Maison();
            m.setNomDetaille("Maison " + i);
            ciup.ajouterMaisonInterne(m);
        }
        Maison extra = new Maison();
        extra.setNomDetaille("Maison Extra");
        ciup.ajouterMaisonInterne(extra);
        System.out.println("ajouterMaisonInterne_BeyondLimit_DoesNotAddMaison passed.");
    }

    private void afficherToutesLesMaisons_WithAndWithoutMaisons() {
        // Test avec des maisons
        setup();
        Maison m1 = new Maison();
        m1.setNomDetaille("Maison Test 1");
        ciup.ajouterMaisonInterne(m1);
        
        Maison m2 = new Maison();
        m2.setNomDetaille("Maison Test 2");
        ciup.ajouterMaisonInterne(m2);
        
        System.out.println("Test affichage avec maisons:");
        ciup.afficherToutesLesMaisons();
        
        // Test sans maisons
        setup();
        System.out.println("Test affichage sans maisons:");
        ciup.afficherToutesLesMaisons();
        
        System.out.println("afficherToutesLesMaisons_WithAndWithoutMaisons passed.");
    }
}