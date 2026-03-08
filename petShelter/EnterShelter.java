package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.ResultSet;

import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import javax.swing.JTextField;
import javax.swing.JTextPane;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import java.awt.Color;

public class EnterShelter extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTable table;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JButton btnNewButton;
	private JTextPane txtpnShelterNotFound;
	private JButton button;
	private JButton btnNewButton_1;
	private JTextPane txtpnNumberNotFound;
	private JButton btnNewButton_2;
	private JTextPane txtpnCageIsNot;
	private JTextPane txtpnShelterNumberIs;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EnterShelter frame = new EnterShelter();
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
	public EnterShelter() {
		int[] numbers = loadShelterNumbers();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 489);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		textField = new JTextField();

		textField.setBounds(233, 392, 86, 20);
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
		

		JTextPane txtpnEnterShelterNumber = new JTextPane();
		txtpnEnterShelterNumber.setText("Enter Shelter Number:");
		txtpnEnterShelterNumber.setBounds(210, 361, 131, 20);
		contentPane.add(txtpnEnterShelterNumber);

		DefaultTableModel tableModel = new DefaultTableModel();
		tableModel.addColumn("Shelter Number");
		tableModel.addColumn("Shelter Name");
		tableModel.addColumn("Address");
		loadPetShelterData(tableModel);
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(30, 30, 500, 300);
		contentPane.add(scrollPane);

		btnNewButton_1 = new JButton("Enter");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int ShelterNumber = Integer.parseInt(textField.getText());
				boolean found = false;
				for (int i = 0; i < numbers.length; i++) {
					if (numbers[i] == ShelterNumber)
						found = true;

				}

				if (found) {
					dispose();
					manegementFrame f1 = new manegementFrame(ShelterNumber);
					f1.setVisible(true);
				} else {
					txtpnShelterNumberIs = new JTextPane();
					txtpnShelterNumberIs.setForeground(Color.RED);
					txtpnShelterNumberIs.setText("Shelter number is not found");
					txtpnShelterNumberIs.setBounds(351, 361, 179, 20);
					contentPane.add(txtpnShelterNumberIs);
					

				}

			}
		});
		btnNewButton_1.setBounds(329, 391, 89, 23);
		contentPane.add(btnNewButton_1);
		
		btnNewButton_2 = new JButton("Back");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				MyFrame f1 = new MyFrame();
				f1.setVisible(true);
			}
		});
		btnNewButton_2.setBounds(10, 416, 89, 23);
		contentPane.add(btnNewButton_2);
		
		
		
		
	}

	private void loadPetShelterData(DefaultTableModel tableModel) {
		
		String query = "SELECT ShelterNumber, ShelterName, Address FROM PetShelter";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			
			while (rs.next()) {
				int shelterNumber = rs.getInt("ShelterNumber");
				String shelterName = rs.getString("ShelterName");
				String address = rs.getString("Address");

				
				tableModel.addRow(new Object[] { shelterNumber, shelterName, address });
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	 public int[] loadShelterNumbers() {
	        int[] shelterNumbers = new int[100]; 
	        int index = 0;
	        String query = "SELECT ShelterNumber FROM PetShelter";

	        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
	             Statement stmt = con.createStatement();
	             ResultSet rs = stmt.executeQuery(query)) {

	            while (rs.next()) {
	                shelterNumbers[index] = rs.getInt("ShelterNumber");
	                index++;
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        
	        int[] result = new int[index];
	        System.arraycopy(shelterNumbers, 0, result, 0, index);
			/*
			 * for(int i = 0 ; i < index; i++) { result[i] = shelterNumbers[i];
			 * 
			 * }
			 */
	        return result;
	    }
	
	
}
