package utils;

public class Affichage {
    // Codes couleur ANSI
    public static final String RESET = "\u001B[0m";
    public static final String NOIR = "\u001B[30m";
    public static final String ROUGE = "\u001B[31m";
    public static final String VERT = "\u001B[32m";
    public static final String JAUNE = "\u001B[33m";
    public static final String BLEU = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLANC = "\u001B[37m";
    
    public static void afficherTitre() {
        System.out.println(CYAN);
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                           ║");
        System.out.println("║     ⚔️  CHRONICLES OF THE FORGOTTEN REALM ⚔️              ║");
        System.out.println("║                                                           ║");
        System.out.println("║            Un RPG Textuel Épique                          ║");
        System.out.println("║                                                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }
    
    public static void afficherBoss() {
        System.out.println(ROUGE);
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                           ║");
        System.out.println("║              ⚠️  BOSS BATTLE  ⚠️                           ║");
        System.out.println("║                                                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }
    
    public static void afficherMenuPrincipal() {
        System.out.println("\n" + JAUNE + "═════ MENU PRINCIPAL ═════" + RESET);
        System.out.println("1. 🗺️  Explorer");
        System.out.println("2. 📊 Voir mes statistiques");
        System.out.println("3. 🎒 Inventaire");
        System.out.println("4. 💤 Se reposer (restaure PV et Mana)");
        System.out.println("5. ❓ Aide");
        System.out.println("0. 🚪 Quitter");
    }
    
    public static void afficherAide() {
        System.out.println("\n" + CYAN + "════════════════ AIDE ════════════════" + RESET);
        System.out.println("\n📖 Comment jouer:");
        System.out.println("• Explorez différentes zones en choisissant votre destination");
        System.out.println("• Combattez des ennemis pour gagner XP et or");
        System.out.println("• Utilisez vos compétences spéciales pendant les combats");
        System.out.println("• Achetez des objets chez les marchands");
        System.out.println("• Montez de niveau pour devenir plus fort");
        System.out.println("\n⚔️  Classes:");
        System.out.println("• Guerrier: Force brute et résistance");
        System.out.println("• Mage: Magie puissante mais fragile");
        System.out.println("• Voleur: Agilité et coups critiques");
        System.out.println("• Paladin: Équilibré avec soins");
        System.out.println("\n💡 Conseils:");
        System.out.println("• Reposez-vous régulièrement pour restaurer vos PV");
        System.out.println("• Gardez toujours des potions dans votre inventaire");
        System.out.println("• Explorez toutes les zones pour trouver des trésors");
        System.out.println("• Affrontez les boss seulement quand vous êtes prêt");
    }
    
    public static void pause() {
        System.out.println("\n" + JAUNE + "[Appuyez sur Entrée pour continuer...]" + RESET);
    }
    
    public static void separateur() {
        System.out.println(CYAN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
    }
}
