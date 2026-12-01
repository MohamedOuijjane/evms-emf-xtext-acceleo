package com.evms.application.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.function.Supplier;

import eclipse.emf.eventsManagementSystem.Person;

/** Used for both teachers and participants (they share the Person attributes). */
public class PersonDAO<T extends Person> {

	private final Database database;
	private final String table;
	private final Supplier<T> factory;

	public PersonDAO(Database database, String table, Supplier<T> factory) {
		this.database = database;
		this.table = table;
		this.factory = factory;
	}

	public T create() {
		return factory.get();
	}

	public List<T> findAll() throws SQLException {
		return database.query("SELECT id, fname, lname, email FROM " + table + " ORDER BY id", row -> {
			T person = factory.get();
			person.setId(row.getInt("id"));
			person.setFName(row.getString("fname"));
			person.setLName(row.getString("lname"));
			person.setEmail(row.getString("email"));
			return person;
		});
	}

	public void insert(T p) throws SQLException {
		p.setId(database.nextId(table));
		database.update("INSERT INTO " + table + " (id, fname, lname, email) VALUES (?, ?, ?, ?)",
				p.getId(), p.getFName(), p.getLName(), p.getEmail());
	}

	public void update(T p) throws SQLException {
		database.update("UPDATE " + table + " SET fname = ?, lname = ?, email = ? WHERE id = ?",
				p.getFName(), p.getLName(), p.getEmail(), p.getId());
	}

	public void delete(int id) throws SQLException {
		database.update("DELETE FROM " + table + " WHERE id = ?", id);
	}
}
