package petShelter;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class insertCage extends JFrame {

	private JPanel contentPane;
	private int ShelterNumber;
	private JTextField textField;

	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					insertCage frame = new insertCage(0);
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
	public insertCage(int shelternumbers) {
		this.ShelterNumber = shelternumbers;
		int[] cageIds = loadCageIds();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JTextPane txtpnCageId = new JTextPane();
		txtpnCageId.setText("Cage id :");
		txtpnCageId.setBounds(27, 54, 62, 20);
		contentPane.add(txtpnCageId);
		

		textField = new JTextField();
		textField.setBounds(89, 54, 86, 20);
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

		JTextPane txtpnCageType = new JTextPane();
		txtpnCageType.setText("Cage type:");
		txtpnCageType.setBounds(185, 54, 69, 20);
		contentPane.add(txtpnCageType);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Cat", "Dog", "Bird"}));
		comboBox.setMaximumRowCount(3);
		comboBox.setBounds(264, 52, 86, 22);
		contentPane.add(comboBox);
		

		

		JButton btnNewButton = new JButton("insert");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				int cageID = Integer.parseInt(textField.getText());
				String cageType = (String) comboBox.getSelectedItem();
				boolean found = false;
				for(int i = 0 ; i <cageIds.length ; i++) {
					if(cageIds[i] == cageID)
						found = true;
					
				}
				if(!found) {
				String shelterQuery = "INSERT INTO Cage (CageID, Type,PetsShelter_ShalterNumber ) VALUES (?, ?, ?)";
				

				try {
					Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
					PreparedStatement shelterStmt = con.prepareStatement(shelterQuery);
					shelterStmt.setInt(1, cageID);
					shelterStmt.setString(2, cageType);
					shelterStmt.setInt(3, ShelterNumber);
					shelterStmt.executeUpdate();

					dispose();

					CageList c1 = new CageList(ShelterNumber);
					c1.setVisible(true);

				} catch (java.sql.SQLIntegrityConstraintViolationException e2) {
					
					

				}catch (SQLException e1) {
					e1.printStackTrace();

				}

			}else {
				JTextPane txtpnCageIdIs = new JTextPane();
				txtpnCageIdIs.setForeground(Color.RED);
				txtpnCageIdIs.setText("Cage id is already taken!");
				txtpnCageIdIs.setBounds(122, 147, 171, 31);
				contentPane.add(txtpnCageIdIs);
			}
				
			}
		});
		btnNewButton.setBounds(157, 113, 89, 23);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				CageList c1 = new CageList(ShelterNumber);
				c1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 227, 89, 23);
		contentPane.add(btnNewButton_1);
		
		
		
		
		
		
		
		
		
	}
	
	

	 public int[] loadCageIds() {
        int[] CagesNumbers = new int[100]; 
        int index = 0;
        String query = "SELECT CageID FROM cage WHERE PetsShelter_ShalterNumber = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        		PreparedStatement stmt = con.prepareStatement(query)) {

        	
	        stmt.setInt(1, ShelterNumber);

	   
	        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
            	
            	CagesNumbers[index] = rs.getInt("CageID");
                index++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        
        int[] result = new int[index];
        System.arraycopy(CagesNumbers, 0, result, 0, index);
		
        return result;
    }

}
