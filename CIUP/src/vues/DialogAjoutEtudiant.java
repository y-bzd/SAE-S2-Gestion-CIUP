package vues;

import javax.swing.*;
import java.awt.*;
import modeles.Etudiant;
import controleurs.ControleurDialog;

/**
 * Boîte de dialogue permettant l'ajout d'un nouvel étudiant.
 * Cette classe fournit un formulaire avec tous les champs nécessaires
 * pour créer un nouvel étudiant dans la cité universitaire.
 */
public class DialogAjoutEtudiant extends JDialog implements InterfaceVueDialog {
    private JTextField champNom;
    private JTextField champPrenom;
    private JTextField champNationalite;
    private JTextField champAnneeInscription;
    private JTextField champDateNaissance;
    private JTextField champNumEtudiant;
    private JTextField champFormation;
    private boolean valide = false;
    private JButton boutonOk;
    private JButton boutonAnnuler;

    /** Action command pour le bouton de validation */
    public static final String ACTION_VALIDER = "VALIDER";
    /** Action command pour le bouton d'annulation */
    public static final String ACTION_ANNULER = "ANNULER";

    /**
     * Crée une nouvelle boîte de dialogue d'ajout d'étudiant.
     * Initialise tous les champs du formulaire et configure la disposition.
     *
     * @param parent La fenêtre parente de cette boîte de dialogue
     */
    public DialogAjoutEtudiant(JFrame parent) {
        super(parent, "Ajouter un étudiant", true);
        setLayout(new BorderLayout(10, 10));
        
        // Panel pour les champs de formulaire
        JPanel panelFormulaire = new JPanel(new GridLayout(7, 2, 5, 5));
        panelFormulaire.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Création des champs
        champNom = new JTextField(20);
        champPrenom = new JTextField(20);
        champNationalite = new JTextField(20);
        champAnneeInscription = new JTextField(20);
        champDateNaissance = new JTextField(20);
        champNumEtudiant = new JTextField(20);
        champFormation = new JTextField(20);

        // Ajout des labels et champs
        ajouterLabelEtChamp(panelFormulaire, "Nom", champNom);
        ajouterLabelEtChamp(panelFormulaire, "Prénom", champPrenom);
        ajouterLabelEtChamp(panelFormulaire, "Nationalité", champNationalite);
        ajouterLabelEtChamp(panelFormulaire, "Année d'inscription", champAnneeInscription);
        ajouterLabelEtChamp(panelFormulaire, "Date de naissance", champDateNaissance);
        ajouterLabelEtChamp(panelFormulaire, "Numéro étudiant", champNumEtudiant);
        ajouterLabelEtChamp(panelFormulaire, "Formation", champFormation);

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
        if (champNom.getText().trim().isEmpty() ||
            champPrenom.getText().trim().isEmpty() ||
            champNationalite.getText().trim().isEmpty() ||
            champDateNaissance.getText().trim().isEmpty() ||
            champFormation.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Veuillez remplir tous les champs obligatoires",
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            Integer.parseInt(champAnneeInscription.getText());
            Integer.parseInt(champNumEtudiant.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "L'année d'inscription et le numéro étudiant doivent être des nombres",
                "Erreur de validation",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Crée et retourne un nouvel objet Etudiant avec les données du formulaire.
     *
     * @return Un nouvel Etudiant si le formulaire a été validé, null sinon
     */
    public Etudiant getEtudiant() {
        if (!valide) return null;

        Etudiant etudiant = new Etudiant();
        etudiant.setNom(champNom.getText().trim());
        etudiant.setPrenom(champPrenom.getText().trim());
        etudiant.setNationalite(champNationalite.getText().trim());
        etudiant.setAnneeInscription(Integer.parseInt(champAnneeInscription.getText()));
        etudiant.setDateDeNaissance(champDateNaissance.getText().trim());
        etudiant.setNumEtudiant(Integer.parseInt(champNumEtudiant.getText()));
        etudiant.setFormation(champFormation.getText().trim());

        return etudiant;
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