import java.util.HashMap;
import java.util.Map;

public class SocieteHashMap implements InterfaceSociete {
    private HashMap<Employe, Departement> employeDepartementMap;

    public SocieteHashMap() {
        this.employeDepartementMap = new HashMap<>();
    }

    @Override
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (e != null && d != null) {
            employeDepartementMap.put(e, d);
            System.out.println("Ajout de l'employé au département effectué.");
        } else {
            System.out.println("Erreur : employé ou département manquant (null).");
        }
    }

    @Override
    public void supprimerEmploye(Employe e) {
        if (employeDepartementMap.remove(e) != null) {
            System.out.println("Suppression de l'employé réussie.");
        } else {
            System.out.println("Aucun employé correspondant trouvé.");
        }
    }

    @Override
    public void afficherLesEmployesLeursDepartements() {
        if (employeDepartementMap.isEmpty()) {
            System.out.println("La société ne contient aucun employé.");
            return;
        }
        System.out.println("Employés et leurs départements :");
        for (Map.Entry<Employe, Departement> entry : employeDepartementMap.entrySet()) {
            System.out.println("- " + entry.getKey() + " | Département : " + entry.getValue());
        }
    }

    @Override
    public void afficherLesEmployes() {
        if (employeDepartementMap.isEmpty()) {
            System.out.println("La société ne contient aucun employé.");
            return;
        }
        System.out.println("Liste des employés :");
        for (Employe employe : employeDepartementMap.keySet()) {
            System.out.println("- " + employe);
        }
    }

    @Override
    public void afficherLesDepartements() {
        if (employeDepartementMap.isEmpty()) {
            System.out.println("La société ne contient aucun département.");
            return;
        }
        System.out.println("Liste des départements :");
        for (Departement departement : employeDepartementMap.values()) {
            System.out.println("- " + departement);
        }
    }

    @Override
    public void afficherDepartement(Employe e) {
        Departement departement = employeDepartementMap.get(e);
        if (departement != null) {
            System.out.println("Le département de l'employé " + e.getNom() + " " + e.getPrenom() + " : " + departement);
        } else {
            System.out.println("Employé introuvable ou sans département assigné.");
        }
    }

    @Override
    public boolean rechercherEmploye(Employe e) {
        return employeDepartementMap.containsKey(e);
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return employeDepartementMap.containsValue(d);
    }
}

