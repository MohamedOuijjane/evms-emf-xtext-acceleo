package com.evms.application.ui;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import com.evms.application.dao.EventDAO;
import com.evms.application.dao.InscriptionDAO;
import com.evms.application.dao.PersonDAO;
import com.evms.application.service.Validator;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Inscription;
import eclipse.emf.eventsManagementSystem.Participant;

public class InscriptionPanel extends CrudPanel<Inscription> {

	private final InscriptionDAO dao;
	private final EventDAO events;
	private final PersonDAO<Participant> participants;
	private final JComboBox<Choice> event = new JComboBox<>();
	private final JComboBox<Choice> participant = new JComboBox<>();
	private final JTextField date = new JTextField();
	private final JComboBox<String> status = new JComboBox<>(Validator.STATUSES);

	public InscriptionPanel(InscriptionDAO dao, EventDAO events, PersonDAO<Participant> participants) {
		super("Gestion des inscriptions", "ID", "Événement", "Participant", "Date", "Statut");
		this.dao = dao;
		this.events = events;
		this.participants = participants;
		addField("Événement", event);
		addField("Participant", participant);
		addField("Date (yyyy-MM-dd)", date);
		addField("Statut", status);
	}

	@Override
	protected void reloadChoices() throws SQLException {
		event.removeAllItems();
		for (Event e : events.findAll()) {
			event.addItem(new Choice(e.getId(), e.getTitle()));
		}
		participant.removeAllItems();
		for (Participant p : participants.findAll()) {
			participant.addItem(new Choice(p.getId(), p.getFName() + " " + p.getLName()));
		}
	}

	/* To list the inscriptions of one event, type its title in the search field. */
	@Override
	protected List<Inscription> load() throws SQLException {
		return dao.findAll();
	}

	@Override
	protected Object[] toRow(Inscription i) {
		Participant p = i.getParticipant();
		return new Object[] { i.getId(), ((Event) i.eContainer()).getTitle(), p.getFName() + " " + p.getLName(),
				Dates.format(i.getDate()), i.getStatus() };
	}

	@Override
	protected int idOf(Inscription i) {
		return i.getId();
	}

	@Override
	protected void fillForm(Inscription i) {
		Choice.select(event, ((Event) i.eContainer()).getId());
		Choice.select(participant, i.getParticipant().getId());
		date.setText(Dates.format(i.getDate()));
		status.setSelectedItem(i.getStatus());
	}

	@Override
	protected void clearForm() {
		event.setSelectedIndex(-1);
		participant.setSelectedIndex(-1);
		date.setText(Dates.format(new Date()));
		status.setSelectedIndex(0);
	}

	@Override
	protected Inscription readForm(int id) throws SQLException {
		int eventId = Choice.selectedId(event, "un événement");
		int participantId = Choice.selectedId(participant, "un participant");
		Inscription inscription = EventsManagementSystemFactory.eINSTANCE.createInscription();
		inscription.setId(id);
		inscription.setDate(Dates.parse(date.getText()));
		inscription.setStatus((String) status.getSelectedItem());
		inscription.setParticipant(participants.findAll().stream().filter(p -> p.getId() == participantId)
				.findFirst().orElseThrow(() -> new IllegalArgumentException("Participant introuvable.")));
		Event selected = events.findAll().stream().filter(e -> e.getId() == eventId).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Événement introuvable."));
		selected.getInscriptions().add(inscription);
		int capacity = selected.getPlace() == null ? 0 : selected.getPlace().getCapacity();
		Validator.check(inscription, capacity, dao);
		return inscription;
	}

	@Override
	protected void insert(Inscription i) throws SQLException {
		dao.insert(i);
	}

	@Override
	protected void update(Inscription i) throws SQLException {
		dao.update(i);
	}

	@Override
	protected void delete(int id) throws SQLException {
		dao.delete(id);
	}
}
