package com.evms.dsl.validation;

import org.eclipse.xtext.validation.Check;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage;
import eclipse.emf.eventsManagementSystem.Person;
import eclipse.emf.eventsManagementSystem.Place;


public class EvmsDslValidator extends AbstractEvmsDslValidator {

	@Check
	public void checkEventTitleNotEmpty(Event event) {
		if (event.getTitle() == null || event.getTitle().trim().isEmpty()) {
			error("Le titre de l'événement est obligatoire.",
					EventsManagementSystemPackage.Literals.EVENT__TITLE);
		}
	}

	@Check
	public void checkEventDates(Event event) {
		if (event.getStartDate() != null && event.getEndDate() != null) {
			if (event.getEndDate().before(event.getStartDate())) {
				error("La date de fin ne peut pas être antérieure à la date de début.",
						EventsManagementSystemPackage.Literals.EVENT__END_DATE);
			}
		}
	}

	@Check
	public void checkPlaceCapacity(Place place) {
		if (place.getCapacity() <= 0) {
			error("La capacité du lieu doit être strictement supérieure à 0.",
					EventsManagementSystemPackage.Literals.PLACE__CAPACITY);
		}
	}

	@Check
	public void checkPersonEmail(Person person) {
		if (person.getEmail() != null && !person.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
			warning("Format d'adresse email invalide.",
					EventsManagementSystemPackage.Literals.PERSON__EMAIL);
		}
	}
}