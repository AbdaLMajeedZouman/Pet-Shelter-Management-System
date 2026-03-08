package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextPane;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class updateCage extends JFrame {

	private JPanel contentPane;
	private int shelternumber;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					updateCage frame = new updateCage(0);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public updateCage(int shelternumber) {
		this.shelternumber = shelternumber;
		int[] Cageids = loadEmptyCagesNumbers();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 522);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("CageID");
		tableModel.addColumn("Cage Type");
		loadEmptyCages(tableModel);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(5, 5, 669, 401);
		contentPane.add(scrollPane);

		JLabel lblNewLabel = new JLabel("Cage ID :");
		lblNewLabel.setBounds(139, 422, 65, 24);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(214, 422, 116, 24);
		contentPane.add(textField);
		textField.setColumns(10);
		textField.addKeyListener(new KeyAdapter() {

			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume();
				}
			}
		});

		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Cat", "Dog", "Bird" }));
		comboBox.setMaximumRowCount(3);
		comboBox.setBounds(354, 423, 61, 22);
		contentPane.add(comboBox);

		JButton btnNewButton = new JButton("Update");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int selectedCageID = Integer.parseInt(textField.getText());
				String selectedType = (String) comboBox.getSelectedItem();
				boolean found = false;
				for (int i = 0; i < Cageids.length; i++) {
					if (selectedCageID == Cageids[i]) {

						found = true;
					}
				}
				if (found) {

					String updateQuery = "UPDATE cage SET cage.Type = ? WHERE CageID = ? AND PetsShelter_ShalterNumber = ?";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setString(1, selectedType);
						shelterStmt.setInt(2, selectedCageID);
						shelterStmt.setInt(3, shelternumber);

						shelterStmt.executeUpdate();

						dispose();
						CageList c1 = new CageList(shelternumber);
						c1.setVisible(true);

					} catch (SQLException e2) {
						e2.printStackTrace();

					}
				} else {
					JTextPane txtpnCageIdNot = new JTextPane();
					txtpnCageIdNot.setForeground(Color.RED);
					txtpnCageIdNot.setText("Cage id not found");
					txtpnCageIdNot.setBounds(426, 426, 147, 20);
					contentPane.add(txtpnCageIdNot);

				}

			}
		});
		btnNewButton.setBounds(532, 423, 89, 23);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame m1 = new manegementFrame(shelternumber);
				m1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(5, 449, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	private void loadEmptyCages(DefaultTableModel tableModel) {

		String query = "select CageID , cage.type from cage left outer join pet on CageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber where petID is null  AND PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, this.shelternumber);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				int CageID = rs.getInt("CageID");
				String CageType = rs.getString("type");

				tableModel.addRow(new Object[] { CageID, CageType });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadEmptyCagesNumbers() {
		int[] CagesNumbers = new int[100];
		int index = 0;
		String query = "select CageID from cage left outer join pet on CageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber where petID is null  AND PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, shelternumber);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {

				CagesNumbers[index] = rs.getInt("CageID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(CagesNumbers, 0, result, 0, index);

		return result;
	}
}
