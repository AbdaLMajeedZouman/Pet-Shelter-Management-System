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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ViewAll extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewAll frame = new ViewAll(0);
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
	public ViewAll(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 854, 436);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet ID");
		tableModel.addColumn("Pet Type");
		tableModel.addColumn("Pet Name");
		tableModel.addColumn("Pet Age");
		tableModel.addColumn("Cage ID");
		tableModel.addColumn("Vet ID");
		tableModel.addColumn("First Name");
		tableModel.addColumn("Last Name");
		tableModel.addColumn("Start Date");

		loadAllData(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 11, 816, 349);
		contentPane.add(scrollPane);
		
		btnNewButton = new JButton("Back");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame m1 = new manegementFrame(shelterNumber);
				m1.setVisible(true);
			}
		});
		btnNewButton.setBounds(10, 371, 89, 23);
		contentPane.add(btnNewButton);
		
		
		
		
	}
	
	private void loadAllData(DefaultTableModel tableModel) {
		
		String query = "SELECT PetID ,pet.Type,petName,Age,Cage_CageID,vetID,FirstName,LastName,StartDate FROM pet,treats,vet WHERE vet.ShelterNumber = pet.shelterNumber AND PetID = Pet_PetID AND vetID = vet_vetID AND vet.ShelterNumber = ? ";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, shelterNumber);
			

			
			ResultSet rs = stmt.executeQuery();

			
			while (rs.next()) {
				int PetID = rs.getInt("PetID");
				String PetType = rs.getString("pet.Type");
				String PetName = rs.getString("petName");
				int PetAge = rs.getInt("Age");
				int CageID = rs.getInt("Cage_CageID");
				int vetID = rs.getInt("vetID");
				String FirstName =  rs.getString("FirstName");
				String LastName =  rs.getString("LastName");
				String StartDate =  rs.getString("StartDate");
				
				

				
				tableModel.addRow(new Object[] { PetID, PetType, PetName,PetAge,CageID,vetID,FirstName,LastName,StartDate });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
