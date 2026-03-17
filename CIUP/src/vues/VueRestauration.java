package vues;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Vue principale pour la gestion de la restauration.
 * Cette classe affiche le menu de la restauration et permet de :
 * - Filtrer les plats par type
 * - Visualiser les différents plats disponibles
 * @author Yassine
 */
public class VueRestauration extends JPanel {

    private JButton boutonRetour;
    private JButton boutonMaison;
    private JButton boutonEtudiant;
    private JList<String> listePlats;
    private DefaultListModel<String> modeleListe;
    private JComboBox<String> filtreType;
    private String[] menuComplet;

    private static final Color TURQUOISE = new Color(71, 215, 172);

    /**
     * Crée une nouvelle vue de restauration.
     * Configure l'interface avec la liste des plats et le filtre par type.
     * 
     * @param plats Tableau des plats à afficher initialement
     */
    public VueRestauration(String[] plats) {
        this.menuComplet = plats;
        setLayout(new BorderLayout());
        setBackground(TURQUOISE);

        // Bande haute avec boutons de navigation
        JPanel bandeHaut = new JPanel(new GridLayout(1, 3, 20, 0));
        bandeHaut.setBackground(Color.WHITE);
        bandeHaut.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        boutonRetour = new JButton("⬅ Retour");
        boutonMaison = new JButton("Maisons");
        boutonEtudiant = new JButton("Étudiants");

        JButton[] boutons = { boutonRetour, boutonMaison, boutonEtudiant };
        for (JButton b : boutons) {
            b.setBackground(TURQUOISE);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            bandeHaut.add(b);
        }
        add(bandeHaut, BorderLayout.NORTH);

        // Panel central avec filtre et liste
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setBackground(TURQUOISE);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de filtrage
        JPanel panelFiltre = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltre.setBackground(TURQUOISE);
        JLabel labelFiltre = new JLabel("Filtrer par type");
        labelFiltre.setForeground(Color.WHITE);
        panelFiltre.add(labelFiltre);

        String[] types = {"Tous", "Poisson", "Viande", "Dessert"};
        filtreType = new JComboBox<>(types);
        filtreType.setBackground(Color.WHITE);
        panelFiltre.add(filtreType);

        panelCentral.add(panelFiltre, BorderLayout.NORTH);

        // Liste des plats
        modeleListe = new DefaultListModel<>();
        for (String plat : plats) {
            if (plat != null) modeleListe.addElement(plat);
        }

        listePlats = new JList<>(modeleListe);
        listePlats.setBackground(Color.WHITE);
        listePlats.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(listePlats);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        add(panelCentral, BorderLayout.CENTER);
    }

    private void mettreAJourListe(String typeFiltre) {
        modeleListe.clear();
        String[] menuFiltre = getMenuFiltre(typeFiltre);
        for (String plat : menuFiltre) {
            if (plat != null) modeleListe.addElement(plat);
        }
    }

    private String[] getMenuFiltre(String typeFiltre) {
        // Cette méthode devrait être appelée depuis le contrôleur
        // Pour l'instant, on retourne simplement le menu complet
        return menuComplet;
    }

    // Getters pour le contrôleur
    public JButton getBoutonRetour() { 
    	return boutonRetour; 
    }
    public JButton getBoutonMaison() { 
    	return boutonMaison; 
    }
    public JButton getBoutonEtudiant() { 
    	return boutonEtudiant; 
    }
    public JList<String> getListePlats() { 
    	return listePlats; 
    }
    public DefaultListModel<String> getModeleListe() { 
    	return modeleListe; 
    }
    public JComboBox<String> getFiltreType() { 
    	return filtreType; 
    }
}
