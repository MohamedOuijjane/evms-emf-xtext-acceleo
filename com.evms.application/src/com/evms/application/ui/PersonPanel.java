package com.evms.application.ui;

import java.sql.SQLException;
import java.util.List;

import javax.swing.JTextField;

import com.evms.application.dao.PersonDAO;
import com.evms.application.service.Validator;

import eclipse.emf.eventsManagementSystem.Person;

public class PersonPanel<T extends Person> extends CrudPanel<T> {

	private final PersonDAO<T> dao;
	private final JTextField firstName = new JTextField();
	private final JTextField lastName = new JTextField();
	private final JTextField email = new JTextField();

	public PersonPanel(String title, PersonDAO<T> dao) {
		super(title, "ID", "Prénom", "Nom", "Email");
		this.dao = dao;
		addField("Prénom", firstName);
		addField("Nom", lastName);
		addField("Email", email);
	}

	@Override
	protected List<T> load() throws SQLException {
		return dao.findAll();
	}

	@Override
	protected Object[] toRow(T p) {
		return new Object[] { p.getId(), p.getFName(), p.getLName(), p.getEmail() };
	}

	@Override
	protected int idOf(T p) {
		return p.getId();
	}

	@Override
	protected void fillForm(T p) {
		firstName.setText(p.getFName());
		lastName.setText(p.getLName());
		email.setText(p.getEmail());
	}

	@Override
	protected void clearForm() {
		firstName.setText("");
		lastName.setText("");
		email.setText("");
	}

	@Override
	protected T readForm(int id) {
		T person = dao.create();
		person.setId(id);
		person.setFName(firstName.getText().trim());
		person.setLName(lastName.getText().trim());
		person.setEmail(email.getText().trim());
		Validator.check(person);
		return person;
	}

	@Override
	protected void insert(T p) throws SQLException {
		dao.insert(p);
	}

	@Override
	protected void update(T p) throws SQLException {
		dao.update(p);
	}

	@Override
	protected void delete(int id) throws SQLException {
		dao.delete(id);
	}
}
