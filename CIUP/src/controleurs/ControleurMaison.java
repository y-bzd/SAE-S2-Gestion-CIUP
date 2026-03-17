package controleurs;

import vues.VueMaison;
import vues.DialogAjoutMaison;
import modeles.*;

import javax.swing.*;
import java.awt.event.*;

/**
 * Contrôleur gérant les interactions avec la vue des maisons.
 * Cette classe gère les actions liées à la gestion des maisons comme l'ajout,
 * la suppression et l'affichage des détails d'une maison.
 * @author Adil
 */
public class ControleurMaison implements ActionListener {

    private VueMaison vue;
    private CIUP modele;
    private JFrame frame;
    GestionnaireVues vues;

    /**
     * Constructeur du contrôleur maison.
     * Initialise les connexions entre la vue et les différentes actions possibles.
     * Configure également le listener pour l'affichage des détails d'une maison en double-cliquant.
     *
     * @param vue La vue des maisons à contrôler
     * @param modele Le modèle CIUP contenant les données
     * @param frame La fenêtre principale de l'application
     * @param vues Le gestionnaire contenant toutes les vues de l'application
     */
    public ControleurMaison(VueMaison vue, CIUP modele, JFrame frame, GestionnaireVues vues) {
        this.vue = vue;
        this.modele = modele;
        this.frame = frame;
        this.vues = vues;

        // Connexion des boutons
        vue.getBoutonRetour().addActionListener(this);
        vue.getBoutonRestauration().addActionListener(this);
        vue.getBoutonEtudiant().addActionListener(this);
        vue.getBoutonAjouterMaison().addActionListener(this);
        vue.getBoutonSupprimerMaison().addActionListener(this);
        
        vue.getListeMaisons().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Maison maison = vue.getListeMaisons().getSelectedValue();
                    if (maison != null) {
                        String details =
                            "Nom : " + maison.getNomDetaille() + "\n" +
                            "Nationalité : " + maison.getNationalite() + "\n" +
                            "Directeur : " + maison.getDirecteur() + "\n" +
                            "Localisation : " + maison.getLocalisationGPS() + "\n" +
                            "Chambres : " + maison.getNbChambres() + "\n\n" +
                            "Étudiants inscrits :\n";

                        for (int i = 0; i < maison.getNbEtudiants(); i++) {
                            Etudiant e1 = maison.getEtudiant(i);
                            if (e1 != null)
                                details += " - " + e1.getPrenom() + " " + e1.getNom() + "\n";
                        }

                        details += "\nListe d'attente :\n";
                        for (int i = 0; i < maison.getNbAttente(); i++) {
                            Etudiant e2 = maison.getEtudiantAttente(i);
                            if (e2 != null)
                                details += " * " + e2.getPrenom() + " " + e2.getNom() + "\n";
                        }

                        JOptionPane.showMessageDialog(vue, details, "Détails Maison", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });
    }

    /**
     * Gère les événements provenant des boutons de la vue maison.
     * Cette méthode traite les actions suivantes :
     * - Navigation entre les différentes vues
     * - Ajout d'une nouvelle maison
     * - Suppression d'une maison (sauf la Maison Internationale)
     *
     * @param e L'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == vue.getBoutonRetour()) {
            frame.setContentPane(vues.vueAccueil);
        }
        else if (source == vue.getBoutonEtudiant()) {
            frame.setContentPane(vues.vueEtudiant);
        } else if (source == vue.getBoutonRestauration()) {
            frame.setContentPane(vues.vueRestauration);
        }
        else if (source == vue.getBoutonAjouterMaison()) {
            // Création du dialogue
            DialogAjoutMaison dialog = new DialogAjoutMaison(frame);
            // Création du contrôleur pour le dialogue
            ControleurDialog controleurDialog = new ControleurDialog(dialog);
            // Affichage du dialogue
            dialog.setVisible(true);
            
            // Si le dialogue a été validé, on ajoute la maison
            if (dialog.estValide()) {
                Maison nouvelleMaison = dialog.getMaison();
                if (nouvelleMaison != null) {
                    modele.ajouterMaisonInterne(nouvelleMaison);
                    vue.getModeleListe().addElement(nouvelleMaison);
                }
            }
        } 
        else if (source == vue.getBoutonSupprimerMaison()) {
            Maison m = vue.getListeMaisons().getSelectedValue();
            if (m == null) {
                JOptionPane.showMessageDialog(vue, "Sélectionnez une maison à supprimer.", "Erreur", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Vérification si c'est la Maison Internationale
            if (m instanceof MaisonInternational) {
                JOptionPane.showMessageDialog(vue, 
                    "La Maison Internationale ne peut pas être supprimée.", 
                    "Action non autorisée", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            modele.supprimerMaison(m);
            vue.getModeleListe().removeElement(m);
        }

        frame.revalidate();
        frame.repaint();
    }
}
