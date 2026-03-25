package model;

import java.sql.*;
import java.util.ArrayList;

import model.LIVRE;
import model.ADHERENT;
import model.AUTEUR;

public class model {
	private Connection con;
	private ArrayList<LIVRE> ListLivre;
	private ArrayList<AUTEUR> ListAuteur;
	private ArrayList<ADHERENT> ListAdherent;

	private Connection conn;

	public model() throws ClassNotFoundException, SQLException {
		String BDD = "ap.2";
		String url = "jdbc:mysql://localhost:3306/" + BDD;
		String user = "root";
		String passwd = "";

		Class.forName("com.mysql.cj.jdbc.Driver");
		conn = DriverManager.getConnection(url, user, passwd);

	}

	public void getAll() throws SQLException, ClassNotFoundException {
		ListAdherent = new ArrayList<ADHERENT>();
		ListAuteur = new ArrayList<AUTEUR>();
		ListLivre = new ArrayList<LIVRE>();


		System.out.println("Connexion à la BDD réussie !");

		Statement stmt = conn.createStatement();

		ResultSet auteurToList;
		auteurToList = stmt.executeQuery("SELECT * FROM AUTEUR");

		while (auteurToList.next()) {
			String num = auteurToList.getString("num");
			String nom = auteurToList.getString("nom");
			String prenom = auteurToList.getString("prenom");
			String date_naissance = auteurToList.getString("date_naissance");
			String description = auteurToList.getString("description");
			AUTEUR auteur = new AUTEUR(num, nom, prenom, date_naissance, description);
			ListAuteur.add(auteur);
		}

		ResultSet adherentToList;
		adherentToList = stmt.executeQuery("SELECT * FROM ADHERENT");

		while (adherentToList.next()) {
			String num = adherentToList.getString("num");
			String nom = adherentToList.getString("nom");
			String prenom = adherentToList.getString("prenom");
			String email = adherentToList.getString("email");

			ADHERENT adherent = new ADHERENT(num, nom, prenom, email, new ArrayList<LIVRE>());
			ListAdherent.add(adherent);
		}

		ResultSet livresToList;
		livresToList = stmt.executeQuery("SELECT * FROM LIVRE");

		while (livresToList.next()) {
			String ISBN = livresToList.getString("ISBN");
			String titre = livresToList.getString("titre");
			float prix = livresToList.getFloat("prix");
			String numAdherent = livresToList.getString("adherent");
			String numAuteur = livresToList.getString("auteur");

			LIVRE livre = new LIVRE(ISBN, titre, prix, null, null);

			if (numAuteur != null) {
				livre.setAuteur(findAuteur(numAuteur));
			}

			if (numAdherent != null) {
				ADHERENT emprunteur = findAdherent(numAdherent);
				livre.setEmprunteur(emprunteur);
				if (emprunteur != null) {
					emprunteur.getListLivre().add(livre);
				}
			}

			ListLivre.add(livre);
		}
	}

	// -----------------------------------------------------------------------------

	public ADHERENT findAdherent(String num) {
		for (ADHERENT a : ListAdherent) {
			if (num.equals(a.getNum())) {
				return a;
			}
		}
		return null;
	}

	public AUTEUR findAuteur(String num) {
		for (AUTEUR a : ListAuteur) {
			if (num.equals(a.getNum())) {
				return a;
			}
		}
		return null;
	}

	public LIVRE findLivre(String ISBN) {
		for (LIVRE l : ListLivre) {
			
			if (ISBN.equals(l.getISBN())) {
				return l;
			}
		}
		return null;
	}


	public ADHERENT updateAdherent(String nom) {
		for (ADHERENT a : ListAdherent) {
			if (nom.equals(a.getNom())) {
				return a;
			}
		}
		return null;	
	}
	// -------------------------------------------

	public ArrayList<LIVRE> getListLivre() {
		return ListLivre;
	}

	public ArrayList<AUTEUR> getListAuteur() {
		return ListAuteur;
	}

	public ArrayList<ADHERENT> getListAdherent() {
		return ListAdherent;
	}

	public Connection getCon() {
		return con;
	}

	public void afficherLivres() {
		System.out.println("\n==================== LISTE DES LIVRES ====================");
		for (LIVRE l : ListLivre) {
			System.out.println("----------------------------------------------------------");
			System.out.println("ISBN        : " + l.getISBN());
			System.out.println("Titre       : " + l.getTitre());
			System.out.println("Prix        : " + l.getPrix() + " €");
			if (l.getAuteur() != null) {
				System.out.println("Auteur      : " + l.getAuteur().getPrenom() + " " + l.getAuteur().getNom());
			}
			if (l.getEmprunteur() != null) {
				System.out.println("Emprunteur  : " + l.getEmprunteur().getPrenom() + " " + l.getEmprunteur().getNom());
			}

			else {
				System.out.println("Emprunteur : Aucun (livre disponible)");
			}
		}
		System.out.println("==========================================================\n");
	}

	public void afficherAuteurs() {
		System.out.println("\n==================== LISTE DES AUTEURS ====================");
		for (AUTEUR a : ListAuteur) {
			System.out.println("----------------------------------------------------------");
			System.out.println("Numéro       : " + a.getNum());
			System.out.println("Nom          : " + a.getNom());
			System.out.println("Prénom       : " + a.getPrenom());
			System.out.println("Date de nais. : " + a.getDate_naissance());
			System.out.println("Description  : " + a.getDescription());
		}
		System.out.println("==========================================================\n");
	}

	public void afficherAdherents() {
		System.out.println("\n=================== LISTE DES ADHERENTS ===================");
		for (ADHERENT a : ListAdherent) {
			System.out.println("----------------------------------------------------------");
			System.out.println("Numéro  : " + a.getNum());
			System.out.println("Nom     : " + a.getNom());
			System.out.println("Prénom  : " + a.getPrenom());
			System.out.println("Email   : " + a.getEmail());
		}
		System.out.println("==========================================================\n");
	}

	public void updateEmail(String numAdherent, String emailAdherent) throws SQLException{
		PreparedStatement pstmt;
		String requete = "UPDATE adherent SET email = ? WHERE num = ?";

		pstmt = conn.prepareStatement (requete);
		pstmt.setString(2, numAdherent);
		pstmt.setString(1, emailAdherent);
		pstmt.executeUpdate();
	}
	
	// Rendre un livre (supprimer l'emprunteur)
	public void updateEmprunteur(String ISBN) throws SQLException{
		PreparedStatement pstmt;
		String requete = "UPDATE LIVRE SET adherent=null WHERE ISBN = ?";

		pstmt = conn.prepareStatement (requete);
		pstmt.setString(1, ISBN);
		pstmt.executeUpdate();
	}
	
	// Emprunter un livre (affecter un adhérent à un livre)
	public void emprunterLivre(String ISBN, String numAdherent) throws SQLException {
		PreparedStatement pstmt;
		String requete = "UPDATE LIVRE SET adherent = ? WHERE ISBN = ?";

		pstmt = conn.prepareStatement(requete);
		pstmt.setString(1, numAdherent);
		pstmt.setString(2, ISBN);
		pstmt.executeUpdate();
	}
	
}
