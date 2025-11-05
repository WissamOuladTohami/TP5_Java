package bibliotheque.test;

import java.util.Scanner;
import bibliotheque.entities.*;

public class TestBibliotheque {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Capacité de la bibliothèque : ");
		int n = sc.nextInt();
		sc.nextLine();

		Bibliotheque biblio = new Bibliotheque(n);

		biblio.ajouter(new Livre("Les Misérables", "Victor Hugo", 500));
		biblio.ajouter(new Revue("Science & Vie", 120, 2024));

		int choix;
		do {
			System.out.println("\n--- MENU ---");
			System.out.println("1. Afficher tous les documents");
			System.out.println("2. Ajouter un document");
			System.out.println("3. Supprimer un document");
			System.out.println("4. Rechercher un document par numéro");
			System.out.println("5. Afficher la liste des auteurs");
			System.out.println("0. Quitter");
			System.out.print("Choix : ");
			choix = sc.nextInt();
			sc.nextLine();

			switch (choix) {
			case 1:
				biblio.afficherDocuments();
				break;
			case 2:
				System.out.print("Type (1=Livre, 2=Revue) : ");
				int type = sc.nextInt();
				sc.nextLine();
				if (type == 1) {
					System.out.print("Titre : ");
					String titre = sc.nextLine();
					System.out.print("Auteur : ");
					String auteur = sc.nextLine();
					System.out.print("Nb pages : ");
					int pages = sc.nextInt();
					sc.nextLine();
					biblio.ajouter(new Livre(titre, auteur, pages));
				} else {
					System.out.print("Titre : ");
					String titre = sc.nextLine();
					System.out.print("Numéro : ");
					int num = sc.nextInt();
					System.out.print("Année : ");
					int annee = sc.nextInt();
					sc.nextLine();
					biblio.ajouter(new Revue(titre, num, annee));
				}
				break;
			case 3:
				System.out.print("Numéro d’enregistrement à supprimer : ");
				int numSup = sc.nextInt();
				sc.nextLine();
				Document d = biblio.document(numSup);
				if (d != null && biblio.supprimer(d))
					System.out.println("Supprimé avec succès.");
				else
					System.out.println("Document introuvable.");
				break;
			case 4:
				System.out.print("Numéro d’enregistrement : ");
				int num = sc.nextInt();
				sc.nextLine();
				Document doc = biblio.document(num);
				if (doc != null)
					System.out.println(doc);
				else
					System.out.println("Aucun document trouvé.");
				break;
			case 5:
				biblio.afficherAuteurs();
				break;
			case 0:
				System.out.println("Au revoir !");
				break;
			default:
				System.out.println("Choix invalide !");
			}
		} while (choix != 0);
		sc.close();
	}

}
