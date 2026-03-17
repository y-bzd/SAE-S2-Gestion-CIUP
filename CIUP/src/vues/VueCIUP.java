package vues;

import javax.swing.*;
import java.awt.*;

/**
 * Vue d'accueil de l'application CIUP.
 * Cette classe représente la page d'accueil de l'application avec les boutons
 * permettant d'accéder aux différentes fonctionnalités (maisons, étudiants, restauration).
 * @author Yassine
 */
public class VueCIUP extends JPanel {

    JButton boutonMaison;
    JButton boutonRestauration;
    JButton boutonEtudiant;
    JLabel labelMessage;
    JLabel labelImage;
    JPanel panelBoutons;
    JPanel panelFondBlanc;

    static final Color TURQUOISE = new Color(71, 215, 172); // Vert turquoise

    /**
     * Crée la vue d'accueil avec les trois boutons principaux.
     * Configure la disposition et l'apparence des boutons.
     */
    public VueCIUP() {
        setLayout(new BorderLayout());
        setBackground(TURQUOISE);

        // ---------- Barre de boutons en haut ----------
        panelFondBlanc = new JPanel(new GridLayout(1, 3, 20, 0)); // 3 colonnes, espacées
        panelFondBlanc.setBackground(Color.WHITE);
        panelFondBlanc.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        boutonMaison = new JButton("Maisons");
        boutonRestauration = new JButton("Restauration");
        boutonEtudiant = new JButton("Étudiants");

        Color boutonColor = TURQUOISE;
        JButton[] boutons = { boutonMaison, boutonRestauration, boutonEtudiant };
        for (JButton b : boutons) {
            b.setBackground(boutonColor);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            panelFondBlanc.add(b);
        }
        

        add(panelFondBlanc, BorderLayout.NORTH);

        // ---------- Panel central avec image et texte ----------
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(TURQUOISE);

        // Ajout de l'image
        ImageIcon imageIcon = new ImageIcon("resources/ciup.jpg");
        // Redimensionner l'image si nécessaire
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(1200, 250, java.awt.Image.SCALE_SMOOTH);
        imageIcon = new ImageIcon(newimg);
        
        labelImage = new JLabel(imageIcon);
        labelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelImage.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panelCentral.add(labelImage);

        // Ajout du texte
        labelMessage = new JLabel("Un campus unique pour accueillir les talents du monde", SwingConstants.CENTER);
        labelMessage.setFont(new Font("Serif", Font.BOLD, 50));
        labelMessage.setForeground(Color.WHITE);
        labelMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(labelMessage);

        add(panelCentral, BorderLayout.CENTER);
    }

    public void redessiner() {
        repaint();
    }

    /**
     * Retourne le bouton d'accès à la gestion des maisons.
     * @return Le bouton maison
     */
    public JButton getBoutonMaison() {
        return boutonMaison;
    }

    /**
     * Retourne le bouton d'accès à la gestion des étudiants.
     * @return Le bouton étudiant
     */
    public JButton getBoutonEtudiant() {
        return boutonEtudiant;
    }

    /**
     * Retourne le bouton d'accès à la restauration.
     * @return Le bouton restauration
     */
    public JButton getBoutonRestauration() {
        return boutonRestauration;
    }
}
