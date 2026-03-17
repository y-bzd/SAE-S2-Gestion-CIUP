package modeles;

/**
 * Classe principale représentant la Cité Internationale Universitaire de Paris (CIUP).
 * Cette classe gère l'ensemble des maisons et des étudiants de la cité universitaire.
 * Elle permet d'ajouter/supprimer des maisons et des étudiants, et de gérer leurs interactions.
 * @author Adil
 */
public class CIUP {

    private static Maison[] listeMaisons; // Tableau de maisons
    private int nombreMaisons; // Nombre actuel de maisons dans le tableau
    private Etudiant[] listeEtudiants; // Liste des étudiants
    private int nombreEtudiants;

    /**
     * Constructeur par défaut de la CIUP.
     * Initialise les tableaux de maisons et d'étudiants avec des capacités par défaut.
     */
    public CIUP() {
        this.listeMaisons = new Maison[10]; // Taille initiale du tableau
        this.nombreMaisons = 0;
        this.listeEtudiants = new Etudiant[100]; // Capacité initiale
        this.nombreEtudiants = 0;
    }

    /**
     * Affiche les détails de toutes les maisons enregistrées dans la CIUP.
     */
    public void afficherToutesLesMaisons() {
        if (nombreMaisons == 0) {
            System.out.println("Aucune maison n'est enregistrée.");
        } else {
            System.out.println("Liste des maisons :");
            for (int i = 0; i < nombreMaisons; i++) {
                listeMaisons[i].afficherDetails();
            }
        }
    }

    /**
     * Méthode interne pour ajouter une maison à la CIUP.
     * Cette méthode est utilisée uniquement par la Factory pour l'initialisation.
     * @param maison La maison à ajouter
     */
    public void ajouterMaisonInterne(Maison maison) {
        if (nombreMaisons < listeMaisons.length) {
            listeMaisons[nombreMaisons] = maison;
            nombreMaisons++;
            System.out.println("Maison ajoutée : " + maison.getNomDetaille());
        } else {
            System.out.println("La liste des maisons est pleine, impossible d'ajouter une nouvelle maison.");
        }
    }
    
    /**
     * Supprime une maison de la CIUP.
     * @param maison La maison à supprimer
     */
    public void supprimerMaison(Maison maison) {
        int index = -1;
        for (int i = 0; i < nombreMaisons; i++) {
            if (listeMaisons[i] != null && listeMaisons[i].equals(maison)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            for (int i = index; i < nombreMaisons - 1; i++) {
                listeMaisons[i] = listeMaisons[i + 1];
            }
            listeMaisons[nombreMaisons - 1] = null;
            nombreMaisons--;
            System.out.println("Maison supprimée : " + maison.getNomDetaille());
        } else {
            System.out.println("Maison non trouvée.");
        }
    }

    /**
     * Point d'entrée principal de l'application.
     * Initialise la CIUP avec des données de test via la Factory.
     * @param args Arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        // Création d'un CIUP avec des maisons et des étudiants préconfigurés
        CIUP ciup = FactoryCIUP.creerCIUP();
        ciup.afficherToutesLesMaisons();

        // Création d'une restauration avec un menu préconfiguré
        Restauration restauration = FactoryCIUP.creerRestauration();
        restauration.afficherMenu();

        // Création d'une maison internationale
        MaisonInternational maisonInternationale = FactoryCIUP.creeMaisonInternational();
        maisonInternationale.afficherDetails();
    }
    
    /**
     * Récupère une maison à un index donné.
     * @param index L'index de la maison dans la liste
     * @return La maison à l'index spécifié ou null si l'index est invalide
     */
    public Maison getMaison(int index) {
        if (index >= 0 && index < nombreMaisons) {
            return listeMaisons[index];
        } else {
            return null;
        }
    }

    /**
     * @return Le tableau de toutes les maisons de la CIUP
     */
	public static Maison[] getListeMaisons() {
		return listeMaisons;
	}

    /**
     * @param listeMaisons Le nouveau tableau des maisons
     */
	public void setListeMaisons(Maison[] listeMaisons) {
		this.listeMaisons = listeMaisons;
	}

    /**
     * @return Le nombre actuel de maisons dans la CIUP
     */
	public int getNombreMaisons() {
		return nombreMaisons;
	}

    /**
     * @param nombreMaisons Le nouveau nombre de maisons
     */
	public void setNombreMaisons(int nombreMaisons) {
		this.nombreMaisons = nombreMaisons;
	}

    /**
     * Ajoute un étudiant à la CIUP.
     * @param e L'étudiant à ajouter
     */
	public void ajouterEtudiant(Etudiant e) {
	    if (nombreEtudiants < listeEtudiants.length) {
	        listeEtudiants[nombreEtudiants] = e;
	        nombreEtudiants++;
	        System.out.println("Étudiant ajouté : " + e.getPrenom() + " " + e.getNom());
	    } else {
	        System.out.println("Liste des étudiants pleine !");
	    }
	}
	
    /**
     * Supprime un étudiant de la CIUP.
     * @param e L'étudiant à supprimer
     */
	public void supprimerEtudiant(Etudiant e) {
	    int index = -1;
	    for (int i = 0; i < nombreEtudiants; i++) {
	        if (listeEtudiants[i] != null &&
	            listeEtudiants[i].getNom().equals(e.getNom()) &&
	            listeEtudiants[i].getPrenom().equals(e.getPrenom())) {
	            index = i;
	            break;
	        }
	    }

	    if (index != -1) {
	        for (int i = index; i < nombreEtudiants - 1; i++) {
	            listeEtudiants[i] = listeEtudiants[i + 1];
	        }
	        listeEtudiants[nombreEtudiants - 1] = null;
	        nombreEtudiants--;
	        System.out.println("Étudiant supprimé : " + e.getPrenom() + " " + e.getNom());
	    } else {
	        System.out.println("Étudiant non trouvé.");
	    }
	}
	
    /**
     * @return Un tableau contenant tous les étudiants actuellement inscrits à la CIUP
     */
	public Etudiant[] getTousLesEtudiants() {
	    return java.util.Arrays.copyOf(listeEtudiants, nombreEtudiants);
	}
}