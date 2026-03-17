package modeles;

/**
 * Gère le service de restauration de la CIUP.
 * Cette classe permet de gérer le menu du restaurant, avec différents types de plats
 * (entrées, plats principaux, desserts) et la possibilité de filtrer les plats par type.
 * @author Adil
 */
public class Restauration {

    private String nomRestaurant;
    private String typeCuisine;
    private String[] menu;
    private String[] typeRepas;  // Nouveau tableau pour stocker les types de repas
    private int nombrePlats;

    /**
     * Constructeur par défaut.
     * Initialise un menu avec une capacité de 10 plats.
     */
    public Restauration() {
        this.menu = new String[10]; // Taille initiale du menu
        this.typeRepas = new String[10];
        this.nombrePlats = 0;
    }
    
    /**
     * Constructeur avec capacité personnalisée.
     * @param NB_MAX Le nombre maximum de plats que peut contenir le menu
     */
    public Restauration(int NB_MAX) {
    	this.menu = new String[NB_MAX];
    	this.typeRepas = new String[NB_MAX];
    	this.nombrePlats = 0;
    }

    /**
     * Ajoute un nouveau plat au menu avec son type.
     * @param plat Le nom du plat à ajouter
     * @param type Le type du plat (entrée, plat principal, dessert, etc.)
     */
    public void ajouterPlat(String plat, String type) {
        if (nombrePlats < menu.length) {
            menu[nombrePlats] = plat;
            typeRepas[nombrePlats] = type;
            nombrePlats++;
            System.out.println("Plat ajouté: " + plat);
        } else {
            System.out.println("Le menu est plein, impossible d'ajouter un nouveau plat.");
        }
    }

    /**
     * Supprime un plat du menu.
     * @param plat Le nom du plat à supprimer
     */
    public void supprimerPlat(String plat) {
        int index = -1;
        boolean trouve = false;
        for (int i = 0; i < nombrePlats; i++) {
            if (menu[i] != null && menu[i].compareTo(plat) == 0) {
                index = i;
                trouve = true;
            }
        }
        if (trouve) {
            for (int i = index; i < nombrePlats - 1; i++) {
                menu[i] = menu[i + 1];
                typeRepas[i] = typeRepas[i + 1];
            }
            menu[nombrePlats - 1] = null;
            typeRepas[nombrePlats - 1] = null;
            nombrePlats--;
            System.out.println("Plat supprimé: " + plat);
        } else {
            System.out.println("Plat non trouvé: " + plat);
        }
    }

    /**
     * Affiche le menu complet du restaurant avec les types de plats.
     */
    public void afficherMenu() {
        if (nombrePlats == 0) {
            System.out.println("Le menu est vide.");
        } else {
            System.out.println("Menu du restaurant " + nomRestaurant + " (" + typeCuisine + ")");
            for (int i = 0; i < nombrePlats; i++) {
                System.out.println("- " + menu[i] + " (" + typeRepas[i] + ")");
            }
        }
    }

    /**
     * Récupère une copie du menu complet.
     * @return Un tableau contenant tous les plats du menu
     */
    public String[] getMenu() {
        String[] menuCopie = new String[nombrePlats];
        for (int i = 0; i < nombrePlats; i++) {
            menuCopie[i] = menu[i];
        }
        return menuCopie;
    }

    /**
     * Récupère les plats filtrés par type.
     * @param typeFiltre Le type de plat à filtrer, ou "Tous" pour avoir le menu complet
     * @return Un tableau contenant les plats du type spécifié
     */
    public String[] getMenuFiltré(String typeFiltre) {
        if (typeFiltre == null || typeFiltre.equals("Tous")) {
            return getMenu();
        }

        // Compter d'abord le nombre de plats correspondant au filtre
        int count = 0;
        for (int i = 0; i < nombrePlats; i++) {
            if (typeRepas[i] != null && typeRepas[i].equals(typeFiltre)) {
                count++;
            }
        }

        // Créer et remplir le tableau filtré
        String[] menuFiltre = new String[count];
        int index = 0;
        for (int i = 0; i < nombrePlats; i++) {
            if (typeRepas[i] != null && typeRepas[i].equals(typeFiltre)) {
                menuFiltre[index++] = menu[i];
            }
        }
        return menuFiltre;
    }

    /**
     * Récupère le type d'un plat à un index donné.
     * @param index L'index du plat dans le menu
     * @return Le type du plat ou null si l'index est invalide
     */
    public String getTypeRepas(int index) {
        if (index >= 0 && index < nombrePlats) {
            return typeRepas[index];
        }
        return null;
    }

    /**
     * @return Le nom du restaurant
     */
    public String getNomRestaurant() {
        return nomRestaurant;
    }

    /**
     * @param nomRestaurant Le nouveau nom du restaurant
     */
    public void setNomRestaurant(String nomRestaurant) {
        this.nomRestaurant = nomRestaurant;
    }

    /**
     * @return Le type de cuisine du restaurant
     */
    public String getTypeCuisine() {
        return typeCuisine;
    }

    /**
     * @param typeCuisine Le nouveau type de cuisine du restaurant
     */
    public void setTypeCuisine(String typeCuisine) {
        this.typeCuisine = typeCuisine;
    }

    /**
     * @return Le nombre de plats actuellement au menu
     */
	public int getNombrePlats() {
		return nombrePlats;
	}
}