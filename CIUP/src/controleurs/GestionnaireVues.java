package controleurs;

import vues.*;

/**
 * Gestionnaire centralisant l'accès à toutes les vues de l'application.
 * Cette classe permet de faciliter la navigation entre les différentes vues
 * en les stockant dans une seule instance accessible par les contrôleurs.
 * @author Yassine
 */
public class GestionnaireVues {
    public VueCIUP vueAccueil;
    public VueMaison vueMaison;
    public VueEtudiant vueEtudiant;
    public VueRestauration vueRestauration;

    public GestionnaireVues(VueCIUP accueil, VueMaison maison, VueEtudiant etudiant, VueRestauration resto) {
        this.vueAccueil = accueil;
        this.vueMaison = maison;
        this.vueEtudiant = etudiant;
        this.vueRestauration = resto;
    }
}
