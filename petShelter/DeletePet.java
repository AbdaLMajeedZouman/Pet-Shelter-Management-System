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
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Color;

public class DeletePet extends JFrame {

	private JPanel contentPane;
	private int shelternumber;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTable table;
	private JButton btnNewButton;
	private JTextPane txtpnSelectPetId;
	private JTextField textField;
	private JTextPane txtpnPetIdIs;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeletePet frame = new DeletePet(0);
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
	public DeletePet(int shelternumber) {
		this.shelternumber = shelternumber;
		int[] petids = loadPetIds();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 845, 575);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet id");
		tableModel.addColumn("Pet type");
		tableModel.addColumn("Pet name");
		tableModel.addColumn("pet Age");
		tableModel.addColumn("Cage id");

		loadPetsdata(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 0, 809, 367);
		contentPane.add(scrollPane);

		txtpnSelectPetId = new JTextPane();
		txtpnSelectPetId.setText("Select pet id :");
		txtpnSelectPetId.setBounds(248, 425, 117, 20);
		contentPane.add(txtpnSelectPetId);

		textField = new JTextField();
		textField.setBounds(376, 425, 89, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		textField.addKeyListener(new KeyAdapter() {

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
				boolean found = false;

				for (int i = 0; i < petids.length; i++) {
					if (petids[i] == petID)
						found = true;

				}

				if (found) {
					String updateQuery = "DELETE FROM pet WHERE PetID = ? AND shelterNumber = ?";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setInt(1, petID);
						shelterStmt.setInt(2, shelternumber);
						shelterStmt.executeUpdate();

						dispose();
						PetList p1 = new PetList(shelternumber);
						p1.setVisible(true);

					} catch (SQLException e1) {
						e1.printStackTrace();

					}
				} else {
					txtpnPetIdIs = new JTextPane();
					txtpnPetIdIs.setForeground(Color.RED);
					txtpnPetIdIs.setText("Pet id is not found");
					txtpnPetIdIs.setBounds(486, 425, 190, 20);
					contentPane.add(txtpnPetIdIs);

				}

			}
		});
		btnNewButton.setBounds(376, 469, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelternumber);
				p1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 502, 89, 23);
		contentPane.add(btnNewButton_1);

	}

	private void loadPetsdata(DefaultTableModel tableModel) {

		String query = "select  petID, pet.type , petName , Age , Cage_CageID from pet Where shelterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, this.shelternumber);

			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				int petID = rs.getInt("petID");
				String petType = rs.getString("pet.type");
				String petName = rs.getString("petName");
				int petAge = rs.getInt("Age");
				int CageID = rs.getInt("Cage_CageID");

				tableModel.addRow(new Object[] { petID, petType, petName, petAge, CageID });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadPetIds() {
		int[] petInfo = new int[100];
		int index = 0;
		String query = "select  petID from pet Where shelterNumber = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, shelternumber);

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
