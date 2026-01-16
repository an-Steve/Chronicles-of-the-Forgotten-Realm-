package models;

public class Arme extends Item {
    private int degats;
    
    public Arme(String nom, String description, int valeur, int degats) {
        super(nom, description, "arme", valeur);
        this.degats = degats;
    }
    
    // Factory methods pour créer des armes
    public static Arme creerEpeeCourte() {
        return new Arme("Épée courte", "Une épée basique", 30, 10);
    }
    
    public static Arme creerEpeeLongue() {
        return new Arme("Épée longue", "Une épée de qualité", 80, 20);
    }
    
    public static Arme creerHacheBarbarie() {
        return new Arme("Hache de barbarie", "Hache lourde et puissante", 120, 30);
    }
    
    public static Arme creerBatonMagique() {
        return new Arme("Bâton magique", "Amplifie les sorts", 70, 15);
    }
    
    public static Arme creerDague() {
        return new Arme("Dague en acier", "Rapide et précise", 40, 12);
    }
    
    public static Arme creerExcalibur() {
        return new Arme("⚔️ EXCALIBUR", "L'épée légendaire", 500, 50);
    }
    
    public int getDegats() {
        return degats;
    }
    
    @Override
    public String toString() {
        return getNom() + " (+" + degats + " dégâts) - " + getDescription() + " [" + getValeur() + " or]";
    }
}
