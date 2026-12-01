package com.evms.application.ui;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JTextField;

import com.evms.application.dao.PlaceDAO;
import com.evms.application.service.Validator;

import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Place;

public class PlacePanel extends CrudPanel<Place> {

	private final PlaceDAO dao;
	private final JTextField name = new JTextField();
	private final JTextField address = new JTextField();
	private final JTextField capacity = new JTextField();

	public PlacePanel(PlaceDAO dao) {
		super("Gestion des lieux", "ID", "Nom", "Adresse", "Capacité");
		this.dao = dao;
		addField("Nom", name);
		addField("Adresse", address);
		addField("Capacité", capacity);
	}

	@Override
	protected List<Place> load() throws SQLException {
		return dao.findAll();
	}

	@Override
	protected Object[] toRow(Place p) {
		return new Object[] { p.getId(), p.getName(), p.getAddress(), p.getCapacity() };
	}

	@Override
	protected int idOf(Place p) {
		return p.getId();
	}

	@Override
	protected void fillForm(Place p) {
		name.setText(p.getName());
		address.setText(p.getAddress());
		capacity.setText(String.valueOf(p.getCapacity()));
	}

	@Override
	protected void clearForm() {
		name.setText("");
		address.setText("");
		capacity.setText("");
	}

	@Override
	protected Place readForm(int id) {
		Place place = EventsManagementSystemFactory.eINSTANCE.createPlace();
		place.setId(id);
		place.setName(name.getText().trim());
		place.setAddress(address.getText().trim());
		try {
			place.setCapacity(Integer.parseInt(capacity.getText().trim()));
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("La capacité doit être un nombre entier.");
		}
		Validator.check(place);
		return place;
	}

	@Override
	protected void insert(Place p) throws SQLException {
		dao.insert(p);
	}

	@Override
	protected void update(Place p) throws SQLException {
		dao.update(p);
	}

	@Override
	protected void delete(int id) throws SQLException {
		dao.delete(id);
	}
}
