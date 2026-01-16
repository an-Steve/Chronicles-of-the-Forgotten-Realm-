package models;

import java.util.ArrayList;
import java.util.List;

public class Zone {
    private String nom;
    private String description;
    private List<String> zonesConnectees;
    private boolean contientEnnemi;
    private boolean contientMarchand;
    private boolean contientTresor;
    private boolean estDonjon;
    
    public Zone(String nom, String description) {
        this.nom = nom;
        this.description = description;
        this.zonesConnectees = new ArrayList<>();
        this.contientEnnemi = false;
        this.contientMarchand = false;
        this.contientTresor = false;
        this.estDonjon = false;
    }
    
    public void ajouterConnexion(String zone) {
        if (!zonesConnectees.contains(zone)) {
            zonesConnectees.add(zone);
        }
    }
    
    public void afficher() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  📍 " + nom);
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println(description);
        
        if (!zonesConnectees.isEmpty()) {
            System.out.println("\n🗺️  Zones accessibles:");
            for (int i = 0; i < zonesConnectees.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + zonesConnectees.get(i));
            }
        }
    }
    
    // Getters et Setters
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public List<String> getZonesConnectees() { return zonesConnectees; }
    public boolean contientEnnemi() { return contientEnnemi; }
    public void setContientEnnemi(boolean contientEnnemi) { this.contientEnnemi = contientEnnemi; }
    public boolean contientMarchand() { return contientMarchand; }
    public void setContientMarchand(boolean contientMarchand) { this.contientMarchand = contientMarchand; }
    public boolean contientTresor() { return contientTresor; }
    public void setContientTresor(boolean contientTresor) { this.contientTresor = contientTresor; }
    public boolean estDonjon() { return estDonjon; }
    public void setEstDonjon(boolean estDonjon) { this.estDonjon = estDonjon; }
}
