package view;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import controller.mainMVC;
import model.LIVRE;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class view_rest {

	private JFrame frame;
	private JTextField textField;

	public view_rest() throws ClassNotFoundException, SQLException {
		mainMVC.getM().getAll();
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("Restitution de livre");
		frame.setBounds(100, 100, 500, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblISBN = new JLabel("ISBN :");
		lblISBN.setBounds(80, 50, 50, 14);
		frame.getContentPane().add(lblISBN);

		textField = new JTextField();
		textField.setBounds(140, 47, 150, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);

		// Label de résultat (remplace les System.out)
		JLabel lblResultat = new JLabel("");
		lblResultat.setBounds(80, 150, 350, 20);
		frame.getContentPane().add(lblResultat);

		// Label info complémentaire
		JLabel lblInfo = new JLabel("");
		lblInfo.setBounds(80, 175, 350, 20);
		frame.getContentPane().add(lblInfo);

		JButton btn = new JButton("Restituer");
		btn.setBounds(140, 95, 150, 30);
		frame.getContentPane().add(btn);

		btn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ISBN = textField.getText().trim();
				lblInfo.setText("");

				if (ISBN.isEmpty()) {
					lblResultat.setText("Veuillez saisir un ISBN.");
					lblResultat.setForeground(Color.RED);
					return;
				}

				LIVRE l = mainMVC.getM().findLivre(ISBN);

				if (l == null) {
					lblResultat.setText("Aucun livre trouvé avec cet ISBN.");
					lblResultat.setForeground(Color.RED);
				} else {
					if (l.getEmprunteur() == null) {
						lblResultat.setText("Ce livre n'est pas emprunté.");
						lblResultat.setForeground(Color.ORANGE);
						lblInfo.setText("Titre : " + l.getTitre());
					} else {
						try {
							String emprunteurNom = l.getEmprunteur().getPrenom() + " " + l.getEmprunteur().getNom();

							// Mettre à jour en BDD
							mainMVC.getM().updateEmprunteur(ISBN);

							// Mettre à jour en mémoire
							l.getEmprunteur().getListLivre().remove(l);
							l.setEmprunteur(null);

							lblResultat.setText("Livre restitué avec succès !");
							lblResultat.setForeground(new Color(0, 128, 0));
							lblInfo.setText("\"" + l.getTitre() + "\" rendu par " + emprunteurNom);

						} catch (SQLException e1) {
							lblResultat.setText("Erreur lors de la restitution.");
							lblResultat.setForeground(Color.RED);
							e1.printStackTrace();
						}
					}
				}
			}
		});
	}
}
