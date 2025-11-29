public class Main {
    public static void main(String[] args) {
        System.out.println("Exécution - SocieteHashMap\n");

        SocieteHashMap societeHashMap = new SocieteHashMap();

        Departement dept1 = new Departement("D001", "Recherche & Développement");
        Departement dept2 = new Departement("D002", "Administration");
        Departement dept3 = new Departement("D003", "Contrôle de gestion");

        Employe emp1 = new Employe("12345678", "MAT001", "Khelifi", "Youssef");
        Employe emp2 = new Employe("87654321", "MAT002", "Sahnoun", "Sana");
        Employe emp3 = new Employe("11223344", "MAT003", "Benzina", "Omar");

        societeHashMap.ajouterEmployeDepartement(emp1, dept1);
        societeHashMap.ajouterEmployeDepartement(emp2, dept2);
        societeHashMap.ajouterEmployeDepartement(emp3, dept1);

        System.out.println();
        societeHashMap.afficherLesEmployesLeursDepartements();

        System.out.println();
        societeHashMap.afficherLesEmployes();

        System.out.println();
        societeHashMap.afficherLesDepartements();

        System.out.println("Résultat recherche employé emp1: " + societeHashMap.rechercherEmploye(emp1));
        System.out.println("Résultat recherche département dept1: " + societeHashMap.rechercherDepartement(dept1));

        System.out.println();
        societeHashMap.afficherDepartement(emp1);

        System.out.println();
        societeHashMap.supprimerEmploye(emp2);
        System.out.println();
        societeHashMap.afficherLesEmployes();


        SocieteTreeMap societeTreeMap = new SocieteTreeMap();

        societeTreeMap.ajouterEmployeDepartement(emp2, dept2);
        societeTreeMap.ajouterEmployeDepartement(emp1, dept1);
        societeTreeMap.ajouterEmployeDepartement(emp3, dept1);

        System.out.println();
        societeTreeMap.afficherLesEmployesLeursDepartements();

        System.out.println();
        societeTreeMap.afficherLesEmployes();
    }
}