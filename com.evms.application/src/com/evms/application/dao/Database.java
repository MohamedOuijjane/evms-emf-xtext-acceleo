package com.evms.application.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Small JDBC helper shared by all the DAOs. */
public class Database {

	public interface RowMapper<T> {
		T map(ResultSet row) throws SQLException;
	}

	private final String url;
	private final String user;
	private final String password;

	public Database(String url, String user, String password) {
		this.url = url;
		this.user = user;
		this.password = password;
	}

	public Connection open() throws SQLException {
		return DriverManager.getConnection(url, user, password);
	}

	public <T> List<T> query(String sql, RowMapper<T> mapper, Object... params) throws SQLException {
		try (Connection connection = open(); PreparedStatement statement = prepare(connection, sql, params);
				ResultSet rows = statement.executeQuery()) {
			List<T> result = new ArrayList<>();
			while (rows.next()) {
				result.add(mapper.map(rows));
			}
			return result;
		}
	}

	public void update(String sql, Object... params) throws SQLException {
		try (Connection connection = open(); PreparedStatement statement = prepare(connection, sql, params)) {
			statement.executeUpdate();
		}
	}

	public int count(String sql, Object... params) throws SQLException {
		return query(sql, row -> row.getInt(1), params).get(0);
	}

	/** The table name always comes from the code, never from the user. */
	public int nextId(String table) throws SQLException {
		return count("SELECT COALESCE(MAX(id), 0) + 1 FROM " + table);
	}

	private PreparedStatement prepare(Connection connection, String sql, Object... params) throws SQLException {
		PreparedStatement statement = connection.prepareStatement(sql);
		for (int i = 0; i < params.length; i++) {
			Object value = params[i];
			if (value instanceof java.util.Date date) {
				value = new java.sql.Date(date.getTime());
			}
			statement.setObject(i + 1, value);
		}
		return statement;
	}
}
