package petShelter;

import java.awt.BorderLayout;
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
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class DeleteVet extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JLabel lblNewLabel;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextPane txtpnVetIdIs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteVet frame = new DeleteVet(0);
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
	public DeleteVet(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] vetIds = loadVetids();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 693, 477);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Vet id");
		tableModel.addColumn("First Name");
		tableModel.addColumn("Last Name");
		loadVetData(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(5, 5, 669, 262);
		contentPane.add(scrollPane);

		lblNewLabel = new JLabel("Select id :");
		lblNewLabel.setBounds(102, 315, 63, 14);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(175, 312, 86, 20);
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

		btnNewButton = new JButton("Delete");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int vetID = Integer.parseInt(textField.getText());
				boolean found = false;
				for (int i = 0; i < vetIds.length; i++) {
					if (vetID == vetIds[i]) {

						found = true;
					}
				}
				if (found) {

					String updateQuery = "DELETE FROM vet WHERE vetID = ? AND ShelterNumber = ?";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setInt(1, vetID);
						shelterStmt.setInt(2, shelterNumber);

						shelterStmt.executeUpdate();

						dispose();
						VetList v1 = new VetList(shelterNumber);
						v1.setVisible(true);

					} catch (SQLException e2) {
						e2.printStackTrace();

					}
				} else {
					txtpnVetIdIs = new JTextPane();
					txtpnVetIdIs.setForeground(Color.RED);
					txtpnVetIdIs.setText("Vet id is not found !");
					txtpnVetIdIs.setBounds(134, 349, 131, 20);
					contentPane.add(txtpnVetIdIs);

				}
			}
		});
		btnNewButton.setBounds(291, 311, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				VetList v1 = new VetList(shelterNumber);
				v1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 404, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	private void loadVetData(DefaultTableModel tableModel) {

		String query = "select vetID , FirstName,LastName From vet WHERE ShelterNumber = ?";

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
