package com.evms.application.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import com.evms.application.dao.Database;
import com.evms.application.dao.EventDAO;
import com.evms.application.dao.InscriptionDAO;
import com.evms.application.dao.PersonDAO;
import com.evms.application.dao.PlaceDAO;

import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Participant;
import eclipse.emf.eventsManagementSystem.Teacher;

public class MainFrame extends JFrame {

	private final CardLayout layout = new CardLayout();
	private final JPanel content = new JPanel(layout);
	private final JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8));

	public MainFrame(Database database) {
		super("EVMS - Système de Gestion d'Événements");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1200, 750);
		setLocationRelativeTo(null);

		EventsManagementSystemFactory factory = EventsManagementSystemFactory.eINSTANCE;
		PersonDAO<Teacher> teachers = new PersonDAO<>(database, "teacher", factory::createTeacher);
		PersonDAO<Participant> participants = new PersonDAO<>(database, "participant", factory::createParticipant);
		PlaceDAO places = new PlaceDAO(database);
		EventDAO events = new EventDAO(database);
		InscriptionDAO inscriptions = new InscriptionDAO(database);

		DashboardPanel dashboard = new DashboardPanel(database);
		addScreen("Tableau de bord", dashboard, dashboard::refresh);
		EventPanel eventPanel = new EventPanel(events, teachers, places);
		addScreen("Événements", eventPanel, eventPanel::refresh);
		PersonPanel<Participant> participantPanel = new PersonPanel<>("Gestion des participants", participants);
		addScreen("Participants", participantPanel, participantPanel::refresh);
		InscriptionPanel inscriptionPanel = new InscriptionPanel(inscriptions, events, participants);
		addScreen("Inscriptions", inscriptionPanel, inscriptionPanel::refresh);
		PersonPanel<Teacher> teacherPanel = new PersonPanel<>("Gestion des enseignants", teachers);
		addScreen("Enseignants", teacherPanel, teacherPanel::refresh);
		PlacePanel placePanel = new PlacePanel(places);
		addScreen("Lieux", placePanel, placePanel::refresh);

		JPanel sidebar = new JPanel(new BorderLayout());
		sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
		sidebar.add(menu, BorderLayout.NORTH);
		add(sidebar, BorderLayout.WEST);
		add(content, BorderLayout.CENTER);
		dashboard.refresh();
	}

	private void addScreen(String name, JPanel screen, Runnable refresh) {
		content.add(screen, name);
		JButton button = new JButton(name);
		button.addActionListener(e -> {
			layout.show(content, name);
			refresh.run();
		});
		menu.add(button);
	}
}
