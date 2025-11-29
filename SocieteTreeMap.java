import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class SocieteTreeMap implements InterfaceSociete {
    private TreeMap<Employe, Departement> employeDepartementMap;

    public SocieteTreeMap() {
        // TreeMap avec un comparateur pour les Employes (par CIN)
        this.employeDepartementMap = new TreeMap<>(new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                if (e1.getCin() == null && e2.getCin() == null) return 0;
                if (e1.getCin() == null) return -1;
                if (e2.getCin() == null) return 1;
                return e1.getCin().compareTo(e2.getCin());
            }
        });
    }

    @Override
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (e != null && d != null) {
            employeDepartementMap.put(e, d);
            System.out.println("Enregistrement de l'employé dans le département effectué.");
        } else {
            System.out.println("Erreur : employé ou département invalide (null).");
        }
    }

    @Override
    public void supprimerEmploye(Employe e) {
        if (employeDepartementMap.remove(e) != null) {
            System.out.println("Retrait de l'employé effectué.");
        } else {
            System.out.println("Aucun employé trouvé à retirer.");
        }
    }

    @Override
    public void afficherLesEmployesLeursDepartements() {
        if (employeDepartementMap.isEmpty()) {
            System.out.println("La société ne contient aucun employé.");
            return;
        }
        System.out.println("Employés et départements (triés par CIN) :");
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
        System.out.println("Liste des employés (triés par CIN) :");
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
        System.out.println("Liste des départements enregistrés :");
        for (Departement departement : employeDepartementMap.values()) {
            System.out.println("- " + departement);
        }
    }

    @Override
    public void afficherDepartement(Employe e) {
        Departement departement = employeDepartementMap.get(e);
        if (departement != null) {
            System.out.println("Département affecté à l'employé " + e.getNom() + " " + e.getPrenom() + " : " + departement);
        } else {
            System.out.println("Aucun département associé trouvé pour cet employé.");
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

