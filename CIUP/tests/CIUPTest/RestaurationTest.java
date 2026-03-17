package CIUPTest;

import modeles.Restauration;

/**
 * Tests unitaires pour la classe Restauration.
 * @author Yassine
 */
public class RestaurationTest {
    
    private Restauration restaurant;
    
    public void setup() {
        restaurant = new Restauration();
        restaurant.setNomRestaurant("L'Escale");
        restaurant.setTypeCuisine("Française");
    }
    
    public void AjouterPlat_NormalInput_AddExpectedPlat() {
        setup();
        restaurant.ajouterPlat("Boeuf bourguignon", "Viande");
        assert restaurant.getNombrePlats() == 1 : "Le nombre de plats devrait être 1 après ajout";
        assert "Boeuf bourguignon".equals(restaurant.getMenu()[0]) : "Le premier plat devrait être 'Boeuf bourguignon'";
    }
    
    public void AjouterPlat_IllegalInput_ExpectedOutOfRangeError() {
        setup();
        // Remplir le menu
        for (int i = 0; i < 10; i++) {
            restaurant.ajouterPlat("Plat " + i, "Viande");
        }
        assert restaurant.getNombrePlats() == 10 : "Le menu devrait être plein (10 plats)";
        
        // Essayer d'ajouter un 11ème plat
        restaurant.ajouterPlat("Plat supplémentaire", "Viande");
        assert restaurant.getNombrePlats() == 10 : "Le nombre de plats ne devrait pas dépasser 10";
    }
    
    public void SupprimerPlat_ExistingPlat_DeleteExpectedPlat() {
        setup();
        restaurant.ajouterPlat("Ratatouille", "Végétarien");
        restaurant.ajouterPlat("Gratin dauphinois", "Végétarien");
        restaurant.ajouterPlat("Tarte tatin", "Dessert");
        
        restaurant.supprimerPlat("Gratin dauphinois");
        
        assert restaurant.getNombrePlats() == 2 : "Il devrait rester 2 plats après suppression";
        assert "Ratatouille".equals(restaurant.getMenu()[0]) : "Le premier plat devrait être 'Ratatouille'";
        assert "Tarte tatin".equals(restaurant.getMenu()[1]) : "Le second plat devrait être 'Tarte tatin'";
        assert restaurant.getMenu()[2] == null : "Le troisième slot devrait être null";
    }
    
    public void SupprimerPlat_NonExistingPlat_NoDeletion() {
        setup();
        restaurant.ajouterPlat("Crème brûlée", "Dessert");
        restaurant.supprimerPlat("Mousse au chocolat");
        
        assert restaurant.getNombrePlats() == 1 : "Le nombre de plats ne devrait pas changer";
    }

    public void FiltrerMenu_ParType_RetournePlatsFiltres() {
        setup();
        restaurant.ajouterPlat("Ratatouille", "Végétarien");
        restaurant.ajouterPlat("Boeuf bourguignon", "Viande");
        restaurant.ajouterPlat("Tarte tatin", "Dessert");
        restaurant.ajouterPlat("Salade César", "Végétarien");

        String[] platsVegetariens = restaurant.getMenuFiltré("Végétarien");
        assert platsVegetariens.length == 2 : "Il devrait y avoir 2 plats végétariens";
        assert platsVegetariens[0].equals("Ratatouille") : "Le premier plat végétarien devrait être 'Ratatouille'";
        assert platsVegetariens[1].equals("Salade César") : "Le second plat végétarien devrait être 'Salade César'";
    }
    
    public static void main(String[] args) {
        RestaurationTest tests = new RestaurationTest();
        
        // Exécuter les tests
        tests.AjouterPlat_NormalInput_AddExpectedPlat();
        tests.AjouterPlat_IllegalInput_ExpectedOutOfRangeError();
        tests.SupprimerPlat_ExistingPlat_DeleteExpectedPlat();
        tests.SupprimerPlat_NonExistingPlat_NoDeletion();
        tests.FiltrerMenu_ParType_RetournePlatsFiltres();
        
        System.out.println("Tous les tests ont réussi!");
    }
}