package vues;

import controleurs.ControleurDialog;

public interface InterfaceVueDialog {
    void setEcouteur(ControleurDialog controleur);
    void redessiner();
    boolean validerChamps();
    void setValide(boolean valide);
    boolean estValide();
    void fermer();
} 