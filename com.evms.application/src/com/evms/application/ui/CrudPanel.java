package com.evms.application.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;
import java.util.regex.Pattern;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Table + search + form + Add / Edit / Delete: the common part of every screen. */
public abstract class CrudPanel<T> extends JPanel {

	private interface Action {
		void run() throws SQLException;
	}

	private final DefaultTableModel model;
	private final JTable table;
	private final TableRowSorter<DefaultTableModel> sorter;
	private final JTextField search = new JTextField(25);
	private final JPanel form = new JPanel(new GridBagLayout());
	private final List<T> items = new ArrayList<>();
	private int formRow;

	protected CrudPanel(String title, String... columns) {
		super(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		model = new DefaultTableModel(columns, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}

			@Override
			public Class<?> getColumnClass(int column) {
				return column == 0 ? Integer.class : Object.class;
			}
		};
		table = new JTable(model);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setRowHeight(24);
		sorter = new TableRowSorter<>(model);
		table.setRowSorter(sorter);
		table.getSelectionModel().addListSelectionListener(e -> {
			T selected = selected();
			if (!e.getValueIsAdjusting() && selected != null) {
				fillForm(selected);
			}
		});

		JLabel heading = new JLabel(title);
		heading.setFont(heading.getFont().deriveFont(Font.BOLD, 20f));
		JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		searchBar.add(new JLabel("Rechercher :"));
		searchBar.add(search);
		search.getDocument().addDocumentListener(new DocumentListener() {
			@Override
			public void insertUpdate(DocumentEvent e) {
				filter();
			}

			@Override
			public void removeUpdate(DocumentEvent e) {
				filter();
			}

			@Override
			public void changedUpdate(DocumentEvent e) {
				filter();
			}
		});
		JPanel top = new JPanel(new BorderLayout());
		top.add(heading, BorderLayout.WEST);
		top.add(searchBar, BorderLayout.EAST);

		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
		buttons.add(button("Ajouter", this::add));
		buttons.add(button("Modifier", this::modify));
		buttons.add(button("Supprimer", this::remove));
		buttons.add(button("Vider", () -> {
			table.clearSelection();
			clearForm();
		}));
		JPanel bottom = new JPanel(new BorderLayout());
		bottom.add(form, BorderLayout.CENTER);
		bottom.add(buttons, BorderLayout.SOUTH);

		add(top, BorderLayout.NORTH);
		add(new JScrollPane(table), BorderLayout.CENTER);
		add(bottom, BorderLayout.SOUTH);
	}

	protected void addField(String label, JComponent field) {
		GridBagConstraints c = new GridBagConstraints();
		c.gridy = formRow++;
		c.insets = new Insets(3, 5, 3, 5);
		c.anchor = GridBagConstraints.WEST;
		form.add(new JLabel(label), c);
		c.weightx = 1;
		c.fill = GridBagConstraints.HORIZONTAL;
		form.add(field, c);
	}

	public void refresh() {
		run(() -> {
			reloadChoices();
			List<T> loaded = load();
			table.clearSelection();
			items.clear();
			items.addAll(loaded);
			// one single event for the table, instead of one per row
			model.getDataVector().clear();
			for (T item : loaded) {
				model.getDataVector().add(new Vector<>(Arrays.asList(toRow(item))));
			}
			model.fireTableDataChanged();
			clearForm();
		});
	}

	private T selected() {
		int row = table.getSelectedRow();
		return row < 0 ? null : items.get(table.convertRowIndexToModel(row));
	}

	private void filter() {
		sorter.setRowFilter(RowFilter.regexFilter("(?iu)" + Pattern.quote(search.getText().trim())));
	}

	private void add() throws SQLException {
		insert(readForm(0));
		refresh();
	}

	private void modify() throws SQLException {
		T selected = selected();
		if (selected == null) {
			throw new IllegalArgumentException("Sélectionnez une ligne.");
		}
		update(readForm(idOf(selected)));
		refresh();
	}

	private void remove() throws SQLException {
		T selected = selected();
		if (selected == null) {
			throw new IllegalArgumentException("Sélectionnez une ligne.");
		}
		if (JOptionPane.showConfirmDialog(this, "Supprimer la ligne sélectionnée ?", "Confirmation",
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
			delete(idOf(selected));
			refresh();
		}
	}

	private JButton button(String text, Action action) {
		JButton button = new JButton(text);
		button.addActionListener(e -> run(action));
		return button;
	}

	private void run(Action action) {
		try {
			action.run();
		} catch (IllegalArgumentException e) {
			showError(e.getMessage());
		} catch (SQLException e) {
			// 23503 = foreign key violation
			showError("23503".equals(e.getSQLState())
					? "Suppression impossible : cet élément est utilisé ailleurs."
					: "Erreur SQL : " + e.getMessage());
		}
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
	}

	/** Reloads the content of the combo boxes, when the screen has some. */
	protected void reloadChoices() throws SQLException {
	}

	protected abstract List<T> load() throws SQLException;

	protected abstract Object[] toRow(T item);

	protected abstract int idOf(T item);

	protected abstract void fillForm(T item);

	protected abstract void clearForm();

	/** Builds an EMF object from the form (id = 0 for a new one) and validates it. */
	protected abstract T readForm(int id) throws SQLException;

	protected abstract void insert(T item) throws SQLException;

	protected abstract void update(T item) throws SQLException;

	protected abstract void delete(int id) throws SQLException;
}
