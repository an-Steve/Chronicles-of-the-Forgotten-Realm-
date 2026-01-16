package controllers;

import models.*;
import services.MondeManager;
import utils.Affichage;
import java.util.Scanner;

public class GameController {
    private Scanner scanner;
    private Personnage joueur;
    private MondeManager mondeManager;
    private CombatController combatController;
    private Zone zoneActuelle;
    private boolean jeuEnCours;
    
    public GameController() {
        this.scanner = new Scanner(System.in);
        this.mondeManager = new MondeManager();
        this.combatController = new CombatController(scanner);
        this.jeuEnCours = true;
    }
    
    public void start() {
        Affichage.afficherTitre();
        creerPersonnage();
        
        // Zone de départ
        zoneActuelle = mondeManager.getZone("Village de Lumière");
        
        System.out.println("\n" + Affichage.VERT + "Votre aventure commence..." + Affichage.RESET);
        System.out.println("Vous vous réveillez dans le " + zoneActuelle.getNom() + ".");
        
        // Équipement de départ
        donnerEquipementDepart();
        
        Affichage.pause();
        scanner.nextLine();
        
        // Boucle principale
        while (jeuEnCours && joueur.estVivant()) {
            afficherMenuPrincipal();
        }
        
        System.out.println("\n" + Affichage.CYAN + "Merci d'avoir joué à Chronicles of the Forgotten Realm !" + Affichage.RESET);
        scanner.close();
    }
    
    private void creerPersonnage() {
        System.out.println("\n" + Affichage.JAUNE + "═══════ CRÉATION DU PERSONNAGE ═══════" + Affichage.RESET);
        
        System.out.print("\nEntrez le nom de votre héros: ");
        String nom = scanner.nextLine();
        
        System.out.println("\nChoisissez votre classe:");
        System.out.println("1. Guerrier - Maître de la force brute (⚔️  +Force, +PV)");
        System.out.println("2. Mage - Utilisateur de magie puissante (🔮 +Intelligence, +Mana)");
        System.out.println("3. Voleur - Expert en agilité (🗡️  +Agilité, Coups critiques)");
        System.out.println("4. Paladin - Guerrier sacré équilibré (✨ +Équilibré, Soins)");
        
        System.out.print("\nVotre choix (1-4): ");
        String choixClasse = scanner.nextLine();
        
        String classe = switch(choixClasse) {
            case "1" -> "Guerrier";
            case "2" -> "Mage";
            case "3" -> "Voleur";
            case "4" -> "Paladin";
            default -> "Guerrier";
        };
        
        this.joueur = new Personnage(nom, classe);
        
        System.out.println("\n" + Affichage.VERT + "Personnage créé avec succès !" + Affichage.RESET);
        System.out.println("Nom: " + joueur.getNom());
        System.out.println("Classe: " + joueur.getClasse());
    }
    
    private void donnerEquipementDepart() {
        switch(joueur.getClasse().toLowerCase()) {
            case "guerrier":
                joueur.equiperArme(Arme.creerEpeeCourte());
                joueur.equiperArmure(Armure.creerArmureFer());
                break;
            case "mage":
                joueur.equiperArme(Arme.creerBatonMagique());
                joueur.equiperArmure(Armure.creerRobeMage());
                break;
            case "voleur":
                joueur.equiperArme(Arme.creerDague());
                joueur.equiperArmure(Armure.creerArmureCuir());
                break;
            case "paladin":
                joueur.equiperArme(Arme.creerEpeeCourte());
                joueur.equiperArmure(Armure.creerArmureFer());
                break;
        }
        
        // Quelques potions de départ
        joueur.ajouterItem(Item.creerPotionSoin());
        joueur.ajouterItem(Item.creerPotionSoin());
        joueur.ajouterItem(Item.creerPotionMana());
    }
    
    private void afficherMenuPrincipal() {
        Affichage.separateur();
        System.out.println("📍 Vous êtes à: " + Affichage.CYAN + zoneActuelle.getNom() + Affichage.RESET);
        Affichage.afficherMenuPrincipal();
        System.out.print("\nVotre choix: ");
        
        String choix = scanner.nextLine();
        
        switch(choix) {
            case "1":
                explorer();
                break;
            case "2":
                joueur.afficherStats();
                Affichage.pause();
                scanner.nextLine();
                break;
            case "3":
                afficherInventaire();
                break;
            case "4":
                seReposer();
                break;
            case "5":
                Affichage.afficherAide();
                Affichage.pause();
                scanner.nextLine();
                break;
            case "0":
                System.out.println("\nÊtes-vous sûr de vouloir quitter ? (o/n)");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("o")) {
                    jeuEnCours = false;
                }
                break;
            default:
                System.out.println("Choix invalide.");
        }
    }
    
    private void explorer() {
        zoneActuelle.afficher();
        
        // Vérifier les événements de la zone
        if (zoneActuelle.contientMarchand()) {
            System.out.println("\n🏪 Vous voyez un marchand ici.");
            System.out.println("Voulez-vous lui parler ? (o/n)");
            if (scanner.nextLine().equalsIgnoreCase("o")) {
                visiterMarchand();
                return;
            }
        }
        
        if (zoneActuelle.contientTresor() && Math.random() < 0.3) {
            trouverTresor();
            return;
        }
        
        if (zoneActuelle.contientEnnemi() && Math.random() < 0.6) {
            Ennemi ennemi = mondeManager.genererEnnemi(zoneActuelle);
            if (ennemi != null) {
                boolean victoire = combatController.commencerCombat(joueur, ennemi);
                if (!victoire && !joueur.estVivant()) {
                    jeuEnCours = false;
                }
                return;
            }
        }
        
        // Déplacement
        if (!zoneActuelle.getZonesConnectees().isEmpty()) {
            System.out.println("\nOù voulez-vous aller ?");
            for (int i = 0; i < zoneActuelle.getZonesConnectees().size(); i++) {
                System.out.println((i + 1) + ". " + zoneActuelle.getZonesConnectees().get(i));
            }
            System.out.println("0. Rester ici");
            
            System.out.print("\nVotre choix: ");
            try {
                int choix = Integer.parseInt(scanner.nextLine());
                if (choix > 0 && choix <= zoneActuelle.getZonesConnectees().size()) {
                    String nouvelleZone = zoneActuelle.getZonesConnectees().get(choix - 1);
                    zoneActuelle = mondeManager.getZone(nouvelleZone);
                    System.out.println("\nVous voyagez vers " + nouvelleZone + "...");
                    
                    // Chance de rencontrer un ennemi en voyageant
                    if (Math.random() < 0.4) {
                        System.out.println("\nUne créature vous attaque en chemin !");
                        Ennemi ennemi = Ennemi.creerLoup();
                        combatController.commencerCombat(joueur, ennemi);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Choix invalide.");
            }
        }
    }
    
    private void visiterMarchand() {
        System.out.println("\n" + Affichage.JAUNE + "╔═══════════════════════════════════╗");
        System.out.println("║    🏪 MARCHAND DU VILLAGE         ║");
        System.out.println("╚═══════════════════════════════════╝" + Affichage.RESET);
        System.out.println("\nMarchand: \"Bienvenue, aventurier ! Que puis-je faire pour vous ?\"");
        System.out.println("\nVotre or: " + joueur.getOr() + " pièces");
        
        System.out.println("\n--- Objets disponibles ---");
        System.out.println("1. Potion de soin (50 PV) - 20 or");
        System.out.println("2. Grande potion (100 PV) - 50 or");
        System.out.println("3. Potion de mana (30 Mana) - 25 or");
        System.out.println("4. Épée longue (+20 dégâts) - 80 or");
        System.out.println("5. Armure en acier (+20 défense) - 180 or");
        System.out.println("0. Partir");
        
        System.out.print("\nAcheter quoi ? ");
        String choix = scanner.nextLine();
        
        switch(choix) {
            case "1":
                if (joueur.getOr() >= 20) {
                    joueur.setOr(joueur.getOr() - 20);
                    joueur.ajouterItem(Item.creerPotionSoin());
                    System.out.println("Acheté: Potion de soin !");
                } else {
                    System.out.println("Pas assez d'or !");
                }
                break;
            case "2":
                if (joueur.getOr() >= 50) {
                    joueur.setOr(joueur.getOr() - 50);
                    joueur.ajouterItem(Item.creerPotionGrande());
                    System.out.println("Acheté: Grande potion !");
                } else {
                    System.out.println("Pas assez d'or !");
                }
                break;
            case "3":
                if (joueur.getOr() >= 25) {
                    joueur.setOr(joueur.getOr() - 25);
                    joueur.ajouterItem(Item.creerPotionMana());
                    System.out.println("Acheté: Potion de mana !");
                } else {
                    System.out.println("Pas assez d'or !");
                }
                break;
            case "4":
                if (joueur.getOr() >= 80) {
                    joueur.setOr(joueur.getOr() - 80);
                    joueur.equiperArme(Arme.creerEpeeLongue());
                    System.out.println("Acheté et équipé: Épée longue !");
                } else {
                    System.out.println("Pas assez d'or !");
                }
                break;
            case "5":
                if (joueur.getOr() >= 180) {
                    joueur.setOr(joueur.getOr() - 180);
                    joueur.equiperArmure(Armure.creerArmureAcier());
                    System.out.println("Acheté et équipé: Armure en acier !");
                } else {
                    System.out.println("Pas assez d'or !");
                }
                break;
        }
    }
    
    private void trouverTresor() {
        System.out.println("\n" + Affichage.JAUNE + "✨ Vous trouvez un coffre au trésor ! ✨" + Affichage.RESET);
        
        double rand = Math.random();
        
        if (zoneActuelle.getNom().equals("Ruines Antiques") && rand < 0.1) {
            System.out.println("\n" + Affichage.MAGENTA + "═══════════════════════════════════════");
            System.out.println("  ⚔️  VOUS AVEZ TROUVÉ EXCALIBUR ! ⚔️");
            System.out.println("═══════════════════════════════════════" + Affichage.RESET);
            joueur.equiperArme(Arme.creerExcalibur());
        } else if (rand < 0.4) {
            int orTrouve = 30 + (int)(Math.random() * 70);
            joueur.setOr(joueur.getOr() + orTrouve);
            System.out.println("Vous trouvez " + orTrouve + " pièces d'or !");
        } else {
            joueur.ajouterItem(Item.creerPotionGrande());
            System.out.println("Vous trouvez une Grande Potion !");
        }
    }
    
    private void afficherInventaire() {
        System.out.println("\n" + Affichage.CYAN + "═══ INVENTAIRE ═══" + Affichage.RESET);
        
        if (joueur.getInventaire().isEmpty()) {
            System.out.println("Votre inventaire est vide.");
        } else {
            for (int i = 0; i < joueur.getInventaire().size(); i++) {
                System.out.println((i + 1) + ". " + joueur.getInventaire().get(i));
            }
            
            System.out.println("\nUtiliser un objet ? (numéro ou 0 pour annuler)");
            try {
                int choix = Integer.parseInt(scanner.nextLine());
                if (choix > 0 && choix <= joueur.getInventaire().size()) {
                    joueur.getInventaire().get(choix - 1).utiliser(joueur);
                }
            } catch (NumberFormatException e) {}
        }
        
        Affichage.pause();
        scanner.nextLine();
    }
    
    private void seReposer() {
        System.out.println("\n💤 Vous vous reposez un moment...");
        joueur.soigner(joueur.getPvMax());
        joueur.restaurerMana(joueur.getManaMax());
        System.out.println(Affichage.VERT + "PV et Mana complètement restaurés !" + Affichage.RESET);
        
        Affichage.pause();
        scanner.nextLine();
    }
}
