package com.evms.application.ui;

import javax.swing.JComboBox;

/** Combo box entry: displays a label and keeps the database id. */
public record Choice(int id, String label) {

	@Override
	public String toString() {
		return label;
	}

	static void select(JComboBox<Choice> box, int id) {
		box.setSelectedIndex(-1);
		for (int i = 0; i < box.getItemCount(); i++) {
			if (box.getItemAt(i).id() == id) {
				box.setSelectedIndex(i);
			}
		}
	}

	static int selectedId(JComboBox<Choice> box, String name) {
		Choice choice = (Choice) box.getSelectedItem();
		if (choice == null) {
			throw new IllegalArgumentException("Choisissez " + name + ".");
		}
		return choice.id();
	}
}
