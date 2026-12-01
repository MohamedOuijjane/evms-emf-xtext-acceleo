package com.evms.application;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.evms.application.dao.Database;
import com.evms.application.ui.MainFrame;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(Main::start);
	}

	private static void start() {
		try {
			UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		} catch (Exception e) {
			// the default look and feel is kept
		}
		String password = System.getenv("EVMS_DB_PASSWORD");
		if (password == null) {
			JPasswordField field = new JPasswordField(20);
			int answer = JOptionPane.showConfirmDialog(null, field,
					"Mot de passe PostgreSQL", JOptionPane.OK_CANCEL_OPTION);
			if (answer != JOptionPane.OK_OPTION) {
				return;
			}
			password = new String(field.getPassword());
		}
		Database database = new Database("jdbc:postgresql://localhost:5432/evms", "postgres", password);
		try {
			database.open().close();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Connexion impossible :\n" + e.getMessage(),
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}
		new MainFrame(database).setVisible(true);
	}
}
