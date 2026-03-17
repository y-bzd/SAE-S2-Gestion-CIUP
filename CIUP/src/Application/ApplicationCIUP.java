package Application;

import javax.swing.*;

import vues.VueCIUP;
import modeles.CIUP;
import controleurs.ControleurCIUP;
import modeles.FactoryCIUP;

/**
 * Point d'entrée principal de l'application CIUP.
 * Cette classe initialise l'interface graphique et lance l'application
 * en créant les instances nécessaires du modèle, des vues et des contrôleurs.
 * @author Yassine
 */
public class ApplicationCIUP {

    public static void main(String[] args) {
            JFrame frame = new JFrame("CIUP - Cité Internationale Universitaire de Paris");

            // MODELE
            CIUP ciup = FactoryCIUP.creerCIUP();

            // VUE PRINCIPALE
            VueCIUP vue = new VueCIUP();
            

            // CONTROLEUR PRINCIPAL
            new ControleurCIUP(ciup, vue, frame);
            

            // LANCEMENT
            frame.setContentPane(vue);
            frame.setSize(600, 400);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        };
    }

