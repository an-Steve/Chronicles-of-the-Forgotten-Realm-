package models;

public class Ennemi {
    private String nom;
    private int pvMax;
    private int pvActuel;
    private int force;
    private int defense;
    private int xpDonne;
    private int orDonne;
    private boolean estBoss;
    
    public Ennemi(String nom, int pvMax, int force, int defense, int xpDonne, int orDonne, boolean estBoss) {
        this.nom = nom;
        this.pvMax = pvMax;
        this.pvActuel = pvMax;
        this.force = force;
        this.defense = defense;
        this.xpDonne = xpDonne;
        this.orDonne = orDonne;
        this.estBoss = estBoss;
    }
    
    public void recevoirDegats(int degats) {
        int degatsReels = Math.max(0, degats - this.defense);
        this.pvActuel -= degatsReels;
        if (this.pvActuel < 0) this.pvActuel = 0;
    }
    
    public int attaquer() {
        // Variation aléatoire de ±30%
        int degatsBase = this.force;
        int variation = (int)(degatsBase * 0.3);
        return degatsBase + (int)(Math.random() * variation * 2) - variation;
    }
    
    public boolean estVivant() {
        return this.pvActuel > 0;
    }
    
    public String getBarreVie() {
        int longueur = 20;
        int rempli = (int)((double)pvActuel / pvMax * longueur);
        StringBuilder barre = new StringBuilder("[");
        for (int i = 0; i < longueur; i++) {
            if (i < rempli) {
                barre.append("█");
            } else {
                barre.append("░");
            }
        }
        barre.append("]");
        return barre.toString();
    }
    
    // Factory methods pour créer différents types d'ennemis
    public static Ennemi creerGobelin() {
        return new Ennemi("Gobelin", 40, 8, 2, 30, 15, false);
    }
    
    public static Ennemi creerLoup() {
        return new Ennemi("Loup sauvage", 50, 12, 1, 40, 20, false);
    }
    
    public static Ennemi creerOrc() {
        return new Ennemi("Orc guerrier", 70, 15, 5, 60, 35, false);
    }
    
    public static Ennemi creerSquelette() {
        return new Ennemi("Squelette", 45, 10, 3, 35, 18, false);
    }
    
    public static Ennemi creerTroll() {
        return new Ennemi("Troll des montagnes", 100, 20, 8, 100, 60, false);
    }
    
    public static Ennemi creerDragon() {
        return new Ennemi("🐉 DRAGON ANCIEN", 250, 35, 15, 500, 200, true);
    }
    
    public static Ennemi creerNecromancien() {
        return new Ennemi("⚫ Nécromancien Noir", 180, 30, 10, 400, 150, true);
    }
    
    // Getters
    public String getNom() { return nom; }
    public int getPvActuel() { return pvActuel; }
    public int getPvMax() { return pvMax; }
    public int getXpDonne() { return xpDonne; }
    public int getOrDonne() { return orDonne; }
    public boolean estBoss() { return estBoss; }
}
