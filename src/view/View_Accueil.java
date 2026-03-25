package view;

import java.sql.SQLException;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Font;

public class View_Accueil {

	private JFrame frame;

	public View_Accueil() {
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Bibliothèque - Accueil");
		frame.setBounds(100, 100, 450, 350);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblTitre = new JLabel("Gestion de la Bibliothèque");
		lblTitre.setFont(new Font("SansSerif", Font.BOLD, 16));
		lblTitre.setBounds(110, 15, 250, 25);
		frame.getContentPane().add(lblTitre);

		// --- Bouton Catalogue ---
		JButton btnCatalogue = new JButton("Catalogue");
		btnCatalogue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					View_catalogue vc = new View_catalogue();
				} catch (SQLException | ClassNotFoundException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnCatalogue.setBounds(120, 60, 200, 30);
		frame.getContentPane().add(btnCatalogue);

		// --- Bouton Compte ---
		JLabel lblCompte = new JLabel("Accéder au compte adhérent");
		lblCompte.setBounds(140, 105, 200, 14);
		frame.getContentPane().add(lblCompte);

		JButton btnCompte = new JButton("Mon Compte");
		btnCompte.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					view_compte v1 = new view_compte();
				} catch (ClassNotFoundException | SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnCompte.setBounds(120, 125, 200, 30);
		frame.getContentPane().add(btnCompte);

		// --- Bouton Emprunter ---
				JButton btnEmprunt = new JButton("Emprunter un livre");
				btnEmprunt.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							view_emprunt ve = new view_emprunt();
						} catch (ClassNotFoundException | SQLException e1) {
							e1.printStackTrace();
						}
					}
				});
		btnEmprunt.setBounds(120, 180, 200, 30);
		frame.getContentPane().add(btnEmprunt);

		// --- Bouton Restitution ---
		JButton btnRest = new JButton("Restituer un livre");
		btnRest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					view_rest r1 = new view_rest();
				} catch (ClassNotFoundException | SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		btnRest.setBounds(120, 235, 200, 30);
		frame.getContentPane().add(btnRest);
	}
}
