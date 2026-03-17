package modeles;

/**
 * Représente un étudiant de la Cité Internationale Universitaire de Paris (CIUP).
 * Cette classe gère les informations personnelles d'un étudiant et son inscription dans une maison.
 * @author Yassine
 */
public class Etudiant {

    private String nom;
    private String prenom;
    private String nationalite;
    private int anneeInscription;
    private String dateDeNaissance;
    private int numEtudiant;
    private String formation;
    private Maison maison;
    
    /**
     * Constructeur par défaut de la classe Etudiant.
     */
    public Etudiant() {
    	
    }

    /**
     * Constructeur avec nom et prénom de l'étudiant.
     * @param nom Le nom de famille de l'étudiant
     * @param prenom Le prénom de l'étudiant
     */
    public Etudiant(String nom, String prenom) {
    	this.nom = nom;
    	this.prenom = prenom;
    }

    /**
     * Inscrit l'étudiant dans une maison de la CIUP.
     * Si l'étudiant était déjà inscrit dans une autre maison, il est d'abord désinscrit.
     * @param maison La maison dans laquelle inscrire l'étudiant
     */
	public void inscrireMaison(Maison maison) {
        if (this.maison != null) {
            this.maison.supprimerEtudiant(this);
        }
        this.maison = maison;
        maison.ajouterEtudiant(this);
    }

    /**
     * Affiche les détails de l'étudiant dans la console.
     * Inclut toutes les informations personnelles sauf la maison d'inscription.
     */
    public void afficherDetails() {
        System.out.println("Nom: " + nom);
        System.out.println("Prénom: " + prenom);
        System.out.println("Nationalité: " + nationalite);
        System.out.println("Année d'inscription: " + anneeInscription);
        System.out.println("Date de naissance: " + dateDeNaissance);
        System.out.println("Numéro étudiant: " + numEtudiant);
        System.out.println("Formation: " + formation);
    }

    // Getters and Setters
    /**
     * @return Le nom de famille de l'étudiant
     */
    public String getNom() {
        return nom;
    }

    /**
     * @param nom Le nouveau nom de famille de l'étudiant
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * @return Le prénom de l'étudiant
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * @param prenom Le nouveau prénom de l'étudiant
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * @return La nationalité de l'étudiant
     */
    public String getNationalite() {
        return nationalite;
    }

    /**
     * @param nationalite La nouvelle nationalité de l'étudiant
     */
    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    /**
     * @return L'année d'inscription de l'étudiant à la CIUP
     */
    public int getAnneeInscription() {
        return anneeInscription;
    }

    /**
     * @param anneeInscription La nouvelle année d'inscription de l'étudiant
     */
    public void setAnneeInscription(int anneeInscription) {
        this.anneeInscription = anneeInscription;
    }

    /**
     * @return La date de naissance de l'étudiant au format String
     */
    public String getDateDeNaissance() {
        return dateDeNaissance;
    }

    /**
     * @param dateDeNaissance La nouvelle date de naissance de l'étudiant
     */
    public void setDateDeNaissance(String dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    /**
     * @return Le numéro d'étudiant
     */
    public int getNumEtudiant() {
        return numEtudiant;
    }

    /**
     * @param numEtudiant Le nouveau numéro d'étudiant
     */
    public void setNumEtudiant(int numEtudiant) {
        this.numEtudiant = numEtudiant;
    }

    /**
     * @return La formation suivie par l'étudiant
     */
    public String getFormation() {
        return formation;
    }

    /**
     * @param formation La nouvelle formation de l'étudiant
     */
    public void setFormation(String formation) {
        this.formation = formation;
    }

    /**
     * @return La maison dans laquelle l'étudiant est inscrit, ou null s'il n'est pas inscrit
     */
    public Maison getMaison() {
        return maison;
    }

    /**
     * @param maison La nouvelle maison d'inscription de l'étudiant
     */
    public void setMaison(Maison maison) {
        this.maison = maison;
    }

}