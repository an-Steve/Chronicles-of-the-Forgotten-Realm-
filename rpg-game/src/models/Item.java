package models;

public class Item {
    private String nom;
    private String description;
    private String type; // "potion", "arme", "armure", "clé", "quête"
    private int valeur;
    
    public Item(String nom, String description, String type, int valeur) {
        this.nom = nom;
        this.description = description;
        this.type = type;
        this.valeur = valeur;
    }
    
    // Factory methods pour créer des items communs
    public static Item creerPotionSoin() {
        return new Item("Potion de soin", "Restaure 50 PV", "potion_soin", 20);
    }
    
    public static Item creerPotionMana() {
        return new Item("Potion de mana", "Restaure 30 Mana", "potion_mana", 25);
    }
    
    public static Item creerPotionGrande() {
        return new Item("Grande potion", "Restaure 100 PV", "potion_soin", 50);
    }
    
    public static Item creerCleOr() {
        return new Item("Clé en or", "Ouvre les portes dorées", "clé", 0);
    }
    
    public static Item creerCleArgent() {
        return new Item("Clé en argent", "Ouvre les portes argentées", "clé", 0);
    }
    
    public void utiliser(Personnage personnage) {
        switch(this.type) {
            case "potion_soin":
                if (this.nom.contains("Grande")) {
                    personnage.soigner(100);
                    System.out.println("Vous avez été soigné de 100 PV !");
                } else {
                    personnage.soigner(50);
                    System.out.println("Vous avez été soigné de 50 PV !");
                }
                personnage.retirerItem(this);
                break;
            case "potion_mana":
                personnage.restaurerMana(30);
                System.out.println("Vous avez restauré 30 Mana !");
                personnage.retirerItem(this);
                break;
            default:
                System.out.println("Cet objet ne peut pas être utilisé maintenant.");
        }
    }
    
    // Getters
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public String getType() { return type; }
    public int getValeur() { return valeur; }
    
    @Override
    public String toString() {
        return nom + " - " + description + " (" + valeur + " or)";
    }
}
