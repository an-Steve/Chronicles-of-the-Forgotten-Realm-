package services;

import models.*;
import java.util.HashMap;
import java.util.Map;

public class MondeManager {
    private Map<String, Zone> zones;
    
    public MondeManager() {
        this.zones = new HashMap<>();
        initialiserMonde();
    }
    
    private void initialiserMonde() {
        // Création des zones
        Zone village = new Zone("Village de Lumière", 
            "Un paisible village où tout a commencé. Des maisons en pierre bordent la place centrale.\n" +
            "Des villageois vaquent à leurs occupations quotidiennes.");
        village.setContientMarchand(true);
        
        Zone foret = new Zone("Forêt Sombre", 
            "Une forêt dense et mystérieuse. Les arbres anciens bloquent la lumière du soleil.\n" +
            "Des bruits étranges résonnent entre les arbres. Des créatures dangereuses rôdent ici.");
        foret.setContientEnnemi(true);
        
        Zone montagne = new Zone("Montagnes Glacées", 
            "Des pics enneigés s'élèvent vers le ciel. Le vent froid vous transperce.\n" +
            "Les chemins sont périlleux et les monstres particulièrement redoutables.");
        montagne.setContientEnnemi(true);
        
        Zone caverne = new Zone("Caverne Abandonnée", 
            "Une caverne sombre et humide. Des stalactites pendent du plafond.\n" +
            "On raconte qu'un trésor y serait caché, mais aussi de terribles dangers.");
        caverne.setContientTresor(true);
        caverne.setContientEnnemi(true);
        
        Zone donjon = new Zone("Donjon du Nécromancien", 
            "Un donjon sinistre rempli de magie noire. L'air est lourd et oppressant.\n" +
            "Le Nécromancien règne ici en maître. Seuls les plus courageux osent y pénétrer.");
        donjon.setEstDonjon(true);
        donjon.setContientEnnemi(true);
        
        Zone chateau = new Zone("Château du Dragon", 
            "Un château en ruines au sommet de la montagne. Un dragon ancien y réside.\n" +
            "C'est le défi ultime pour tout aventurier. Êtes-vous prêt ?");
        chateau.setEstDonjon(true);
        chateau.setContientEnnemi(true);
        
        Zone ruines = new Zone("Ruines Antiques", 
            "D'anciennes ruines d'une civilisation oubliée. Des inscriptions mystérieuses couvrent les murs.\n" +
            "On dit qu'Excalibur reposerait quelque part ici...");
        ruines.setContientTresor(true);
        
        // Connexions entre zones
        village.ajouterConnexion("Forêt Sombre");
        village.ajouterConnexion("Ruines Antiques");
        
        foret.ajouterConnexion("Village de Lumière");
        foret.ajouterConnexion("Montagnes Glacées");
        foret.ajouterConnexion("Caverne Abandonnée");
        
        montagne.ajouterConnexion("Forêt Sombre");
        montagne.ajouterConnexion("Château du Dragon");
        
        caverne.ajouterConnexion("Forêt Sombre");
        caverne.ajouterConnexion("Donjon du Nécromancien");
        
        donjon.ajouterConnexion("Caverne Abandonnée");
        
        chateau.ajouterConnexion("Montagnes Glacées");
        
        ruines.ajouterConnexion("Village de Lumière");
        
        // Ajout des zones à la map
        zones.put("Village de Lumière", village);
        zones.put("Forêt Sombre", foret);
        zones.put("Montagnes Glacées", montagne);
        zones.put("Caverne Abandonnée", caverne);
        zones.put("Donjon du Nécromancien", donjon);
        zones.put("Château du Dragon", chateau);
        zones.put("Ruines Antiques", ruines);
    }
    
    public Zone getZone(String nom) {
        return zones.get(nom);
    }
    
    public Ennemi genererEnnemi(Zone zone) {
        if (!zone.contientEnnemi()) {
            return null;
        }
        
        // Boss spécifiques selon la zone
        if (zone.getNom().equals("Donjon du Nécromancien")) {
            return Ennemi.creerNecromancien();
        }
        
        if (zone.getNom().equals("Château du Dragon")) {
            return Ennemi.creerDragon();
        }
        
        // Ennemis normaux selon la zone
        String nomZone = zone.getNom();
        double rand = Math.random();
        
        if (nomZone.equals("Forêt Sombre")) {
            if (rand < 0.5) return Ennemi.creerGobelin();
            else return Ennemi.creerLoup();
        } else if (nomZone.equals("Montagnes Glacées")) {
            if (rand < 0.4) return Ennemi.creerOrc();
            else return Ennemi.creerTroll();
        } else if (nomZone.equals("Caverne Abandonnée")) {
            if (rand < 0.6) return Ennemi.creerSquelette();
            else return Ennemi.creerOrc();
        }
        
        return Ennemi.creerGobelin();
    }
}
