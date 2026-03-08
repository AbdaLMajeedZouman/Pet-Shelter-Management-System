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
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class SelectCage extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private int petId;
	private String petName;
	private int petAge;
	private String petType;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JLabel lblNewLabel;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JTextPane txtpnCageIdIs;
	private JTextPane txtpnPetIdIs;
	private JTextPane txtpnCageIdIs_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SelectCage frame = new SelectCage(0, 0, "", 0, "");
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
	public SelectCage(int shelterNumber, int petId, String petName, int petAge, String petType) {
		this.shelterNumber = shelterNumber;
		this.petId = petId;
		this.petName = petName;
		this.petAge = petAge;
		this.petType = petType;
		int[] Cages = loadCageids();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 495, 657);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("CageID");

		loadAvailableCages(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(90, 11, 297, 377);
		contentPane.add(scrollPane);

		lblNewLabel = new JLabel("Cage id :");
		lblNewLabel.setBounds(137, 443, 60, 23);
		contentPane.add(lblNewLabel);

		textField = new JTextField();
		textField.setBounds(186, 444, 86, 20);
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

		btnNewButton = new JButton("Enter");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int cageID = Integer.parseInt(textField.getText());
				boolean found = false;
				for (int i = 0; i < Cages.length; i++) {
					if (Cages[i] == cageID)
						found = true;

				}

				if (found) {
					String updateQuery = "insert into pet values(?,?,?,?,?,?)";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setInt(1, petId);
						shelterStmt.setString(2, petType);
						shelterStmt.setInt(3, petAge);
						shelterStmt.setString(4, petName);
						shelterStmt.setInt(5, cageID);
						shelterStmt.setInt(6, shelterNumber);
						
						
						

						shelterStmt.executeUpdate();
						dispose();
						PetList p1 = new PetList(shelterNumber);
						p1.setVisible(true);

					} catch (java.sql.SQLIntegrityConstraintViolationException e2) {
						txtpnPetIdIs = new JTextPane();
						txtpnPetIdIs.setForeground(Color.RED);
						txtpnPetIdIs.setText("pet id is already taken ");
						txtpnPetIdIs.setBounds(150, 495, 149, 23);
						contentPane.add(txtpnPetIdIs);

						

					} catch (SQLException e1) {
						e1.printStackTrace();

					}
				} else {
					txtpnCageIdIs_1 = new JTextPane();
					txtpnCageIdIs_1.setForeground(Color.RED);
					txtpnCageIdIs_1.setText("cage id is not found");
					txtpnCageIdIs_1.setBounds(282, 435, 171, 37);
					contentPane.add(txtpnCageIdIs_1);
					

				}
				
				
			}
		});
		btnNewButton.setBounds(183, 472, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				insertPet p1 = new insertPet(shelterNumber);
				p1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(0, 584, 89, 23);
		contentPane.add(btnNewButton_1);
		
		
		
		
	}

	private void loadAvailableCages(DefaultTableModel tableModel) {
		
		String query = "select CageID  from cage left outer join pet on CageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber Where PetsShelter_ShalterNumber = ? AND petID is null AND cage.type = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			
			stmt.setInt(1, this.shelterNumber);
			stmt.setString(2, this.petType);

			
			ResultSet rs = stmt.executeQuery();

			
			while (rs.next()) {
				int CageID = rs.getInt("CageID");

				
				tableModel.addRow(new Object[] { CageID });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public int[] loadCageids() {
		int[] Cageids = new int[100]; 
		int index = 0;
		String query = "select CageID  from cage left outer join pet on CageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber Where PetsShelter_ShalterNumber = ? AND petID is null AND cage.type = ?";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			stmt.setInt(1, this.shelterNumber);
			stmt.setString(2, this.petType);

			
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Cageids[index] = rs.getInt("CageID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(Cageids, 0, result, 0, index);

		return result;
	}

}
