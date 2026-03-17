package vues;

import javax.swing.*;
import java.awt.*;
import modeles.Maison;

/**
 * Vue principale pour la gestion des maisons.
 * Cette classe affiche la liste des maisons et fournit les fonctionnalités pour :
 * - Ajouter/Supprimer des maisons
 * - Afficher les détails d'une maison (double-clic)
 * - Voir les étudiants inscrits et en liste d'attente
 * @author Adil
 */
public class VueMaison extends JPanel {

	JScrollPane scroll;
    private JButton boutonRetour;
    private JButton boutonRestauration;
    private JButton boutonEtudiant;
    private JButton boutonAjouterMaison;
    JButton boutonSupprimerMaison;
    JPanel bas;
    private JList<Maison> listeMaisons;
    private DefaultListModel<Maison> modeleListe;

    private static final Color TURQUOISE = new Color(71, 215, 172);

    /**
     * Crée une nouvelle vue de gestion des maisons.
     * Configure l'interface avec la liste des maisons et les boutons d'action.
     * 
     * @param maisons Tableau des maisons à afficher initialement
     */
    public VueMaison(Maison[] maisons) {
        setLayout(new BorderLayout());
        setBackground(TURQUOISE);

        // Bande haute
        JPanel bandeHaut = new JPanel(new GridLayout(1, 3, 20, 0));
        bandeHaut.setBackground(Color.WHITE);
        bandeHaut.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        boutonRetour = new JButton("⬅ Retour");
        boutonRestauration = new JButton("Restauration");
        boutonEtudiant = new JButton("Étudiants");

        JButton[] boutons = { boutonRetour, boutonRestauration, boutonEtudiant };
        for (JButton b : boutons) {
            b.setBackground(TURQUOISE);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            bandeHaut.add(b);
        }
        add(bandeHaut, BorderLayout.NORTH);

        // Liste
        modeleListe = new DefaultListModel<>();
        for (Maison m : maisons) {
            if (m != null) modeleListe.addElement(m);
        }

        listeMaisons = new JList<>(modeleListe);
        listeMaisons.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listeMaisons.setBackground(Color.WHITE);
        listeMaisons.setFont(new Font("SansSerif", Font.PLAIN, 14));

        listeMaisons.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) 
            {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                Maison maison = (Maison) value;
                setText(maison.getNomDetaille() + " (" + maison.getNationalite() + ")");
                return c;
            }
        });

        scroll = new JScrollPane(listeMaisons);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scroll, BorderLayout.CENTER);

        // Bas
        JPanel bas = new JPanel(new BorderLayout());
        bas.setBackground(TURQUOISE);

        // Bouton gauche : Ajouter
        JPanel gauche = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        gauche.setBackground(TURQUOISE);
        boutonAjouterMaison = new JButton("➕ Ajouter une maison");
        boutonAjouterMaison.setBackground(Color.WHITE);
        boutonAjouterMaison.setForeground(Color.BLACK);
        gauche.add(boutonAjouterMaison);
        bas.add(gauche, BorderLayout.WEST);

        // Bouton droit : Supprimer
        JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        droite.setBackground(TURQUOISE);
        boutonSupprimerMaison = new JButton("🗑️ Supprimer la maison");
        boutonSupprimerMaison.setBackground(Color.WHITE);
        boutonSupprimerMaison.setForeground(Color.BLACK);
        droite.add(boutonSupprimerMaison);
        bas.add(droite, BorderLayout.EAST);

        add(bas, BorderLayout.SOUTH);
    }

    /**
     * @return Le bouton de retour à l'accueil
     */
    public JButton getBoutonRetour() 
    { 
    	return boutonRetour; 
    }
    /**
     * @return Le bouton d'accès à la vue restauration
     */
    public JButton getBoutonRestauration() 
    { 
    	return boutonRestauration; 
    }
    /**
     * @return Le bouton d'accès à la vue des étudiants
     */
    public JButton getBoutonEtudiant() 
    { 
    	return boutonEtudiant; 
    }
    /**
     * @return Le bouton pour ajouter une nouvelle maison
     */
    public JButton getBoutonAjouterMaison() 
    { 
    	return boutonAjouterMaison; 
    }
    /**
     * @return Le bouton pour supprimer la maison sélectionnée
     */
    public JButton getBoutonSupprimerMaison() 
    {
        return boutonSupprimerMaison;
    }
    /**
     * @return La liste des maisons affichée
     */
    public JList<Maison> getListeMaisons() 
    { 
    	return listeMaisons; 
    }
    /**
     * @return Le modèle de données de la liste des maisons
     */
    public DefaultListModel<Maison> getModeleListe() 
    { 
    	return modeleListe; 
    }
}
