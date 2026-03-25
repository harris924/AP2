package view;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JTextField;

import controller.mainMVC;
import model.ADHERENT;
import model.LIVRE;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.List;
import java.awt.Font;

public class view_compte {

	private JFrame frame;
	private JTextField textField_num;
	private JTextField textField_prenom;
	private JTextField textField_nom;
	private JTextField textField_email;

	public view_compte() throws ClassNotFoundException, SQLException {
		mainMVC.getM().getAll();
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Compte adhérent");
		frame.setBounds(100, 100, 550, 450);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		// --- Zone de recherche ---
		JLabel lblVerif = new JLabel("Veuillez entrer votre n° de carte :");
		lblVerif.setBounds(50, 15, 300, 14);
		frame.getContentPane().add(lblVerif);

		JLabel lblNewLabel_compte = new JLabel("N° Carte :");
		lblNewLabel_compte.setBounds(50, 42, 70, 14);
		frame.getContentPane().add(lblNewLabel_compte);

		textField_num = new JTextField();
		textField_num.setBounds(125, 39, 120, 20);
		frame.getContentPane().add(textField_num);
		textField_num.setColumns(10);

		JButton btnNewButton_ok = new JButton("OK");
		btnNewButton_ok.setBounds(260, 38, 60, 22);
		frame.getContentPane().add(btnNewButton_ok);

		// --- Panel informations adhérent ---
		JPanel panel = new JPanel();
		panel.setBounds(30, 75, 480, 320);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		panel.setVisible(false);

		// -- Titre section infos --
		JLabel lblTitreInfo = new JLabel("Informations de l'adhérent");
		lblTitreInfo.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTitreInfo.setBounds(10, 5, 250, 20);
		panel.add(lblTitreInfo);

		JLabel lblPrenom = new JLabel("Prénom :");
		lblPrenom.setBounds(10, 35, 70, 14);
		panel.add(lblPrenom);

		textField_prenom = new JTextField();
		textField_prenom.setEnabled(false);
		textField_prenom.setBounds(85, 32, 150, 20);
		panel.add(textField_prenom);
		textField_prenom.setColumns(10);

		JLabel lblNom = new JLabel("Nom :");
		lblNom.setBounds(10, 62, 70, 14);
		panel.add(lblNom);

		textField_nom = new JTextField();
		textField_nom.setEnabled(false);
		textField_nom.setBounds(85, 59, 150, 20);
		panel.add(textField_nom);
		textField_nom.setColumns(10);

		JLabel lblEmail = new JLabel("E-mail :");
		lblEmail.setBounds(10, 89, 70, 14);
		panel.add(lblEmail);

		textField_email = new JTextField();
		textField_email.setBounds(85, 86, 180, 20);
		panel.add(textField_email);
		textField_email.setColumns(10);

		JButton btnMaj = new JButton("Modifier e-mail");
		btnMaj.setBounds(275, 84, 140, 22);
		panel.add(btnMaj);

		JLabel lblMajResult = new JLabel("");
		lblMajResult.setBounds(275, 108, 180, 14);
		panel.add(lblMajResult);

		// -- Titre section livres empruntés --
		JLabel lblTitreLivres = new JLabel("Livres empruntés");
		lblTitreLivres.setFont(new Font("SansSerif", Font.BOLD, 13));
		lblTitreLivres.setBounds(10, 135, 200, 20);
		panel.add(lblTitreLivres);

		JLabel lblNbLivres = new JLabel("");
		lblNbLivres.setBounds(180, 135, 200, 20);
		panel.add(lblNbLivres);

		List listLivres = new List();
		listLivres.setBounds(10, 160, 460, 100);
		panel.add(listLivres);

		JLabel lblAucunLivre = new JLabel("");
		lblAucunLivre.setBounds(10, 265, 300, 14);
		panel.add(lblAucunLivre);

		// --- Actions ---

		btnMaj.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					mainMVC.getM().updateEmail(textField_num.getText(), textField_email.getText());
					lblMajResult.setText("E-mail modifié !");
					lblMajResult.setForeground(new Color(0, 128, 0));
				} catch (SQLException e1) {
					lblMajResult.setText("Erreur mise à jour");
					lblMajResult.setForeground(Color.RED);
					e1.printStackTrace();
				}
			}
		});

		btnNewButton_ok.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String numadherent = textField_num.getText().trim();
				ADHERENT ad = mainMVC.getM().findAdherent(numadherent);

				// Réinitialiser
				listLivres.removeAll();
				lblMajResult.setText("");
				lblAucunLivre.setText("");

				if (ad != null) {
					// Afficher les infos de l'adhérent
					textField_prenom.setText(ad.getPrenom());
					textField_nom.setText(ad.getNom());
					textField_email.setText(ad.getEmail());
					panel.setVisible(true);
					lblVerif.setText("Adhérent trouvé");
					lblVerif.setForeground(new Color(0, 128, 0));
					textField_num.setEnabled(false);

					// Afficher les livres empruntés
					int nbLivres = ad.getListLivre().size();
					lblNbLivres.setText("(" + nbLivres + " livre" + (nbLivres > 1 ? "s" : "") + ")");

					if (nbLivres == 0) {
						lblAucunLivre.setText("Aucun livre emprunté actuellement.");
						lblAucunLivre.setForeground(Color.GRAY);
					} else {
						for (LIVRE l : ad.getListLivre()) {
							String auteur = (l.getAuteur() != null) 
								? l.getAuteur().getPrenom() + " " + l.getAuteur().getNom() 
								: "Auteur inconnu";
							listLivres.add("ISBN: " + l.getISBN() 
								+ "  |  " + l.getTitre() 
								+ "  |  " + auteur 
								+ "  |  " + l.getPrix() + " €");
						}
					}
				} else {
					lblVerif.setText("Ce n° de carte est introuvable");
					lblVerif.setForeground(Color.RED);
					panel.setVisible(false);
				}
			}
		});
	}
}
