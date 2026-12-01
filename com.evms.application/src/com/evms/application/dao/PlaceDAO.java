package com.evms.application.dao;

import java.sql.SQLException;
import java.util.List;

import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Place;

public class PlaceDAO {

	private final Database database;

	public PlaceDAO(Database database) {
		this.database = database;
	}

	public List<Place> findAll() throws SQLException {
		return database.query("SELECT id, name, address, capacity FROM place ORDER BY id", row -> {
			Place place = EventsManagementSystemFactory.eINSTANCE.createPlace();
			place.setId(row.getInt("id"));
			place.setName(row.getString("name"));
			place.setAddress(row.getString("address"));
			place.setCapacity(row.getInt("capacity"));
			return place;
		});
	}

	public void insert(Place p) throws SQLException {
		p.setId(database.nextId("place"));
		database.update("INSERT INTO place (id, name, address, capacity) VALUES (?, ?, ?, ?)",
				p.getId(), p.getName(), p.getAddress(), p.getCapacity());
	}

	public void update(Place p) throws SQLException {
		database.update("UPDATE place SET name = ?, address = ?, capacity = ? WHERE id = ?",
				p.getName(), p.getAddress(), p.getCapacity(), p.getId());
	}

	public void delete(int id) throws SQLException {
		database.update("DELETE FROM place WHERE id = ?", id);
	}
}
