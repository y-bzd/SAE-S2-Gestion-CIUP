package controleurs;

import vues.VueRestauration;
import modeles.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * Contrôleur gérant les interactions avec la vue de restauration.
 * Cette classe gère les actions liées à l'affichage et au filtrage du menu
 * de la restauration de la cité universitaire.
 * @author Yassine
 */
public class ControleurRestauration implements ActionListener {
    private VueRestauration vue;
    private Restauration modele;
    private JFrame frame;
    private GestionnaireVues vues;

    /**
     * Constructeur du contrôleur restauration.
     * Initialise les connexions entre la vue et les différentes actions possibles.
     *
     * @param vue La vue de restauration à contrôler
     * @param modele Le modèle CIUP contenant les données
     * @param frame La fenêtre principale de l'application
     * @param vues Le gestionnaire contenant toutes les vues de l'application
     */
    public ControleurRestauration(VueRestauration vue, CIUP modele, JFrame frame, GestionnaireVues vues) {
        this.vue = vue;
        this.modele = FactoryCIUP.creerRestauration();  // On crée directement la restauration
        this.frame = frame;
        this.vues = vues;

        // Connexion des boutons
        vue.getBoutonRetour().addActionListener(this);
        vue.getBoutonMaison().addActionListener(this);
        vue.getBoutonEtudiant().addActionListener(this);

        // Connexion du filtre
        vue.getFiltreType().addActionListener(this);
    }

    /**
     * Gère les événements provenant des boutons et du filtre de la vue restauration.
     * Cette méthode traite les actions suivantes :
     * - Navigation entre les différentes vues
     * - Filtrage des plats par type
     *
     * @param e L'événement déclenché par l'action de l'utilisateur
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == vue.getBoutonRetour()) {
            frame.setContentPane(vues.vueAccueil);
        }
        else if (source == vue.getBoutonMaison()) {
            frame.setContentPane(vues.vueMaison);
        }
        else if (source == vue.getBoutonEtudiant()) {
            frame.setContentPane(vues.vueEtudiant);
        }
        else if (source == vue.getFiltreType()) {
            String typeSelectionne = (String) vue.getFiltreType().getSelectedItem();
            String[] menuFiltre = modele.getMenuFiltré(typeSelectionne);
            DefaultListModel<String> modeleListe = vue.getModeleListe();
            modeleListe.clear();
            for (String plat : menuFiltre) {
                if (plat != null) modeleListe.addElement(plat);
            }
        }

        frame.revalidate();
        frame.repaint();
    }
}
