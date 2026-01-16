package models;

public class Armure extends Item {
    private int defense;
    
    public Armure(String nom, String description, int valeur, int defense) {
        super(nom, description, "armure", valeur);
        this.defense = defense;
    }
    
    // Factory methods pour créer des armures
    public static Armure creerArmureCuir() {
        return new Armure("Armure en cuir", "Protection légère", 40, 5);
    }
    
    public static Armure creerArmureFer() {
        return new Armure("Armure en fer", "Protection solide", 100, 12);
    }
    
    public static Armure creerArmureAcier() {
        return new Armure("Armure en acier", "Protection renforcée", 180, 20);
    }
    
    public static Armure creerRobeMage() {
        return new Armure("Robe de mage", "Tissus enchantés", 90, 8);
    }
    
    public static Armure creerArmureDragon() {
        return new Armure("🛡️ Armure de Dragon", "Protection légendaire", 600, 35);
    }
    
    public int getDefense() {
        return defense;
    }
    
    @Override
    public String toString() {
        return getNom() + " (+" + defense + " défense) - " + getDescription() + " [" + getValeur() + " or]";
    }
}
