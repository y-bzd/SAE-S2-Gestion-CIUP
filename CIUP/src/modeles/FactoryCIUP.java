package modeles;

/**
 * Factory pour créer des instances préconfigurées des différentes classes du système CIUP.
 * Cette classe fournit des méthodes statiques pour créer des instances de CIUP,
 * de maisons, d'étudiants et du service de restauration avec des données de test.
 * @author Youcef
 */
public class FactoryCIUP {

    /**
     * Crée une instance de CIUP avec des maisons et des étudiants préconfigurés.
     * @return Une instance de CIUP initialisée avec des données de test
     */
    public static CIUP creerCIUP() {
        CIUP ciup = new CIUP();

        // Création des maisons standard
        Maison maison1 = new Maison();
        maison1.setNomDetaille("Maison Maroc");
        maison1.setNationalite("Marocaine");
        maison1.setDirecteur("Yassine Rharrabti");
        maison1.setLocalisationGPS("48.8200, 2.3380");
        maison1.setNbChambres(20);
        
        Maison maison2 = new Maison();
        maison2.setNomDetaille("Maison Tunisie");
        maison2.setNationalite("Tunisienne");
        maison2.setDirecteur("Youcef Bouzid");
        maison2.setLocalisationGPS("49.8200, 2.3280");
        maison2.setNbChambres(21);
        
        Maison maison3 = new Maison();
        maison3.setNomDetaille("Maison Algérie");
        maison3.setNationalite("Algérienne");
        maison3.setDirecteur("Zinedine Zidane");
        maison3.setLocalisationGPS("48.9200, 2.3880");
        maison3.setNbChambres(28);
        
        Maison maison4 = new Maison();
        maison4.setNomDetaille("Maison Portugal");
        maison4.setNationalite("Portugaise");
        maison4.setDirecteur("Adil Naqual");
        maison4.setLocalisationGPS("44.3200, 2.7380");
        maison4.setNbChambres(10);

        // Création de la maison internationale
        MaisonInternational maisonI = new MaisonInternational();
        
        // Ajout des maisons au CIUP
        ciup.ajouterMaisonInterne(maisonI);
        ciup.ajouterMaisonInterne(maison1);
        ciup.ajouterMaisonInterne(maison2);
        ciup.ajouterMaisonInterne(maison3);
        ciup.ajouterMaisonInterne(maison4);

        // Création et ajout d'étudiants
        Etudiant etudiant1 = creerEtudiant();
        maison1.ajouterEtudiant(etudiant1);

        return ciup;
    }
    
    /**
     * Crée un étudiant avec des données de test.
     * @return Un étudiant préconfiguré pour les tests
     */
    public static Etudiant creerEtudiant() {
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setNom("Bouzid");
        etudiant1.setPrenom("Youcef");
        etudiant1.setNationalite("Tunisienne");
        etudiant1.setAnneeInscription(2023);
        etudiant1.setDateDeNaissance("01/01/2000");
        etudiant1.setNumEtudiant(12345);
        etudiant1.setFormation("Informatique");
        
        return etudiant1;
    }

    /**
     * Crée un service de restauration avec un menu préconfiguré.
     * @return Une instance de Restauration avec un menu de test
     */
    public static Restauration creerRestauration() {
        Restauration restauration = new Restauration(10);
        restauration.setNomRestaurant("Le Bon Appétit");
        restauration.setTypeCuisine("Française");

        restauration.ajouterPlat("Boeuf Bourguignon", "Viande");
        restauration.ajouterPlat("Ratatouille", "Végétarien");
        restauration.ajouterPlat("Crème Brûlée", "Dessert");
        restauration.ajouterPlat("Salade César au Poulet", "Viande");
        restauration.ajouterPlat("Quiche aux Légumes", "Végétarien");
        restauration.ajouterPlat("Saumon Grillé", "Poisson");
        restauration.ajouterPlat("Tarte aux Pommes", "Dessert");
        restauration.ajouterPlat("Curry de Légumes", "Végétarien");
        restauration.ajouterPlat("Moules Marinières", "Poisson");

        return restauration;
    }

    /**
     * Crée une instance de la maison internationale.
     * @return Une nouvelle instance de MaisonInternational
     */
    public static MaisonInternational creeMaisonInternational() {
    	MaisonInternational maisonI = new MaisonInternational();
    	return maisonI;
    }
}