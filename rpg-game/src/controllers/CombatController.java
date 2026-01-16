package controllers;

import models.*;
import utils.Affichage;
import java.util.Scanner;

public class CombatController {
    private Scanner scanner;
    
    public CombatController(Scanner scanner) {
        this.scanner = scanner;
    }
    
    public boolean commencerCombat(Personnage joueur, Ennemi ennemi) {
        System.out.println("\n" + Affichage.ROUGE + "⚔️  COMBAT COMMENCE ! ⚔️" + Affichage.RESET);
        System.out.println("Un " + ennemi.getNom() + " apparaît !");
        
        if (ennemi.estBoss()) {
            Affichage.afficherBoss();
        }
        
        while (joueur.estVivant() && ennemi.estVivant()) {
            afficherEtatCombat(joueur, ennemi);
            
            System.out.println("\n--- Votre tour ---");
            System.out.println("1. Attaquer");
            System.out.println("2. Défendre");
            System.out.println("3. Utiliser objet");
            System.out.println("4. Compétence spéciale");
            System.out.println("5. Fuir");
            
            System.out.print("\nVotre choix: ");
            String choix = scanner.nextLine();
            
            switch(choix) {
                case "1":
                    tourAttaque(joueur, ennemi);
                    break;
                case "2":
                    tourDefense(joueur, ennemi);
                    break;
                case "3":
                    tourObjet(joueur);
                    continue; // Pas de tour ennemi si utilisation objet
                case "4":
                    tourCompetence(joueur, ennemi);
                    break;
                case "5":
                    if (tentativeFuite(joueur)) {
                        System.out.println("Vous avez réussi à fuir !");
                        return false;
                    }
                    System.out.println("Impossible de fuir !");
                    break;
                default:
                    System.out.println("Choix invalide, vous perdez votre tour !");
            }
            
            // Tour de l'ennemi
            if (ennemi.estVivant()) {
                tourEnnemi(joueur, ennemi);
            }
            
            // Petite pause pour la lisibilité
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }
        
        if (joueur.estVivant()) {
            victoire(joueur, ennemi);
            return true;
        } else {
            defaite();
            return false;
        }
    }
    
    private void tourAttaque(Personnage joueur, Ennemi ennemi) {
        int degats = joueur.calculerDegatsAttaque();
        boolean critique = Math.random() < 0.15; // 15% de chance de critique
        
        if (critique) {
            degats = (int)(degats * 1.5);
            System.out.println("\n💥 COUP CRITIQUE ! 💥");
        }
        
        ennemi.recevoirDegats(degats);
        System.out.println("Vous infligez " + degats + " dégâts à " + ennemi.getNom() + " !");
        
        if (!ennemi.estVivant()) {
            System.out.println(Affichage.VERT + ennemi.getNom() + " est vaincu !" + Affichage.RESET);
        }
    }
    
    private void tourDefense(Personnage joueur, Ennemi ennemi) {
        System.out.println("\nVous prenez une position défensive !");
        joueur.soigner(10);
        System.out.println("Vous récupérez 10 PV.");
        
        // L'ennemi attaque mais les dégâts sont réduits
        int degats = ennemi.attaquer() / 2;
        joueur.recevoirDegats(degats);
        System.out.println(ennemi.getNom() + " attaque mais vous bloquez ! Seulement " + degats + " dégâts subis.");
    }
    
    private void tourObjet(Personnage joueur) {
        if (joueur.getInventaire().isEmpty()) {
            System.out.println("\nVotre inventaire est vide !");
            return;
        }
        
        System.out.println("\n--- Inventaire ---");
        for (int i = 0; i < joueur.getInventaire().size(); i++) {
            System.out.println((i + 1) + ". " + joueur.getInventaire().get(i));
        }
        System.out.println("0. Annuler");
        
        System.out.print("\nUtiliser quel objet ? ");
        try {
            int choix = Integer.parseInt(scanner.nextLine());
            if (choix > 0 && choix <= joueur.getInventaire().size()) {
                joueur.getInventaire().get(choix - 1).utiliser(joueur);
            }
        } catch (NumberFormatException e) {
            System.out.println("Choix invalide.");
        }
    }
    
    private void tourCompetence(Personnage joueur, Ennemi ennemi) {
        String classe = joueur.getClasse().toLowerCase();
        int coutMana = 20;
        
        if (joueur.getManaActuel() < coutMana) {
            System.out.println("\nPas assez de mana ! (Coût: " + coutMana + ")");
            return;
        }
        
        joueur.setManaActuel(joueur.getManaActuel() - coutMana);
        
        switch(classe) {
            case "guerrier":
                int degats = joueur.getForce() * 4;
                ennemi.recevoirDegats(degats);
                System.out.println("\n⚔️  FRAPPE PUISSANTE ! Vous infligez " + degats + " dégâts !");
                break;
            case "mage":
                int degatsBoule = joueur.getIntelligence() * 5;
                ennemi.recevoirDegats(degatsBoule);
                System.out.println("\n🔥 BOULE DE FEU ! Vous infligez " + degatsBoule + " dégâts magiques !");
                break;
            case "voleur":
                if (Math.random() < 0.7) {
                    int degatsAssassin = joueur.getAgilite() * 6;
                    ennemi.recevoirDegats(degatsAssassin);
                    System.out.println("\n🗡️  ASSASSINAT ! Coup critique de " + degatsAssassin + " dégâts !");
                } else {
                    System.out.println("\n🗡️  L'assassinat a échoué !");
                }
                break;
            case "paladin":
                int degatsLumiere = (joueur.getForce() + joueur.getIntelligence()) * 2;
                ennemi.recevoirDegats(degatsLumiere);
                joueur.soigner(30);
                System.out.println("\n✨ LUMIÈRE DIVINE ! " + degatsLumiere + " dégâts + 30 PV soignés !");
                break;
        }
    }
    
    private boolean tentativeFuite(Personnage joueur) {
        double chance = joueur.getAgilite() / 100.0 + 0.3;
        return Math.random() < chance;
    }
    
    private void tourEnnemi(Personnage joueur, Ennemi ennemi) {
        System.out.println("\n--- Tour de " + ennemi.getNom() + " ---");
        int degats = ennemi.attaquer();
        joueur.recevoirDegats(degats);
        System.out.println(ennemi.getNom() + " vous inflige " + degats + " dégâts !");
        
        if (!joueur.estVivant()) {
            System.out.println(Affichage.ROUGE + "Vous êtes mort..." + Affichage.RESET);
        }
    }
    
    private void victoire(Personnage joueur, Ennemi ennemi) {
        System.out.println("\n" + Affichage.VERT + "═══════════════════════════════");
        System.out.println("     VICTOIRE !");
        System.out.println("═══════════════════════════════" + Affichage.RESET);
        
        joueur.ajouterExperience(ennemi.getXpDonne());
        joueur.setOr(joueur.getOr() + ennemi.getOrDonne());
        System.out.println("+" + ennemi.getOrDonne() + " or gagné !");
        
        // Chance de loot
        if (Math.random() < 0.4) {
            Item loot = Item.creerPotionSoin();
            joueur.ajouterItem(loot);
            System.out.println("Vous trouvez : " + loot.getNom() + " !");
        }
    }
    
    private void defaite() {
        System.out.println("\n" + Affichage.ROUGE);
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║        GAME OVER                   ║");
        System.out.println("║   Vous êtes mort au combat...      ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println(Affichage.RESET);
    }
    
    private void afficherEtatCombat(Personnage joueur, Ennemi ennemi) {
        System.out.println("\n" + Affichage.CYAN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + Affichage.RESET);
        System.out.println(Affichage.VERT + joueur.getNom() + Affichage.RESET + 
                         " - PV: " + joueur.getPvActuel() + "/" + joueur.getPvMax() + 
                         " | Mana: " + joueur.getManaActuel() + "/" + joueur.getManaMax());
        System.out.println(Affichage.ROUGE + ennemi.getNom() + Affichage.RESET + 
                         " - PV: " + ennemi.getPvActuel() + "/" + ennemi.getPvMax() + 
                         " " + ennemi.getBarreVie());
        System.out.println(Affichage.CYAN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + Affichage.RESET);
    }
}
