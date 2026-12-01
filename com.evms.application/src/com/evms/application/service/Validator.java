package com.evms.application.service;

import java.sql.SQLException;

import com.evms.application.dao.InscriptionDAO;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.Inscription;
import eclipse.emf.eventsManagementSystem.Person;
import eclipse.emf.eventsManagementSystem.Place;

/** Business rules (the same rules as in the Xtext validator, plus the registration rules). */
public final class Validator {

	public static final String CANCELLED = "Annulée";
	public static final String[] STATUSES = { "En attente", "Confirmée", CANCELLED };

	private Validator() {
	}

	public static void check(Person p) {
		require(!p.getFName().isBlank(), "Le prénom est obligatoire.");
		require(!p.getLName().isBlank(), "Le nom est obligatoire.");
		require(p.getEmail().matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"), "Adresse email invalide.");
	}

	public static void check(Place p) {
		require(!p.getName().isBlank(), "Le nom du lieu est obligatoire.");
		require(p.getCapacity() > 0, "La capacité doit être supérieure à 0.");
	}

	public static void check(Event e) {
		require(!e.getTitle().isBlank(), "Le titre est obligatoire.");
		require(!e.getEndDate().before(e.getStartDate()), "La date de fin précède la date de début.");
		require(e.getTeacher() != null, "Choisissez un enseignant.");
		require(e.getPlace() != null, "Choisissez un lieu.");
	}

	public static void check(Inscription i, int capacity, InscriptionDAO dao) throws SQLException {
		Event event = (Event) i.eContainer();
		require(!dao.exists(event.getId(), i.getParticipant().getId(), i.getId()),
				"Ce participant est déjà inscrit à cet événement.");
		require(CANCELLED.equals(i.getStatus()) || dao.countActive(event.getId(), CANCELLED, i.getId()) < capacity,
				"La capacité du lieu est atteinte.");
	}

	private static void require(boolean condition, String message) {
		if (!condition) {
			throw new IllegalArgumentException(message);
		}
	}
}
