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

public class showCages extends JFrame {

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
					showCages frame = new showCages(0);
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
	public showCages(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 534);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("CageID");
		tableModel.addColumn("Cage Type");
		tableModel.addColumn("pet id");
		tableModel.addColumn("pet Age");
		tableModel.addColumn("pet name");
		
		loadEmptyCages(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 0, 769, 367);
		contentPane.add(scrollPane);
		
		btnNewButton = new JButton("Back");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				CageList c1 = new CageList(shelterNumber);
				c1.setVisible(true);
			}
		});
		btnNewButton.setBounds(10, 461, 89, 23);
		contentPane.add(btnNewButton);
		
	}
	
	
	
	private void loadEmptyCages(DefaultTableModel tableModel) {
		
		String query = "select CageID , cage.type , petID , Age ,petName from cage left outer join pet on CageID = Cage_CageID AND PetsShelter_ShalterNumber = shelterNumber Where PetsShelter_ShalterNumber = ?" ; 

	    try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	         PreparedStatement stmt = con.prepareStatement(query)) {

	    	stmt.setInt(1, shelterNumber);

	        
	        ResultSet rs = stmt.executeQuery();

	       
	        while (rs.next()) {
	            int CageID = rs.getInt("CageID");
	            String CageType = rs.getString("cage.type");
	            int petId = rs.getInt("petID");
	            int petAge = rs.getInt("Age");
	            String petName = rs.getString("petName");
	            

	          
	            tableModel.addRow(new Object[] { CageID, CageType,petId,petAge,petName });
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

}
