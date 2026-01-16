package models;

import java.util.ArrayList;
import java.util.List;

public class Personnage {
    private String nom;
    private String classe;
    private int niveau;
    private int experience;
    private int experienceMax;
    
    // Stats
    private int pvMax;
    private int pvActuel;
    private int manaMax;
    private int manaActuel;
    private int force;
    private int intelligence;
    private int agilite;
    private int constitution;
    
    // Inventaire
    private List<Item> inventaire;
    private Arme armeEquipee;
    private Armure armureEquipee;
    private int or;
    
    public Personnage(String nom, String classe) {
        this.nom = nom;
        this.classe = classe;
        this.niveau = 1;
        this.experience = 0;
        this.experienceMax = 100;
        this.inventaire = new ArrayList<>();
        this.or = 50;
        
        initStatsParClasse(classe);
    }
    
    private void initStatsParClasse(String classe) {
        switch(classe.toLowerCase()) {
            case "guerrier":
                this.force = 15;
                this.intelligence = 5;
                this.agilite = 8;
                this.constitution = 12;
                this.pvMax = 120;
                this.manaMax = 30;
                break;
            case "mage":
                this.force = 5;
                this.intelligence = 15;
                this.agilite = 7;
                this.constitution = 8;
                this.pvMax = 80;
                this.manaMax = 120;
                break;
            case "voleur":
                this.force = 8;
                this.intelligence = 8;
                this.agilite = 15;
                this.constitution = 9;
                this.pvMax = 90;
                this.manaMax = 50;
                break;
            case "paladin":
                this.force = 12;
                this.intelligence = 10;
                this.agilite = 7;
                this.constitution = 11;
                this.pvMax = 110;
                this.manaMax = 70;
                break;
            default:
                this.force = 10;
                this.intelligence = 10;
                this.agilite = 10;
                this.constitution = 10;
                this.pvMax = 100;
                this.manaMax = 50;
        }
        this.pvActuel = this.pvMax;
        this.manaActuel = this.manaMax;
    }
    
    public void ajouterExperience(int xp) {
        this.experience += xp;
        System.out.println("+" + xp + " XP gagné !");
        
        while (this.experience >= this.experienceMax) {
            monterNiveau();
        }
    }
    
    private void monterNiveau() {
        this.niveau++;
        this.experience -= this.experienceMax;
        this.experienceMax = (int)(this.experienceMax * 1.5);
        
        // Augmentation des stats
        this.force += 2;
        this.intelligence += 2;
        this.agilite += 2;
        this.constitution += 2;
        this.pvMax += 20;
        this.manaMax += 10;
        this.pvActuel = this.pvMax;
        this.manaActuel = this.manaMax;
        
        System.out.println("\n🎉 NIVEAU SUPÉRIEUR ! Vous êtes maintenant niveau " + this.niveau + " !");
        System.out.println("Toutes vos stats ont augmenté !");
    }
    
    public void recevoirDegats(int degats) {
        int degatsReels = Math.max(0, degats - (this.constitution / 2));
        this.pvActuel -= degatsReels;
        if (this.pvActuel < 0) this.pvActuel = 0;
    }
    
    public void soigner(int montant) {
        this.pvActuel = Math.min(this.pvMax, this.pvActuel + montant);
    }
    
    public void restaurerMana(int montant) {
        this.manaActuel = Math.min(this.manaMax, this.manaActuel + montant);
    }
    
    public int calculerDegatsAttaque() {
        int degatsBase = this.force * 2;
        if (armeEquipee != null) {
            degatsBase += armeEquipee.getDegats();
        }
        // Variation aléatoire de ±20%
        int variation = (int)(degatsBase * 0.2);
        return degatsBase + (int)(Math.random() * variation * 2) - variation;
    }
    
    public void ajouterItem(Item item) {
        inventaire.add(item);
    }
    
    public void retirerItem(Item item) {
        inventaire.remove(item);
    }
    
    public void equiperArme(Arme arme) {
        this.armeEquipee = arme;
        System.out.println("Vous avez équipé : " + arme.getNom());
    }
    
    public void equiperArmure(Armure armure) {
        this.armureEquipee = armure;
        this.constitution += armure.getDefense();
        System.out.println("Vous avez équipé : " + armure.getNom());
    }
    
    public boolean estVivant() {
        return this.pvActuel > 0;
    }
    
    public void afficherStats() {
        System.out.println("\n=== " + nom + " - " + classe + " (Niv. " + niveau + ") ===");
        System.out.println("PV: " + pvActuel + "/" + pvMax);
        System.out.println("Mana: " + manaActuel + "/" + manaMax);
        System.out.println("XP: " + experience + "/" + experienceMax);
        System.out.println("\n--- Stats ---");
        System.out.println("Force: " + force);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Agilité: " + agilite);
        System.out.println("Constitution: " + constitution);
        System.out.println("\nOr: " + or + " pièces");
        if (armeEquipee != null) {
            System.out.println("Arme: " + armeEquipee.getNom() + " (+" + armeEquipee.getDegats() + " dégâts)");
        }
        if (armureEquipee != null) {
            System.out.println("Armure: " + armureEquipee.getNom() + " (+" + armureEquipee.getDefense() + " défense)");
        }
    }
    
    // Getters et Setters
    public String getNom() { return nom; }
    public String getClasse() { return classe; }
    public int getNiveau() { return niveau; }
    public int getPvActuel() { return pvActuel; }
    public int getPvMax() { return pvMax; }
    public int getManaActuel() { return manaActuel; }
    public int getManaMax() { return manaMax; }
    public int getForce() { return force; }
    public int getIntelligence() { return intelligence; }
    public int getAgilite() { return agilite; }
    public int getOr() { return or; }
    public void setOr(int or) { this.or = or; }
    public List<Item> getInventaire() { return inventaire; }
    public Arme getArmeEquipee() { return armeEquipee; }
    public void setPvActuel(int pv) { this.pvActuel = pv; }
    public void setManaActuel(int mana) { this.manaActuel = mana; }
}
