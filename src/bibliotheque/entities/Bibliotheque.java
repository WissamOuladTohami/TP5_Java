package bibliotheque.entities;

public class Bibliotheque {

	private Document[] documents;
	private int nbDocs;

	public Bibliotheque(int capacite) {
		documents = new Document[capacite];
		nbDocs = 0;
	}

	public boolean ajouter(Document doc) {
		if (nbDocs < documents.length) {
			documents[nbDocs++] = doc;
			return true;
		}
		return false;
	}

	public boolean supprimer(Document doc) {
		for (int i = 0; i < nbDocs; i++) {
			if (documents[i].equals(doc)) {
				for (int j = i; j < nbDocs - 1; j++) {
					documents[j] = documents[j + 1];
				}
				documents[--nbDocs] = null;
				return true;
			}
		}
		return false;
	}

	public void afficherDocuments() {
		if (nbDocs == 0)
			System.out.println("Aucun document.");
		else
			for (int i = 0; i < nbDocs; i++)
				System.out.println(documents[i]);
	}

	public Document document(int numEnreg) {
		for (int i = 0; i < nbDocs; i++) {
			if (documents[i].getNumEnreg() == numEnreg)
				return documents[i];
		}
		return null;
	}

	public void afficherAuteurs() {
		System.out.println("Auteurs des livres :");
		for (int i = 0; i < nbDocs; i++) {
			if (documents[i] instanceof Livre) {
				System.out.println(((Livre) documents[i]).getAuteur());
			}
		}
	}

}
