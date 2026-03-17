package vues;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modeles.Etudiant;
import modeles.Maison;

/**
 * Vue principale pour la gestion des étudiants.
 * Cette classe affiche la liste des étudiants et fournit les fonctionnalités pour :
 * - Ajouter/Supprimer des étudiants
 * - Inscrire un étudiant dans une maison
 * - Gérer les listes d'attente
 * - Afficher les détails d'un étudiant (double-clic)
 */
public class VueEtudiant extends JPanel {

    private JButton boutonRetour;
    private JButton boutonRestauration;
    private JButton boutonMaison;

    private JButton boutonAjouterEtudiant;
    private JButton boutonSupprimerEtudiant;
    private JButton boutonInscrireMaison;
    private JButton boutonListeAttente;

    private JList<Etudiant> listeEtudiants;
    private DefaultListModel<Etudiant> modeleListe;

    private static final Color TURQUOISE = new Color(71, 215, 172);

    /**
     * Crée une nouvelle vue de gestion des étudiants.
     * Configure l'interface avec la liste des étudiants et les boutons d'action.
     * 
     * @param etudiants Tableau des étudiants à afficher initialement
     */
    public VueEtudiant(Etudiant[] etudiants) {
        setLayout(new BorderLayout());
        setBackground(TURQUOISE);

        // --- Bande blanche avec boutons de navigation
        JPanel bandeHaut = new JPanel(new GridLayout(1, 3, 20, 0));
        bandeHaut.setBackground(Color.WHITE);
        bandeHaut.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        boutonRetour = new JButton("⬅ Retour");
        boutonRestauration = new JButton("Restauration");
        boutonMaison = new JButton("Maisons");

        JButton[] boutons = { boutonRetour, boutonRestauration, boutonMaison };
        for (JButton b : boutons) {
            b.setBackground(TURQUOISE);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            bandeHaut.add(b);
        }

        add(bandeHaut, BorderLayout.NORTH);

        // --- Liste des étudiants
        modeleListe = new DefaultListModel<>();
        for (Etudiant e : etudiants) {
            if (e != null) modeleListe.addElement(e);
        }

        listeEtudiants = new JList<>(modeleListe);
        listeEtudiants.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listeEtudiants.setBackground(Color.WHITE);
        listeEtudiants.setFont(new Font("SansSerif", Font.PLAIN, 14));
        listeEtudiants.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                Etudiant e = (Etudiant) value;
                setText(e.getPrenom() + " " + e.getNom() + " (" + e.getNationalite() + ")");
                return c;
            }
        });

        listeEtudiants.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Etudiant etudiant = listeEtudiants.getSelectedValue();
                    if (etudiant != null) {
                        String details =
                            "Informations de l'étudiant\n\n" +
                            "Nom " + etudiant.getNom() + "\n" +
                            "Prénom " + etudiant.getPrenom() + "\n" +
                            "Nationalité " + etudiant.getNationalite() + "\n" +
                            "Année d'inscription " + etudiant.getAnneeInscription() + "\n" +
                            "Date de naissance " + etudiant.getDateDeNaissance() + "\n" +
                            "Numéro étudiant " + etudiant.getNumEtudiant() + "\n" +
                            "Formation " + etudiant.getFormation() + "\n";

                        // Vérifier si l'étudiant est inscrit dans une maison
                        Maison maisonInscrite = etudiant.getMaison();
                        if (maisonInscrite != null) {
                            details += "\nMaison d'inscription : " + maisonInscrite.getNomDetaille();
                        } else {
                            details += "\nNon inscrit dans une maison";
                        }

                        JOptionPane.showMessageDialog(null, 
                            details,
                            "Détails de l'étudiant",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        JScrollPane scroll = new JScrollPane(listeEtudiants);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scroll, BorderLayout.CENTER);

        // --- Bas avec boutons d'action
        JPanel bas = new JPanel(new GridLayout(2, 2, 10, 10));
        bas.setBackground(TURQUOISE);
        bas.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        boutonAjouterEtudiant = new JButton("➕ Ajouter un étudiant");
        boutonSupprimerEtudiant = new JButton("🗑️ Supprimer l'étudiant");
        boutonInscrireMaison = new JButton("🏠 Inscrire à une maison");
        boutonListeAttente = new JButton("🕒 Liste d'attente");

        JButton[] actions = { boutonAjouterEtudiant, boutonSupprimerEtudiant, boutonInscrireMaison, boutonListeAttente };
        for (JButton b : actions) {
            b.setBackground(Color.WHITE);
            b.setForeground(Color.BLACK);
            bas.add(b);
        }

        add(bas, BorderLayout.SOUTH);
    }

    /**
     * @return Le bouton de retour à l'accueil
     */
    public JButton getBoutonRetour() { 
    	return boutonRetour; 
    }

    /**
     * @return Le bouton d'accès à la vue restauration
     */
    public JButton getBoutonRestauration() { 
    	return boutonRestauration; 
    }

    /**
     * @return Le bouton d'accès à la vue des maisons
     */
    public JButton getBoutonMaison() { 
    	return boutonMaison; 
    }

    /**
     * @return Le bouton pour ajouter un nouvel étudiant
     */
    public JButton getBoutonAjouterEtudiant() { 
    	return boutonAjouterEtudiant; 
    }

    /**
     * @return Le bouton pour supprimer l'étudiant sélectionné
     */
    public JButton getBoutonSupprimerEtudiant() { 
    	return boutonSupprimerEtudiant; 
    }

    /**
     * @return Le bouton pour inscrire l'étudiant dans une maison
     */
    public JButton getBoutonInscrireMaison() { 
    	return boutonInscrireMaison; 
    }

    /**
     * @return Le bouton pour gérer les listes d'attente
     */
    public JButton getBoutonListeAttente() { 
    	return boutonListeAttente; 
    }

    /**
     * @return La liste des étudiants affichée
     */
    public JList<Etudiant> getListeEtudiants() { 
    	return listeEtudiants;
    }

    /**
     * @return Le modèle de données de la liste des étudiants
     */
    public DefaultListModel<Etudiant> getModeleListe() { 
    	return modeleListe; 
    }
}
