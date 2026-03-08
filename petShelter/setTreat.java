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

public class setTreat extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTable table;
	private JTable table2;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JLabel lblNewLabel;
	private JTextField textField;
	private JLabel lblNewLabel_1;
	private JTextField textField_1;
	private JButton btnNewButton;
	private JLabel lblNewLabel_2;
	private JTextField textField_2;
	private JTextPane txtpnVetIdOr;
	private JButton btnNewButton_1;
	private JTextField txtTheTreatIs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					setTreat frame = new setTreat(0);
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
	public setTreat(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] petIds = loadPetIds();
		int[] vetIds = loadVetids();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 760, 625);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet ID");
		tableModel.addColumn("Pet Age");
		tableModel.addColumn("Pet Name");

		loadPetData(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(405, 5, 329, 262);
		contentPane.add(scrollPane);

		DefaultTableModel tableMode2 = new DefaultTableModel();
		tableMode2.addColumn("Vet ID");
		tableMode2.addColumn("First name");
		tableMode2.addColumn("Last name");

		loadVetData(tableMode2);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table2 = new JTable(tableMode2);
		JScrollPane scrollPane2 = new JScrollPane(table2);
		scrollPane2.setBounds(5, 5, 329, 262);
		contentPane.add(scrollPane2);

		lblNewLabel = new JLabel("Select vet id :");
		lblNewLabel.setBounds(114, 325, 86, 34);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(191, 332, 86, 20);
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

		lblNewLabel_1 = new JLabel("Select pet id :");
		lblNewLabel_1.setBounds(400, 335, 87, 14);
		contentPane.add(lblNewLabel_1);

		textField_1 = new JTextField();
		textField_1.setBounds(499, 332, 86, 20);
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

		lblNewLabel_2 = new JLabel("Date :");
		lblNewLabel_2.setBounds(252, 368, 46, 14);
		contentPane.add(lblNewLabel_2);

		textField_2 = new JTextField();
		textField_2.setBounds(304, 365, 86, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		btnNewButton = new JButton("Treats");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int vetID = Integer.parseInt(textField.getText());
				int petID = Integer.parseInt(textField_1.getText());
				String StartDate = textField_2.getText();

				boolean vetFound = false;
				boolean petFound = false;
				for (int i = 0; i < vetIds.length; i++) {
					if (vetID == vetIds[i]) {

						vetFound = true;
					}
				}

				for (int i = 0; i < petIds.length; i++) {
					if (petID == petIds[i]) {

						petFound = true;
					}
				}

				if (petFound && vetFound) {
					String updateQuery = "insert into treats values(?,?,?)";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setString(1, StartDate);
						shelterStmt.setInt(2, vetID);
						shelterStmt.setInt(3, petID);

						shelterStmt.executeUpdate();
						dispose();
						TreatList t1 = new TreatList(shelterNumber);
						t1.setVisible(true);

					} catch (java.sql.SQLIntegrityConstraintViolationException e1) {
						txtTheTreatIs = new JTextField();
						txtTheTreatIs.setForeground(Color.RED);
						txtTheTreatIs.setText("The treat is already set!");
						txtTheTreatIs.setBounds(271, 295, 165, 20);
						contentPane.add(txtTheTreatIs);
						txtTheTreatIs.setColumns(10);
						

					}catch(SQLException e2) {
						e2.printStackTrace();
					}
				} else {

					txtpnVetIdOr = new JTextPane();
					txtpnVetIdOr.setForeground(Color.RED);
					txtpnVetIdOr.setText("Vet id or pet id is not found!");
					txtpnVetIdOr.setBounds(252, 408, 376, 23);
					contentPane.add(txtpnVetIdOr);

				}

			}

		});
		btnNewButton.setBounds(301, 331, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				TreatList t1 = new TreatList(shelterNumber);
				t1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(0, 552, 89, 23);
		contentPane.add(btnNewButton_1);
		
		

	}

	private void loadPetData(DefaultTableModel tableModel) {
		
		String query = "select PetID , Age , PetName  From pet join cage on Cage_CageID = CageID AND PetsShelter_ShalterNumber = shelterNumber WHERE PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			
			stmt.setInt(1, this.shelterNumber);

			
			ResultSet rs = stmt.executeQuery();

			
			while (rs.next()) {
				int petID = rs.getInt("PetID");
				int Age = rs.getInt("Age");
				String PetName = rs.getString("PetName");

				
				tableModel.addRow(new Object[] { petID, Age, PetName });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadPetIds() {
		int[] petInfo = new int[100]; 
		int index = 0;
		String query = "select  PetID from pet join cage on cageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber Where PetsShelter_ShalterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, shelterNumber);

			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {

				petInfo[index] = rs.getInt("PetID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(petInfo, 0, result, 0, index);

		return result;
	}

	private void loadVetData(DefaultTableModel tableModel) {
		
		String query = "SELECT vetID , FirstName , LastName FROM vet WHERE ShelterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			
			stmt.setInt(1, this.shelterNumber);

			
			ResultSet rs = stmt.executeQuery();

		
			while (rs.next()) {
				int vetID = rs.getInt("vetID");
				String FirstName = rs.getString("FirstName");
				String LastName = rs.getString("LastName");

				
				tableModel.addRow(new Object[] { vetID, FirstName, LastName });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadVetids() {
		int[] Vetids = new int[100]; 
		int index = 0;
		String query = "SELECT vetID FROM vet WHERE ShelterNumber = ? ";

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
