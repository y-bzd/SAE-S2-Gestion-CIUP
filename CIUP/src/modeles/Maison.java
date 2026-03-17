package modeles;

/**
 * Représente une maison de la Cité Internationale Universitaire de Paris (CIUP).
 * Cette classe gère les informations d'une maison, ses étudiants résidents et sa liste d'attente.
 * Chaque maison a une capacité limitée et peut gérer une liste d'attente pour les étudiants
 * souhaitant y résider.
 * @author Youcef
 */
public class Maison {

    private String nomDetaille;
    private String nationalite;
    private String directeur;
    private String localisationGPS;
    private int nbChambres;
    private Etudiant[] listeEtudiants;
    private int nombreEtudiants;
    private Etudiant[] listeAttente;
    private int nbAttente;

    /**
     * Constructeur par défaut d'une maison.
     * Initialise les tableaux d'étudiants et la liste d'attente avec des capacités par défaut.
     */
    public Maison() {
        this.listeEtudiants = new Etudiant[10];
        this.nombreEtudiants = 0;
        this.listeAttente = new Etudiant[50];
        this.nbAttente = 0;
    }

    /**
     * Ajoute un étudiant à la maison si la capacité le permet.
     * @param etudiant L'étudiant à ajouter à la maison
     */
    public void ajouterEtudiant(Etudiant etudiant) {
        if (nombreEtudiants < listeEtudiants.length) {
            listeEtudiants[nombreEtudiants] = etudiant;
            nombreEtudiants++;
            System.out.println("Étudiant ajouté à la maison: " + nomDetaille);
        } else {
            System.out.println("La maison est pleine, impossible d'ajouter un nouvel étudiant.");
        }
    }

    /**
     * Supprime un étudiant de la maison.
     * @param etudiant L'étudiant à supprimer de la maison
     */
    public void supprimerEtudiant(Etudiant etudiant) {
        int index = -1;
        boolean trouve = false;
        for (int i = 0; i < nombreEtudiants; i++) {
            if (listeEtudiants[i] != null && listeEtudiants[i].getNom().compareTo(etudiant.getNom()) == 0
                    && listeEtudiants[i].getPrenom().compareTo(etudiant.getPrenom()) == 0) {
                index = i;
                trouve = true;
            }
        }
        if (trouve) {
            for (int i = index; i < nombreEtudiants - 1; i++) {
                listeEtudiants[i] = listeEtudiants[i + 1];
            }
            listeEtudiants[nombreEtudiants - 1] = null;
            nombreEtudiants--;
            System.out.println("Étudiant supprimé de la maison: " + nomDetaille);
        } else {
            System.out.println("Étudiant non trouvé dans la maison: " + nomDetaille);
        }
    }

    /**
     * Affiche les informations de base de la maison dans la console.
     */
    public void afficherDetails() {
        System.out.println("Nom détaillé: " + nomDetaille);
        System.out.println("Nationalité: " + nationalite);
        System.out.println("Directeur: " + directeur);
        System.out.println("Localisation GPS: " + localisationGPS);
        System.out.println("Nombre de chambres: " + nbChambres);
    }
    
    /**
     * Vérifie si un étudiant est actuellement résident de la maison.
     * @param etudiant L'étudiant à rechercher
     * @return true si l'étudiant est résident, false sinon
     */
    public boolean contientEtudiant(Etudiant etudiant) {
        for (int i = 0; i < nombreEtudiants; i++) {
            if (listeEtudiants[i] != null &&
                listeEtudiants[i].getNom().equals(etudiant.getNom()) &&
                listeEtudiants[i].getPrenom().equals(etudiant.getPrenom())) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Ajoute un étudiant à la liste d'attente de la maison.
     * @param etudiant L'étudiant à ajouter en liste d'attente
     */
    public void ajouterEnListeAttente(Etudiant etudiant) {
        if (nbAttente < listeAttente.length) {
            listeAttente[nbAttente++] = etudiant;
            System.out.println("Étudiant ajouté à la liste d'attente de : " + nomDetaille);
        } else {
            System.out.println("Liste d'attente pleine !");
        }
    }
    
    /**
     * Affiche les détails complets de la maison, incluant la liste des résidents
     * et la liste d'attente.
     */
    public void afficherDetailsComplets() {
    	System.out.println("===== Maison : " + nomDetaille + " =====");
    	afficherDetails();

    	System.out.println("Étudiants inscrits :");
    	for (int i = 0; i < nombreEtudiants; i++) {
    	    Etudiant e = listeEtudiants[i];
    	    if (e != null) System.out.println(" - " + e.getPrenom() + " " + e.getNom());
    	}

    	System.out.println("Liste d'attente :");
    	for (int i = 0; i < nbAttente; i++) {
    	    Etudiant e = listeAttente[i];
    	    if (e != null) System.out.println(" * " + e.getPrenom() + " " + e.getNom());
    	}
    }

    // Getters and Setters
    /**
     * @return Le nom détaillé de la maison
     */
    public String getNomDetaille() {
        return nomDetaille;
    }

    /**
     * @param nomDetaille Le nouveau nom détaillé de la maison
     */
    public void setNomDetaille(String nomDetaille) {
        this.nomDetaille = nomDetaille;
    }

    /**
     * @return La nationalité principale de la maison
     */
    public String getNationalite() {
        return nationalite;
    }

    /**
     * @param nationalite La nouvelle nationalité de la maison
     */
    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    /**
     * @return Le nom du directeur de la maison
     */
    public String getDirecteur() {
        return directeur;
    }

    /**
     * @param directeur Le nouveau directeur de la maison
     */
    public void setDirecteur(String directeur) {
        this.directeur = directeur;
    }

    /**
     * @return Les coordonnées GPS de la maison
     */
    public String getLocalisationGPS() {
        return localisationGPS;
    }

    /**
     * @param localisationGPS Les nouvelles coordonnées GPS de la maison
     */
    public void setLocalisationGPS(String localisationGPS) {
        this.localisationGPS = localisationGPS;
    }

    /**
     * @return Le nombre de chambres disponibles dans la maison
     */
    public int getNbChambres() {
        return nbChambres;
    }

    /**
     * @param nbChambres Le nouveau nombre de chambres de la maison
     */
    public void setNbChambres(int nbChambres) {
        this.nbChambres = nbChambres;
    }
    
    /**
     * @return Le nombre actuel d'étudiants résidents
     */
    public int getNbEtudiants() {
        return nombreEtudiants;
    }

    /**
     * @param nombreetudiants Le nouveau nombre d'étudiants résidents
     */
    public void setNbEtudiants(int nombreetudiants) {
        this.nombreEtudiants = nombreetudiants;
    }
    
    /**
     * Récupère un étudiant résident à un index donné.
     * @param index L'index de l'étudiant dans la liste des résidents
     * @return L'étudiant à l'index spécifié ou null si l'index est invalide
     */
    public Etudiant getEtudiant(int index) {
        return (index >= 0 && index < nombreEtudiants) ? listeEtudiants[index] : null;
    }

    /**
     * @return Le nombre d'étudiants en liste d'attente
     */
    public int getNbAttente() {
        return nbAttente;
    }

    /**
     * Récupère un étudiant de la liste d'attente à un index donné.
     * @param index L'index de l'étudiant dans la liste d'attente
     * @return L'étudiant à l'index spécifié ou null si l'index est invalide
     */
    public Etudiant getEtudiantAttente(int index) {
        return (index >= 0 && index < nbAttente) ? listeAttente[index] : null;
    }

    /**
     * @return Une représentation textuelle de la maison (son nom détaillé)
     */
    @Override
    public String toString() {
        return this.getNomDetaille();
    }
}