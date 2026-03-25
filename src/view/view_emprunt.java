package view;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.mainMVC;
import model.ADHERENT;
import model.LIVRE;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class view_emprunt {

	private JFrame frame;
	private JTextField textField_ISBN;
	private JTextField textField_numAdherent;

	public view_emprunt() throws ClassNotFoundException, SQLException {
		mainMVC.getM().getAll();
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Emprunt de livre");
		frame.setBounds(100, 100, 500, 350);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblISBN = new JLabel("ISBN du livre :");
		lblISBN.setBounds(50, 40, 120, 14);
		frame.getContentPane().add(lblISBN);

		textField_ISBN = new JTextField();
		textField_ISBN.setBounds(180, 37, 150, 20);
		frame.getContentPane().add(textField_ISBN);
		textField_ISBN.setColumns(10);

		JLabel lblNumAdherent = new JLabel("N° carte adhérent :");
		lblNumAdherent.setBounds(50, 80, 130, 14);
		frame.getContentPane().add(lblNumAdherent);

		textField_numAdherent = new JTextField();
		textField_numAdherent.setBounds(180, 77, 150, 20);
		frame.getContentPane().add(textField_numAdherent);
		textField_numAdherent.setColumns(10);

		JLabel lblResultat = new JLabel("");
		lblResultat.setBounds(50, 170, 400, 40);
		frame.getContentPane().add(lblResultat);

		JLabel lblInfoLivre = new JLabel("");
		lblInfoLivre.setBounds(50, 210, 400, 20);
		frame.getContentPane().add(lblInfoLivre);

		JLabel lblInfoAdherent = new JLabel("");
		lblInfoAdherent.setBounds(50, 235, 400, 20);
		frame.getContentPane().add(lblInfoAdherent);

		JButton btnEmprunter = new JButton("Emprunter");
		btnEmprunter.setBounds(180, 120, 150, 30);
		frame.getContentPane().add(btnEmprunter);

		btnEmprunter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ISBN = textField_ISBN.getText().trim();
				String numAdherent = textField_numAdherent.getText().trim();
				lblInfoLivre.setText("");
				lblInfoAdherent.setText("");

				if (ISBN.isEmpty() || numAdherent.isEmpty()) {
					lblResultat.setText("Veuillez remplir les deux champs.");
					lblResultat.setForeground(Color.RED);
					return;
				}

				LIVRE livre = mainMVC.getM().findLivre(ISBN);
				if (livre == null) {
					lblResultat.setText("Livre introuvable avec cet ISBN.");
					lblResultat.setForeground(Color.RED);
					return;
				}

				if (livre.getEmprunteur() != null) {
					lblResultat.setText("Ce livre est déjà emprunté par "
							+ livre.getEmprunteur().getPrenom() + " "
							+ livre.getEmprunteur().getNom() + ".");
					lblResultat.setForeground(Color.RED);
					return;
				}

				ADHERENT adherent = mainMVC.getM().findAdherent(numAdherent);
				if (adherent == null) {
					lblResultat.setText("Adhérent introuvable avec ce numéro.");
					lblResultat.setForeground(Color.RED);
					return;
				}

				try {
					mainMVC.getM().emprunterLivre(ISBN, numAdherent);
					livre.setEmprunteur(adherent);
					adherent.getListLivre().add(livre);

					lblResultat.setText("Emprunt effectué avec succès !");
					lblResultat.setForeground(new Color(0, 128, 0));
					lblInfoLivre.setText("Livre : " + livre.getTitre() + " (ISBN: " + livre.getISBN() + ")");
					lblInfoAdherent.setText("Emprunteur : " + adherent.getPrenom() + " " + adherent.getNom());
				} catch (SQLException ex) {
					lblResultat.setText("Erreur lors de l'emprunt.");
					lblResultat.setForeground(Color.RED);
					ex.printStackTrace();
				}
			}
		});
	}
}