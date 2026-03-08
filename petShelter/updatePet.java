package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class updatePet extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTextPane txtpnPetId;
	private JTextField textField;
	private JTextPane txtpnPet;
	private JTextField textField_1;
	private JTextPane txtpnEd;
	private JTextField textField_2;
	private JButton btnNewButton;
	private JTextPane txtpnTheIdIs;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					updatePet frame = new updatePet(0);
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
	public updatePet(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] petIds = loadPetIds();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 572);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet ID");
		tableModel.addColumn("Pet Type");
		tableModel.addColumn("pet Name");
		tableModel.addColumn("pet Age");

		loadPetsdata(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 0, 769, 367);
		contentPane.add(scrollPane);

		txtpnPetId = new JTextPane();
		txtpnPetId.setText("Select the pet id :");
		txtpnPetId.setBounds(10, 411, 101, 20);
		contentPane.add(txtpnPetId);

		textField = new JTextField();
		textField.setBounds(130, 411, 86, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		textField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

		txtpnPet = new JTextPane();
		txtpnPet.setText(" new name :");
		txtpnPet.setBounds(241, 411, 86, 20);
		contentPane.add(txtpnPet);

		textField_1 = new JTextField();
		textField_1.setBounds(337, 411, 86, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		txtpnEd = new JTextPane();
		txtpnEd.setText("new Age :");
		txtpnEd.setBounds(475, 411, 86, 20);
		contentPane.add(txtpnEd);

		textField_2 = new JTextField();
		textField_2.setBounds(601, 411, 86, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		textField_2.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

		btnNewButton = new JButton("Update");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int petID = Integer.parseInt(textField.getText());
				String newName = textField_1.getText();
				int newAge = Integer.parseInt(textField_2.getText());

				boolean found = false;
				for (int i = 0; i < petIds.length; i++) {
					if (petID == petIds[i]) {

						found = true;
					}
				}
				if (found) {

					String updateQuery = "UPDATE pet SET petName = ? , Age = ? WHERE petID = ? AND shelterNumber = ?";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setString(1, newName);
						shelterStmt.setInt(2, newAge);
						shelterStmt.setInt(3, petID);
						shelterStmt.setInt(4, shelterNumber);

						shelterStmt.executeUpdate();

						dispose();
						PetList p1 = new PetList(shelterNumber);
						p1.setVisible(true);

					} catch (SQLException e2) {
						e2.printStackTrace();

					}
				} else {
					System.out.println("H");
					txtpnTheIdIs = new JTextPane();
					txtpnTheIdIs.setForeground(Color.RED);
					txtpnTheIdIs.setText("the id is not found");
					txtpnTheIdIs.setBounds(10, 442, 121, 20);
					contentPane.add(txtpnTheIdIs);

				}
			}
		});
		btnNewButton.setBounds(309, 463, 114, 46);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelterNumber);
				p1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 499, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	private void loadPetsdata(DefaultTableModel tableModel) {

		String query = "select  petID, pet.type , petName , Age from pet join cage on cageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber  Where PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, this.shelterNumber);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				int petID = rs.getInt("petID");
				String petType = rs.getString("pet.type");
				String petName = rs.getString("petName");
				int petAge = rs.getInt("Age");

				tableModel.addRow(new Object[] { petID, petType, petName, petAge });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadPetIds() {
		int[] petInfo = new int[100];
		int index = 0;
		String query = "select  petID  from pet join cage on cageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber  Where PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, shelterNumber);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {

				petInfo[index] = rs.getInt("petID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(petInfo, 0, result, 0, index);

		return result;
	}

}
