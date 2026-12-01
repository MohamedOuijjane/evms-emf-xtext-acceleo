package com.evms.application.ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.evms.application.dao.Database;

public class DashboardPanel extends JPanel {

	private final Database database;
	private final Map<String, JLabel> counters = new LinkedHashMap<>();

	public DashboardPanel(Database database) {
		super(new BorderLayout(10, 20));
		this.database = database;
		setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

		JLabel heading = new JLabel("Tableau de bord");
		heading.setFont(heading.getFont().deriveFont(Font.BOLD, 24f));
		JPanel cards = new JPanel(new GridLayout(0, 3, 20, 20));
		addCard(cards, "event", "Événements");
		addCard(cards, "participant", "Participants");
		addCard(cards, "inscription", "Inscriptions");
		addCard(cards, "teacher", "Enseignants");
		addCard(cards, "place", "Lieux");

		JPanel content = new JPanel(new BorderLayout());
		content.add(cards, BorderLayout.NORTH);
		add(heading, BorderLayout.NORTH);
		add(content, BorderLayout.CENTER);
	}

	private void addCard(JPanel cards, String table, String title) {
		JLabel value = new JLabel("0", SwingConstants.CENTER);
		value.setFont(value.getFont().deriveFont(Font.BOLD, 40f));
		JPanel card = new JPanel(new BorderLayout());
		card.setBorder(BorderFactory.createTitledBorder(title));
		card.add(value, BorderLayout.CENTER);
		cards.add(card);
		counters.put(table, value);
	}

	public void refresh() {
		try {
			for (Map.Entry<String, JLabel> entry : counters.entrySet()) {
				entry.getValue().setText(String.valueOf(database.count("SELECT COUNT(*) FROM " + entry.getKey())));
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Erreur SQL : " + e.getMessage());
		}
	}
}
