package controleurs;

import vues.*;
import modeles.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * Contrôleur principal de l'application CIUP.
 * Cette classe gère la navigation depuis la vue d'accueil vers les différentes
 * fonctionnalités de l'application (maisons, étudiants, restauration).
 * @author Yassine
 */
public class ControleurCIUP implements ActionListener {

    private CIUP modele;
    private JFrame frame;
    private GestionnaireVues vues;

    /**
     * Constructeur du contrôleur principal.
     * Initialise toutes les vues de l'application et leurs contrôleurs respectifs.
     *
     * @param modele Le modèle CIUP contenant les données
     * @param vueAccueil La vue d'accueil de l'application
     * @param frame La fenêtre principale de l'application
     */
    public ControleurCIUP(CIUP modele, VueCIUP vueAccueil, JFrame frame) {
        this.modele = modele;
        this.frame = frame;

        // Création des autres vues
        VueMaison vueMaison = new VueMaison(modele.getListeMaisons());
        VueEtudiant vueEtudiant = new VueEtudiant(modele.getTousLesEtudiants());
        VueRestauration vueResto = new VueRestauration(FactoryCIUP.creerRestauration().getMenu());

        this.vues = new GestionnaireVues(vueAccueil, vueMaison, vueEtudiant, vueResto);

        // Enregistrement des boutons accueil
        vueAccueil.getBoutonMaison().addActionListener(this);
        vueAccueil.getBoutonEtudiant().addActionListener(this);
        vueAccueil.getBoutonRestauration().addActionListener(this);

        // Connexion des autres contrôleurs
        new ControleurMaison(vues.vueMaison, modele, frame, vues);
        new ControleurEtudiant(vues.vueEtudiant, modele, frame, vues);
        new ControleurRestauration(vues.vueRestauration, modele, frame, vues);
    }

    /**
     * Gère les événements provenant des boutons de la vue d'accueil.
     * Cette méthode traite la navigation vers les différentes vues de l'application :
     * - Vue des maisons
     * - Vue des étudiants
     * - Vue de la restauration
     *
     * @param e L'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vues.vueAccueil.getBoutonMaison()) {
            frame.setContentPane(vues.vueMaison);
        } else if (src == vues.vueAccueil.getBoutonEtudiant()) {
            frame.setContentPane(vues.vueEtudiant);
        } else if (src == vues.vueAccueil.getBoutonRestauration()) {
            frame.setContentPane(vues.vueRestauration);
        }
        frame.revalidate();
        frame.repaint();
    }
}
