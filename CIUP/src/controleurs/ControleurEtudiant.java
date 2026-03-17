package controleurs;

import vues.VueEtudiant;
import vues.DialogAjoutEtudiant;
import modeles.*;

import javax.swing.*;
import java.awt.event.*;

/**
 * Contrôleur gérant les interactions avec la vue des étudiants.
 * Cette classe gère les actions liées à la gestion des étudiants comme l'ajout,
 * la suppression, l'inscription dans une maison et la gestion des listes d'attente.
 */
public class ControleurEtudiant implements ActionListener {

    private VueEtudiant vue;
    private CIUP modele;
    private JFrame frame;
    GestionnaireVues vues;

    /**
     * Constructeur du contrôleur étudiant.
     * Initialise les connexions entre la vue et les différentes actions possibles.
     *
     * @param vue La vue des étudiants à contrôler
     * @param modele Le modèle CIUP contenant les données
     * @param frame La fenêtre principale de l'application
     * @param vues Le gestionnaire contenant toutes les vues de l'application
     */
    public ControleurEtudiant(VueEtudiant vue, CIUP modele, JFrame frame, GestionnaireVues vues) {
        this.vue = vue;
        this.modele = modele;
        this.frame = frame;
        this.vues = vues;

        // Enregistrer tous les boutons
        vue.getBoutonRetour().addActionListener(this);
        vue.getBoutonMaison().addActionListener(this);
        vue.getBoutonRestauration().addActionListener(this);
        vue.getBoutonAjouterEtudiant().addActionListener(this);
        vue.getBoutonSupprimerEtudiant().addActionListener(this);
        vue.getBoutonInscrireMaison().addActionListener(this);
        vue.getBoutonListeAttente().addActionListener(this);
    }

    /**
     * Gère les événements provenant des boutons de la vue étudiant.
     * Cette méthode traite les actions suivantes :
     * - Navigation entre les différentes vues
     * - Ajout d'un nouvel étudiant
     * - Suppression d'un étudiant
     * - Inscription d'un étudiant dans une maison
     * - Ajout d'un étudiant à une liste d'attente
     *
     * @param e L'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == vue.getBoutonRetour()) {
            frame.setContentPane(vues.vueAccueil);
        } 
        else if (src == vue.getBoutonMaison()) {
            frame.setContentPane(vues.vueMaison);
        } 
        else if (src == vue.getBoutonRestauration()) {
            frame.setContentPane(vues.vueRestauration);
        } 
        else if (src == vue.getBoutonAjouterEtudiant()) {
            // Création du dialogue
            DialogAjoutEtudiant dialog = new DialogAjoutEtudiant(frame);
            // Création du contrôleur pour le dialogue
            ControleurDialog controleurDialog = new ControleurDialog(dialog);
            // Affichage du dialogue
            dialog.setVisible(true);
            
            // Si le dialogue a été validé, on ajoute l'étudiant
            if (dialog.estValide()) {
                Etudiant nouvelEtudiant = dialog.getEtudiant();
                if (nouvelEtudiant != null) {
                    modele.ajouterEtudiant(nouvelEtudiant);
                    vue.getModeleListe().addElement(nouvelEtudiant);
                }
            }
        } 
        else if (src == vue.getBoutonSupprimerEtudiant()) {
            Etudiant e1 = vue.getListeEtudiants().getSelectedValue();
            if (e1 != null) {
                modele.supprimerEtudiant(e1);
                vue.getModeleListe().removeElement(e1);
            }
        } 
        else if (src == vue.getBoutonInscrireMaison()) {
            Etudiant etu = vue.getListeEtudiants().getSelectedValue();
            if (etu != null) {
                Maison[] maisons = modele.getListeMaisons();
                Maison maisonChoisie = (Maison) JOptionPane.showInputDialog(vue,
                        "Choisissez une maison :", "Inscription",
                        JOptionPane.QUESTION_MESSAGE, null, maisons, maisons[0]);
                if (maisonChoisie != null) {
                    etu.inscrireMaison(maisonChoisie);
                }
            }
        } 
        else if (src == vue.getBoutonListeAttente()) {
            Etudiant selected = vue.getListeEtudiants().getSelectedValue();
            if (selected == null) {
                JOptionPane.showMessageDialog(vue, "Veuillez sélectionner un étudiant.", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Sélection d'une maison
            Maison[] maisons = modele.getListeMaisons();
            if (maisons.length == 0) {
                JOptionPane.showMessageDialog(vue, "Aucune maison disponible.", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Maison maisonChoisie = (Maison) JOptionPane.showInputDialog(
                    vue,
                    "Sélectionnez une maison pour la liste d'attente :",
                    "Liste d'attente",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    maisons,
                    maisons[0]
            );

            if (maisonChoisie != null) {
                maisonChoisie.ajouterEnListeAttente(selected);
                JOptionPane.showMessageDialog(vue, "L'étudiant a été ajouté à la liste d'attente de " + maisonChoisie.getNomDetaille());
            }
        }

        frame.revalidate();
        frame.repaint();
    }
}
