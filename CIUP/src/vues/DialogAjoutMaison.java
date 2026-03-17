package vues;

import javax.swing.*;
import java.awt.*;
import modeles.Maison;
import controleurs.ControleurDialog;

/**
 * Boîte de dialogue permettant l'ajout d'une nouvelle maison.
 * Cette classe fournit un formulaire avec tous les champs nécessaires
 * pour créer une nouvelle maison dans la cité universitaire.
 * @author Youcef
 */
public class DialogAjoutMaison extends JDialog implements InterfaceVueDialog {
    private JTextField champNomDetaille;
    private JTextField champNationalite;
    private JTextField champDirecteur;
    private JTextField champLocalisationGPS;
    private JTextField champNbChambres;
    private boolean valide = false;
    private JButton boutonOk;
    private JButton boutonAnnuler;

    /** Action command pour le bouton de validation */
    public static final String ACTION_VALIDER = "VALIDER";
    /** Action command pour le bouton d'annulation */
    public static final String ACTION_ANNULER = "ANNULER";

    /**
     * Crée une nouvelle boîte de dialogue d'ajout de maison.
     * Initialise tous les champs du formulaire et configure la disposition.
     *
     * @param parent La fenêtre parente de cette boîte de dialogue
     */
    public DialogAjoutMaison(JFrame parent) {
        super(parent, "Ajouter une maison", true);
        setLayout(new BorderLayout(10, 10));
        
        // Panel pour les champs de formulaire
        JPanel panelFormulaire = new JPanel(new GridLayout(5, 2, 5, 5));
        panelFormulaire.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Création des champs
        champNomDetaille = new JTextField(20);
        champNationalite = new JTextField(20);
        champDirecteur = new JTextField(20);
        champLocalisationGPS = new JTextField(20);
        champNbChambres = new JTextField(20);

        // Ajout des labels et champs
        ajouterLabelEtChamp(panelFormulaire, "Nom détaillé", champNomDetaille);
        ajouterLabelEtChamp(panelFormulaire, "Nationalité", champNationalite);
        ajouterLabelEtChamp(panelFormulaire, "Directeur", champDirecteur);
        ajouterLabelEtChamp(panelFormulaire, "Localisation GPS", champLocalisationGPS);
        ajouterLabelEtChamp(panelFormulaire, "Nombre de chambres", champNbChambres);

        // Panel pour les boutons
        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBoutons.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        boutonOk = new JButton("Valider");
        boutonAnnuler = new JButton("Annuler");

        // Configuration des actions
        boutonOk.setActionCommand(ACTION_VALIDER);
        boutonAnnuler.setActionCommand(ACTION_ANNULER);

        panelBoutons.add(boutonOk);
        panelBoutons.add(Box.createHorizontalStrut(10));
        panelBoutons.add(boutonAnnuler);

        // Ajout des panels au dialog
        add(panelFormulaire, BorderLayout.CENTER);
        add(panelBoutons, BorderLayout.SOUTH);

        // Finalisation de la fenêtre
        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    /**
     * Ajoute un label et son champ de texte associé au panel.
     *
     * @param panel Le panel auquel ajouter les composants
     * @param texteLabel Le texte du label
     * @param champ Le champ de texte à associer au label
     */
    private void ajouterLabelEtChamp(JPanel panel, String texteLabel, JTextField champ) {
        JLabel label = new JLabel(texteLabel, SwingConstants.RIGHT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        panel.add(label);
        panel.add(champ);
    }

    @Override
    public void setEcouteur(ControleurDialog controleur) {
        boutonOk.addActionListener(controleur);
        boutonAnnuler.addActionListener(controleur);
    }

    @Override
    public void redessiner() {
    }

    /**
     * Vérifie que tous les champs du formulaire sont correctement remplis.
     * Affiche un message d'erreur si certains champs sont invalides.
     *
     * @return true si tous les champs sont valides, false sinon
     */
    @Override
    public boolean validerChamps() {
        if (champNomDetaille.getText().trim().isEmpty() ||
            champNationalite.getText().trim().isEmpty() ||
            champDirecteur.getText().trim().isEmpty() ||
            champLocalisationGPS.getText().trim().isEmpty() ||
            champNbChambres.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez remplir tous les champs obligatoires",
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            int nbChambres = Integer.parseInt(champNbChambres.getText().trim());
            if (nbChambres <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Le nombre de chambres doit être supérieur à 0",
                    "Erreur de validation",
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Le nombre de chambres doit être un nombre entier valide",
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Crée et retourne un nouvel objet Maison avec les données du formulaire.
     *
     * @return Une nouvelle Maison si le formulaire a été validé, null sinon
     */
    public Maison getMaison() {
        if (!valide) return null;

        Maison maison = new Maison();
        maison.setNomDetaille(champNomDetaille.getText().trim());
        maison.setNationalite(champNationalite.getText().trim());
        maison.setDirecteur(champDirecteur.getText().trim());
        maison.setLocalisationGPS(champLocalisationGPS.getText().trim());
        maison.setNbChambres(Integer.parseInt(champNbChambres.getText()));

        return maison;
    }

    @Override
    public boolean estValide() {
        return valide;
    }

    @Override
    public void setValide(boolean valide) {
        this.valide = valide;
    }

    @Override
    public void fermer() {
        dispose();
    }
} 