package petShelter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class deleteTreat extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTable table;
	private JLabel lblNewLabel;
	private JTextField textField;
	private JLabel lblSelectOldVet;
	private JTextField textField_1;
	private JButton btnNewButton;
	private JTextPane txtpnOneOfThe;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					deleteTreat frame = new deleteTreat(0);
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
	public deleteTreat(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] petIds = loadPetIds();
		int[] vetIds = loadVetids();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 852, 571);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Vet id");
		tableModel.addColumn("Pet id");
		tableModel.addColumn("Start date");

		loadTreatData(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 11, 816, 262);
		contentPane.add(scrollPane);

		lblNewLabel = new JLabel("Select pet id :");
		lblNewLabel.setBounds(484, 327, 94, 26);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(603, 330, 86, 20);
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

		lblSelectOldVet = new JLabel("Select old vet id :");
		lblSelectOldVet.setBounds(55, 327, 115, 26);
		contentPane.add(lblSelectOldVet);

		textField_1 = new JTextField();
		textField_1.setBounds(157, 330, 86, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		textField_1.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

		btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int petID = Integer.parseInt(textField.getText());
				int vetID = Integer.parseInt(textField_1.getText());
				

				boolean petFound = false;
				boolean vetFound = false;

				for (int i = 0; i < petIds.length; i++) {
					if (petID == petIds[i]) {

						petFound = true;
					}
				}

				for (int i = 0; i < vetIds.length; i++) {
					if (vetID == vetIds[i]) {

						vetFound = true;
					}
				}

				if (petFound && vetFound) {
					String deleteQuery = "DELETE treats FROM treats join vet on vet_vetID = vetID WHERE vet_vetID = ? AND Pet_PetID = ? AND ShelterNumber = ? ";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(deleteQuery);
						shelterStmt.setInt(1, vetID);
						shelterStmt.setInt(2, petID);
						shelterStmt.setInt(3, shelterNumber);

						shelterStmt.executeUpdate();
						dispose();
						TreatList t1 = new TreatList(shelterNumber);
						t1.setVisible(true);

					} catch (SQLException e2) {
						e2.printStackTrace();
					}
				} else {
					txtpnOneOfThe = new JTextPane();
					txtpnOneOfThe.setForeground(Color.RED);
					txtpnOneOfThe.setText("One of the ids is not found!");
					txtpnOneOfThe.setBounds(304, 356, 176, 20);
					contentPane.add(txtpnOneOfThe);

				}

			}
		});
		btnNewButton.setBounds(333, 387, 126, 55);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				TreatList t1 = new TreatList(shelterNumber);
				t1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 498, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	private void loadTreatData(DefaultTableModel tableModel) {
		
		String query = "select vet_vetID , Pet_PetID , StartDate  From treats,vet WHERE vetID = vet_vetID AND ShelterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, shelterNumber);
			

			
			ResultSet rs = stmt.executeQuery();

			
			while (rs.next()) {
				int vetID = rs.getInt("vet_vetID");
				int petID = rs.getInt("Pet_PetID");
				String StartDate = rs.getString("StartDate");

			
				tableModel.addRow(new Object[] { vetID, petID, StartDate });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadPetIds() {
		int[] petInfo = new int[100]; 
		int index = 0;
		String query = "SELECT Pet_PetID FROM treats join vet on vet_vetID = vetID WHERE ShelterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, shelterNumber);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {

				petInfo[index] = rs.getInt("Pet_PetID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(petInfo, 0, result, 0, index);

		return result;
	}

	public int[] loadVetids() {
		int[] Vetids = new int[100];
		int index = 0;
		String query = "SELECT vetID FROM treats join vet on vet_vetID = vetID WHERE ShelterNumber = ? ";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			
			stmt.setInt(1, this.shelterNumber);

			
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Vetids[index] = rs.getInt("vetID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(Vetids, 0, result, 0, index);

		return result;
	}

}
