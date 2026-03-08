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

public class TreatedPets extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private int vetID;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTable table;
	private JButton btnNewButton;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TreatedPets frame = new TreatedPets(0,0);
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
	public TreatedPets(int shelterNumber , int vetID) {
		this.shelterNumber = shelterNumber ;
		this.vetID = vetID;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 851, 454);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet ID");
		tableModel.addColumn("Pet Type");
		tableModel.addColumn("Pet Name");
		tableModel.addColumn("Pet Age");
		tableModel.addColumn("Cage ID");
		
		tableModel.addColumn("Start Date");

		loadPetData(tableModel);
		contentPane.setLayout(null);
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
				ShowTreatedPets s1 = new ShowTreatedPets(shelterNumber);
				s1.setVisible(true);
			}
		});
		btnNewButton.setBounds(10, 381, 89, 23);
		contentPane.add(btnNewButton);
	}
	
	

	private void loadPetData(DefaultTableModel tableModel) {
		
		String query = "SELECT PetID ,pet.Type,petName,Age,Cage_CageID,StartDate FROM pet,treats WHERE PetID = Pet_PetID AND shelterNumber = ? AND vet_vetID = ?" ; 

	    try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	         PreparedStatement stmt = con.prepareStatement(query)) {

	        
	        stmt.setInt(1, this.shelterNumber);
	        stmt.setInt(2, this.vetID);

	       
	        ResultSet rs = stmt.executeQuery();

	        
	        while (rs.next()) {
	            int PetID = rs.getInt("PetID");
	            String PetType = rs.getString("pet.Type");
	            String PetName = rs.getString("PetName");
	            int PetAge = rs.getInt("Age");
	            int CageID = rs.getInt("Cage_CageID");
	            String StartDate = rs.getString("StartDate");

	         
	            tableModel.addRow(new Object[] { PetID, PetType,PetName,PetAge,CageID,StartDate });
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

}
