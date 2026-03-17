package controleurs;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import vues.DialogAjoutEtudiant;
import vues.DialogAjoutMaison;
import vues.InterfaceVueDialog;
import javax.swing.*;

/**
 * Contrôleur générique pour les boîtes de dialogue.
 * Cette classe gère les actions communes à toutes les boîtes de dialogue
 * comme la validation et l'annulation.
 */
public class ControleurDialog implements ActionListener {
    private InterfaceVueDialog vue;

    /**
     * Constructeur du contrôleur de dialogue.
     * Initialise la connexion avec la vue de dialogue.
     *
     * @param vue L'interface de la vue de dialogue à contrôler
     */
    public ControleurDialog(InterfaceVueDialog vue) {
        this.vue = vue;
        vue.setEcouteur(this);
    }

    /**
     * Gère les événements provenant des boutons de la boîte de dialogue.
     * Cette méthode traite les actions suivantes :
     * - Validation du formulaire (après vérification des champs)
     * - Annulation et fermeture de la boîte de dialogue
     *
     * @param e L'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String commande = e.getActionCommand();
        
        if (commande.equals(DialogAjoutEtudiant.ACTION_VALIDER) || commande.equals(DialogAjoutMaison.ACTION_VALIDER)) {
            if (vue.validerChamps()) {
                vue.setValide(true);
                vue.fermer();
            }
        } 
        else if (commande.equals(DialogAjoutEtudiant.ACTION_ANNULER) || commande.equals(DialogAjoutMaison.ACTION_ANNULER)) {
            vue.fermer();
        }
    }
} 