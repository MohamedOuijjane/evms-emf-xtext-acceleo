package com.evms.application.dao;

import java.sql.SQLException;
import java.util.List;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Inscription;
import eclipse.emf.eventsManagementSystem.Participant;

public class InscriptionDAO {

	private final Database database;

	public InscriptionDAO(Database database) {
		this.database = database;
	}

	/* Each inscription is contained in its Event: use eContainer() to get it. */
	public List<Inscription> findAll() throws SQLException {
		String sql = "SELECT i.id, i.date, i.status, e.id AS event_id, e.title, "
				+ "p.id AS participant_id, p.fname, p.lname, p.email "
				+ "FROM inscription i JOIN event e ON e.id = i.event_id "
				+ "JOIN participant p ON p.id = i.participant_id ORDER BY i.id";
		return database.query(sql, row -> {
			EventsManagementSystemFactory factory = EventsManagementSystemFactory.eINSTANCE;
			Participant participant = factory.createParticipant();
			participant.setId(row.getInt("participant_id"));
			participant.setFName(row.getString("fname"));
			participant.setLName(row.getString("lname"));
			participant.setEmail(row.getString("email"));

			Inscription inscription = factory.createInscription();
			inscription.setId(row.getInt("id"));
			java.sql.Date date = row.getDate("date");
			inscription.setDate(date == null ? null : new java.util.Date(date.getTime()));
			inscription.setStatus(row.getString("status"));
			inscription.setParticipant(participant);

			Event event = factory.createEvent();
			event.setId(row.getInt("event_id"));
			event.setTitle(row.getString("title"));
			event.getInscriptions().add(inscription);
			return inscription;
		});
	}

	public boolean exists(int eventId, int participantId, int ignoredId) throws SQLException {
		return database.count("SELECT COUNT(*) FROM inscription WHERE event_id = ? AND participant_id = ? "
				+ "AND id <> ?", eventId, participantId, ignoredId) > 0;
	}

	public int countActive(int eventId, String cancelled, int ignoredId) throws SQLException {
		return database.count("SELECT COUNT(*) FROM inscription WHERE event_id = ? AND status <> ? AND id <> ?",
				eventId, cancelled, ignoredId);
	}

	public void insert(Inscription i) throws SQLException {
		i.setId(database.nextId("inscription"));
		database.update("INSERT INTO inscription (id, date, status, participant_id, event_id) VALUES (?, ?, ?, ?, ?)",
				i.getId(), i.getDate(), i.getStatus(), i.getParticipant().getId(), ((Event) i.eContainer()).getId());
	}

	public void update(Inscription i) throws SQLException {
		database.update("UPDATE inscription SET date = ?, status = ?, participant_id = ?, event_id = ? WHERE id = ?",
				i.getDate(), i.getStatus(), i.getParticipant().getId(), ((Event) i.eContainer()).getId(), i.getId());
	}

	public void delete(int id) throws SQLException {
		database.update("DELETE FROM inscription WHERE id = ?", id);
	}
}
