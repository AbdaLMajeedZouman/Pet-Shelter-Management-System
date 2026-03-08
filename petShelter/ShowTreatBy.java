package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class ShowTreatBy extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTable table;
	private JLabel lblNewLabel;
	private JTextField textField;
	private JButton btnNewButton;
	private JTextPane txtpnVetIdIs;
	private JButton btnNewButton_1;
	private JLabel lblNewLabel_1;
	private JTextField textField_1;
	private JButton btnNewButton_2;
	private JTextPane txtpnPetIdIs;
	private JButton btnNewButton_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ShowTreatBy frame = new ShowTreatBy(0);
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
	public ShowTreatBy(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] petIds = loadPetids();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 699, 438);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Pet ID");
		tableModel.addColumn("Type");
		tableModel.addColumn("Pet Age");
		tableModel.addColumn("Pet Name");
		tableModel.addColumn("Cage ID ");
		loadPetData(tableModel);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		contentPane.setLayout(null);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(5, 5, 669, 262);
		contentPane.add(scrollPane);
		
		lblNewLabel_1 = new JLabel("Select pet id :");
		lblNewLabel_1.setBounds(152, 310, 88, 24);
		contentPane.add(lblNewLabel_1);
		
		textField_1 = new JTextField();
		textField_1.setBounds(250, 312, 86, 20);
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
		
		btnNewButton_2 = new JButton("Show");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int petID = Integer.parseInt(textField_1.getText());
				boolean found = false;
				System.out.println(petIds.length);
				for(int i = 0 ; i<petIds.length;i++) {
					if(petID == petIds[i])
						found = true;
				}
				if(found) {
					dispose();
					TreatedBy t1 = new TreatedBy(shelterNumber,petID);
					t1.setVisible(true);
				}else {
					txtpnPetIdIs = new JTextPane();
					txtpnPetIdIs.setForeground(Color.RED);
					txtpnPetIdIs.setText("pet id is not found!");
					txtpnPetIdIs.setBounds(234, 344, 124, 24);
					contentPane.add(txtpnPetIdIs);
				}
			}
		});
		btnNewButton_2.setBounds(346, 311, 89, 23);
		contentPane.add(btnNewButton_2);
		
		btnNewButton_3 = new JButton("Back");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelterNumber);
				p1.setVisible(true);
			}
		});
		btnNewButton_3.setBounds(5, 365, 89, 23);
		contentPane.add(btnNewButton_3);
		
		
		
	}
	
	
	
	
	private void loadPetData(DefaultTableModel tableModel) {
		
		String query = "select  Distinct PetID , pet.Type , Age,PetName,Cage_CageID FROM (cage join pet on Cage_CageID = CageID AND PetsShelter_ShalterNumber = shelterNumber) join treats on PetID = Pet_PetID WHERE PetsShelter_ShalterNumber = ?" ; 

	    try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	         PreparedStatement stmt = con.prepareStatement(query)) {

	        
	        stmt.setInt(1, this.shelterNumber);

	      
	        ResultSet rs = stmt.executeQuery();

	        
	        while (rs.next()) {
	            int PetID = rs.getInt("PetID");
	            String PetType = rs.getString("pet.Type");
	            int PetAge = rs.getInt("Age");
	            String PetName = rs.getString("PetName");
	            int CageID = rs.getInt("Cage_CageID");
	            

	         
	            tableModel.addRow(new Object[] { PetID, PetType,PetAge,PetName,CageID });
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	
	
	public int[] loadPetids() {
		int[] Petids = new int[100]; 
		int index = 0;
		String query = "SELECT Pet_PetID FROM vet join treats on vetID = vet_vetID WHERE ShelterNumber = ? ";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {

			
			stmt.setInt(1, this.shelterNumber);

			
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Petids[index] = rs.getInt("Pet_PetID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(Petids, 0, result, 0, index);

		return result;
	}

}
