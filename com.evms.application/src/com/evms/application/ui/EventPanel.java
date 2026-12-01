package com.evms.application.ui;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JTextField;

import com.evms.application.dao.EventDAO;
import com.evms.application.dao.PersonDAO;
import com.evms.application.dao.PlaceDAO;
import com.evms.application.service.Validator;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Place;
import eclipse.emf.eventsManagementSystem.Teacher;

public class EventPanel extends CrudPanel<Event> {

	private final EventDAO dao;
	private final PersonDAO<Teacher> teachers;
	private final PlaceDAO places;
	private final JTextField title = new JTextField();
	private final JTextField description = new JTextField();
	private final JTextField startDate = new JTextField();
	private final JTextField endDate = new JTextField();
	private final JComboBox<Choice> teacher = new JComboBox<>();
	private final JComboBox<Choice> place = new JComboBox<>();

	public EventPanel(EventDAO dao, PersonDAO<Teacher> teachers, PlaceDAO places) {
		super("Gestion des événements", "ID", "Titre", "Description", "Début", "Fin", "Enseignant", "Lieu");
		this.dao = dao;
		this.teachers = teachers;
		this.places = places;
		addField("Titre", title);
		addField("Description", description);
		addField("Date début (yyyy-MM-dd)", startDate);
		addField("Date fin (yyyy-MM-dd)", endDate);
		addField("Enseignant", teacher);
		addField("Lieu", place);
	}

	@Override
	protected void reloadChoices() throws SQLException {
		teacher.removeAllItems();
		for (Teacher t : teachers.findAll()) {
			teacher.addItem(new Choice(t.getId(), t.getFName() + " " + t.getLName()));
		}
		place.removeAllItems();
		for (Place p : places.findAll()) {
			place.addItem(new Choice(p.getId(), p.getName()));
		}
	}

	@Override
	protected List<Event> load() throws SQLException {
		return dao.findAll();
	}

	@Override
	protected Object[] toRow(Event e) {
		Teacher t = e.getTeacher();
		return new Object[] { e.getId(), e.getTitle(), e.getDesc(), Dates.format(e.getStartDate()),
				Dates.format(e.getEndDate()), t == null ? "" : t.getFName() + " " + t.getLName(),
				e.getPlace() == null ? "" : e.getPlace().getName() };
	}

	@Override
	protected int idOf(Event e) {
		return e.getId();
	}

	@Override
	protected void fillForm(Event e) {
		title.setText(e.getTitle());
		description.setText(e.getDesc());
		startDate.setText(Dates.format(e.getStartDate()));
		endDate.setText(Dates.format(e.getEndDate()));
		Choice.select(teacher, e.getTeacher() == null ? 0 : e.getTeacher().getId());
		Choice.select(place, e.getPlace() == null ? 0 : e.getPlace().getId());
	}

	@Override
	protected void clearForm() {
		title.setText("");
		description.setText("");
		startDate.setText("");
		endDate.setText("");
		teacher.setSelectedIndex(-1);
		place.setSelectedIndex(-1);
	}

	@Override
	protected Event readForm(int id) throws SQLException {
		Event event = EventsManagementSystemFactory.eINSTANCE.createEvent();
		event.setId(id);
		event.setTitle(title.getText().trim());
		event.setDesc(description.getText().trim());
		event.setStartDate(Dates.parse(startDate.getText()));
		event.setEndDate(Dates.parse(endDate.getText()));
		int teacherId = Choice.selectedId(teacher, "un enseignant");
		int placeId = Choice.selectedId(place, "un lieu");
		event.setTeacher(teachers.findAll().stream().filter(t -> t.getId() == teacherId).findFirst().orElse(null));
		event.setPlace(places.findAll().stream().filter(p -> p.getId() == placeId).findFirst().orElse(null));
		Validator.check(event);
		return event;
	}

	@Override
	protected void insert(Event e) throws SQLException {
		dao.insert(e);
	}

	@Override
	protected void update(Event e) throws SQLException {
		dao.update(e);
	}

	@Override
	protected void delete(int id) throws SQLException {
		dao.delete(id);
	}
}
