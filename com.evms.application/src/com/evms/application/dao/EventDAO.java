package com.evms.application.dao;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemFactory;
import eclipse.emf.eventsManagementSystem.Place;
import eclipse.emf.eventsManagementSystem.Teacher;

public class EventDAO {

	private final Database database;

	public EventDAO(Database database) {
		this.database = database;
	}

	/*
	 * teacher and place are containment references in the metamodel, so every event
	 * receives its own Teacher and Place objects.
	 */
	public List<Event> findAll() throws SQLException {
		String sql = "SELECT e.id, e.title, e.description, e.startdate, e.enddate, "
				+ "t.id AS teacher_id, t.fname, t.lname, t.email, "
				+ "p.id AS place_id, p.name, p.address, p.capacity "
				+ "FROM event e LEFT JOIN teacher t ON t.id = e.teacher_id "
				+ "LEFT JOIN place p ON p.id = e.place_id ORDER BY e.id";
		return database.query(sql, row -> {
			Event event = EventsManagementSystemFactory.eINSTANCE.createEvent();
			event.setId(row.getInt("id"));
			event.setTitle(row.getString("title"));
			event.setDesc(row.getString("description"));
			event.setStartDate(toDate(row.getDate("startdate")));
			event.setEndDate(toDate(row.getDate("enddate")));
			event.setTeacher(readTeacher(row));
			event.setPlace(readPlace(row));
			return event;
		});
	}

	private static java.util.Date toDate(Date date) {
		return date == null ? null : new java.util.Date(date.getTime());
	}

	private static Teacher readTeacher(ResultSet row) throws SQLException {
		int id = row.getInt("teacher_id");
		if (row.wasNull()) {
			return null;
		}
		Teacher teacher = EventsManagementSystemFactory.eINSTANCE.createTeacher();
		teacher.setId(id);
		teacher.setFName(row.getString("fname"));
		teacher.setLName(row.getString("lname"));
		teacher.setEmail(row.getString("email"));
		return teacher;
	}

	private static Place readPlace(ResultSet row) throws SQLException {
		int id = row.getInt("place_id");
		if (row.wasNull()) {
			return null;
		}
		Place place = EventsManagementSystemFactory.eINSTANCE.createPlace();
		place.setId(id);
		place.setName(row.getString("name"));
		place.setAddress(row.getString("address"));
		place.setCapacity(row.getInt("capacity"));
		return place;
	}

	public void insert(Event e) throws SQLException {
		e.setId(database.nextId("event"));
		database.update("INSERT INTO event (id, title, description, startdate, enddate, teacher_id, place_id) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)", e.getId(), e.getTitle(), e.getDesc(), e.getStartDate(),
				e.getEndDate(), e.getTeacher().getId(), e.getPlace().getId());
	}

	public void update(Event e) throws SQLException {
		database.update("UPDATE event SET title = ?, description = ?, startdate = ?, enddate = ?, "
				+ "teacher_id = ?, place_id = ? WHERE id = ?", e.getTitle(), e.getDesc(), e.getStartDate(),
				e.getEndDate(), e.getTeacher().getId(), e.getPlace().getId(), e.getId());
	}

	public void delete(int id) throws SQLException {
		database.update("DELETE FROM event WHERE id = ?", id);
	}
}
