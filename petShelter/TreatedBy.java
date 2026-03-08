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

public class TreatedBy extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private int petID;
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
					TreatedBy frame = new TreatedBy(0,0);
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
	public TreatedBy(int shelterNumber,int petId) {
		this.shelterNumber = shelterNumber;
		this.petID = petId;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 853, 468);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Vet ID");
		tableModel.addColumn("First Name");
		tableModel.addColumn("Last Name");
		tableModel.addColumn("Start Date");


		loadPetData(tableModel);
		contentPane.setLayout(null);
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
				ShowTreatBy t1 = new ShowTreatBy(shelterNumber);
				t1.setVisible(true);
				
			}
		});
		btnNewButton.setBounds(10, 395, 89, 23);
		contentPane.add(btnNewButton);
		
		
		
	}
	
	private void loadPetData(DefaultTableModel tableModel) {
		
		String query = "SELECT vetID ,FirstName,LastName,StartDate FROM treats,vet WHERE vetID = vet_vetID AND ShelterNumber = ? AND Pet_PetID = ?" ; 

	    try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	         PreparedStatement stmt = con.prepareStatement(query)) {

	        
	        stmt.setInt(1, this.shelterNumber);
	        stmt.setInt(2, this.petID);

	        
	        ResultSet rs = stmt.executeQuery();

	        
	        while (rs.next()) {
	            int vetID = rs.getInt("vetID");
	            String FirstName = rs.getString("FirstName");
	            String LastName = rs.getString("LastName");
	            String StartDate = rs.getString("StartDate");

	            
	            tableModel.addRow(new Object[] { vetID, FirstName,LastName,StartDate });
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

}
