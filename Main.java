import java.util.Map;

public class Main {
    public static void main(String[] args) {

        SocieteHashMap societeHashMap = new SocieteHashMap();

        Departement dept1 = new Departement("1", "Recherche & Développement");
        Departement dept2 = new Departement("2", "Administration");
        Departement dept3 = new Departement("3", "Contrôle de gestion");

        Employe emp1 = new Employe("12345678", "m1", "Khelifi", "Youssef");
        Employe emp2 = new Employe("87654321", "m2", "Sahnoun", "Sana");
        Employe emp3 = new Employe("11223344", "m3", "Benzina", "Omar");

        societeHashMap.ajouterEmployeDepartement(emp1, dept1);
        societeHashMap.ajouterEmployeDepartement(emp2, dept2);
        societeHashMap.ajouterEmployeDepartement(emp3, dept3);

        System.out.println();
        societeHashMap.afficherLesEmployesLeursDepartements();

        System.out.println();
        societeHashMap.afficherLesEmployes();

        // --- Exemple d'utilisation de SocieteTreeMap (trié par nom) ---
        SocieteTreeMap societeTreeMap = new SocieteTreeMap();

        // On ajoute les mêmes employés mais dans un ordre différent
        societeTreeMap.ajouterEmployeDepartement(emp2, dept2);
        societeTreeMap.ajouterEmployeDepartement(emp1, dept1);
        societeTreeMap.ajouterEmployeDepartement(emp3, dept3);

        System.out.println();
        System.out.println("Affichage TreeMap (trié par nom) :");
        for (Map.Entry<Employe, Departement> entry : societeTreeMap.getEmployeDepartementMap().entrySet()) {
            System.out.println("- " + entry.getKey() + " | Département : " + entry.getValue());
        }

        System.out.println();
        societeHashMap.afficherLesDepartements();

        System.out.println("recherche employé emp1: " + societeHashMap.rechercherEmploye(emp1));
        System.out.println("recherche département dept1: " + societeHashMap.rechercherDepartement(dept1));

        System.out.println();
        societeHashMap.afficherDepartement(emp1);

        System.out.println();
        societeHashMap.supprimerEmploye(emp2);
        System.out.println();
        societeHashMap.afficherLesEmployes();
    }
}