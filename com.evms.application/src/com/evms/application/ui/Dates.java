package com.evms.application.ui;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Date;

final class Dates {

	private Dates() {
	}

	static String format(Date date) {
		return date == null ? "" : new SimpleDateFormat("yyyy-MM-dd").format(date);
	}

	static Date parse(String text) {
		try {
			LocalDate date = LocalDate.parse(text.trim());
			return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Date invalide (format : yyyy-MM-dd).");
		}
	}
}
