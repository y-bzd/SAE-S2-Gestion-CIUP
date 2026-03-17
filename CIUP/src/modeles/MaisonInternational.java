package modeles;

/**
 * Représente la Maison Internationale de la CIUP, une maison spéciale qui accueille
 * des étudiants de toutes nationalités et propose des services supplémentaires.
 * Cette classe hérite de la classe Maison et ajoute des fonctionnalités spécifiques.
 * @author Youcef
 */
public class MaisonInternational extends Maison {
	private static final int CAPACITE_MAX = 100;  // Plus grande capacité que les maisons normales
	private String[] services;  // Services spéciaux offerts
	private int nbServices;
	private String directeur;
    private String localisationGPS;
    private int nbChambres;
    private Etudiant[] listeEtudiants;
    private int nombreEtudiants;
    private Etudiant[] listeAttente;
    private int nbAttente;
    
    /**
     * Constructeur par défaut de la Maison Internationale.
     * Initialise la maison avec ses caractéristiques spécifiques et ses services par défaut.
     */
    public MaisonInternational() {
        super();
        this.setNomDetaille("Maison Internationale");
        this.setNationalite("Internationale");
        this.setDirecteur("Direction Internationale CIUP");
        this.setLocalisationGPS("48.8189, 2.3387");  // Coordonnées au centre de la CIUP
        this.setNbChambres(CAPACITE_MAX);
        this.services = new String[10];
        this.nbServices = 0;
        
        // Ajout des services spéciaux par défaut
        ajouterService("Accueil 24/7");
        ajouterService("Service de traduction");
        ajouterService("Assistance administrative");
        ajouterService("Espace de coworking");
        ajouterService("Salle de conférence internationale");
    }

    /**
     * Ajoute un nouveau service à la liste des services proposés.
     * @param service Le nom du service à ajouter
     */
    public void ajouterService(String service) {
        if (nbServices < services.length) {
            services[nbServices++] = service;
        }
    }

    /**
     * Affiche les détails de la maison internationale, y compris ses services spéciaux.
     * Cette méthode surcharge celle de la classe Maison.
     */
    @Override
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("\nServices spéciaux :");
        for (int i = 0; i < nbServices; i++) {
            System.out.println("- " + services[i]);
        }
    }

    /**
     * Ajoute un étudiant à la maison internationale.
     * Cette méthode surcharge celle de la classe Maison pour accepter tous les étudiants
     * sans restriction de nationalité.
     * @param etudiant L'étudiant à ajouter
     */
    @Override
    public void ajouterEtudiant(Etudiant etudiant) {
        // La maison internationale accepte tous les étudiants sans restriction de nationalité
        super.ajouterEtudiant(etudiant);
    }

    /**
     * @return Le nom du directeur de la maison internationale
     */
	public String getDirecteur() {
		return directeur;
	}

    /**
     * @param directeur Le nouveau directeur de la maison internationale
     */
	public void setDirecteur(String directeur) {
		this.directeur = directeur;
	}

    /**
     * @return Les coordonnées GPS de la maison internationale
     */
	public String getLocalisationGPS() {
		return localisationGPS;
	}

    /**
     * @param localisationGPS Les nouvelles coordonnées GPS de la maison internationale
     */
	public void setLocalisationGPS(String localisationGPS) {
		this.localisationGPS = localisationGPS;
	}

    /**
     * @return Le nombre de chambres de la maison internationale
     */
	public int getNbChambres() {
		return nbChambres;
	}

    /**
     * @param nbChambres Le nouveau nombre de chambres de la maison internationale
     */
	public void setNbChambres(int nbChambres) {
		this.nbChambres = nbChambres;
	}

    /**
     * @return Le tableau des étudiants résidents
     */
	public Etudiant[] getListeEtudiants() {
		return listeEtudiants;
	}

    /**
     * @param listeEtudiants Le nouveau tableau des étudiants résidents
     */
	public void setListeEtudiants(Etudiant[] listeEtudiants) {
		this.listeEtudiants = listeEtudiants;
	}

    /**
     * @return Le nombre actuel d'étudiants résidents
     */
	public int getNombreEtudiants() {
		return nombreEtudiants;
	}

    /**
     * @param nombreEtudiants Le nouveau nombre d'étudiants résidents
     */
	public void setNombreEtudiants(int nombreEtudiants) {
		this.nombreEtudiants = nombreEtudiants;
	}

    /**
     * @return Le tableau des étudiants en liste d'attente
     */
	public Etudiant[] getListeAttente() {
		return listeAttente;
	}

    /**
     * @param listeAttente Le nouveau tableau des étudiants en liste d'attente
     */
	public void setListeAttente(Etudiant[] listeAttente) {
		this.listeAttente = listeAttente;
	}

    /**
     * @return Le nombre d'étudiants en liste d'attente
     */
	public int getNbAttente() {
		return nbAttente;
	}

    /**
     * @param nbAttente Le nouveau nombre d'étudiants en liste d'attente
     */
	public void setNbAttente(int nbAttente) {
		this.nbAttente = nbAttente;
	}
}