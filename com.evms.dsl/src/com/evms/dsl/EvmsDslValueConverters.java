package com.evms.dsl;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Date;

import org.eclipse.xtext.common.services.DefaultTerminalConverters;
import org.eclipse.xtext.conversion.IValueConverter;
import org.eclipse.xtext.conversion.ValueConverter;
import org.eclipse.xtext.conversion.ValueConverterException;
import org.eclipse.xtext.nodemodel.INode;

public class EvmsDslValueConverters extends DefaultTerminalConverters {

	@ValueConverter(rule = "EDate")
	public IValueConverter<Date> EDate() {
		return new IValueConverter<Date>() {

			@Override
			public Date toValue(String string, INode node) throws ValueConverterException {
				try {
					// remove the quotes
					LocalDate date = LocalDate.parse(string.replaceAll("[\"']", ""));
					return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
				} catch (DateTimeParseException e) {
					throw new ValueConverterException(
							"Date invalide. Format attendu : \"yyyy-MM-dd\"", node, e);
				}
			}

			@Override
			public String toString(Date value) throws ValueConverterException {
				return "\"" + new SimpleDateFormat("yyyy-MM-dd").format(value) + "\"";
			}
		};
	}
}