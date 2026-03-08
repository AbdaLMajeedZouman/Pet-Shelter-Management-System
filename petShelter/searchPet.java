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
import java.awt.event.ActionEvent;

public class searchPet extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTextField textField;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTable table;
	private JTextPane txtpnPetIdIs;
	private JTextPane txtpnPetIdIs_1;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					searchPet frame = new searchPet(0);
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
	public searchPet(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] petids = loadPetIds();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 375, 259);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Select pet id :");
		lblNewLabel.setBounds(33, 124, 87, 34);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(116, 131, 86, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		DefaultTableModel tableModel = new DefaultTableModel();

		tableModel.addColumn("Cage id");

		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(33, 11, 304, 78);
		contentPane.add(scrollPane);

		JButton btnNewButton = new JButton("Search");
		btnNewButton.setBounds(220, 130, 89, 23);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int petID = Integer.parseInt(textField.getText());
				boolean found = false;
				txtpnPetIdIs_1 = new JTextPane();

				for (int i = 0; i < petids.length; i++) {
					if (petids[i] == petID)
						found = true;

				}
				tableModel.setRowCount(0);

				if (found) {
					txtpnPetIdIs_1.setVisible(false);
					String updateQuery = "Select Cage_CageID From pet Where petID = ? AND shelterNumber = ?";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setInt(1, petID);
						shelterStmt.setInt(2, shelterNumber);

						ResultSet rs = shelterStmt.executeQuery();

						while (rs.next()) {
							int CageID = rs.getInt("Cage_CageID");

							tableModel.addRow(new Object[] { CageID });

						}

					} catch (SQLException e1) {
						e1.printStackTrace();

					}
				} else {

					txtpnPetIdIs_1.setVisible(true);
					txtpnPetIdIs_1.setForeground(Color.RED);
					txtpnPetIdIs_1.setText("Pet id is not found");
					txtpnPetIdIs_1.setBounds(113, 167, 132, 20);
					contentPane.add(txtpnPetIdIs_1);
					contentPane.revalidate();
					contentPane.repaint();

				}
			}
		});
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelterNumber);
				p1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 186, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	public int[] loadPetIds() {
		int[] petInfo = new int[100];
		int index = 0;
		String query = "select  petID from pet,cage Where cageID = Cage_CageID AND PetsShelter_ShalterNumber = ?";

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
