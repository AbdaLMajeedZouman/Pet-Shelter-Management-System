package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class addPetShelter extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	public static int[] numbers;
	public static int CountShelter;

	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JTextPane txtpnDuplicateEntry;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 * 
	 * @throws SQLException
	 */
	public static void main(String[] args) throws SQLException {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					addPetShelter frame = new addPetShelter();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 * 
	 * @throws SQLException
	 */
	public addPetShelter() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnNewButton = new JButton("insert");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = textField.getText();
				String shelterNumber = textField_1.getText();
				String address = textField_2.getText();
				

				// Insert PetShelter itself
				String shelterQuery = "INSERT INTO PetShelter (ShelterNumber, ShelterName, Address) VALUES (?, ?, ?)";
				try {
					Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
					PreparedStatement shelterStmt = con.prepareStatement(shelterQuery);
					shelterStmt.setInt(1, Integer.parseInt(shelterNumber));
					shelterStmt.setString(2, name);
					shelterStmt.setString(3, address);
					shelterStmt.executeUpdate();
					
					dispose();
					
					
					manegementFrame f1 = new manegementFrame(Integer.parseInt(shelterNumber));
					f1.setVisible(true);
					
					
					
				} catch (java.sql.SQLIntegrityConstraintViolationException e2) {
					txtpnDuplicateEntry = new JTextPane();
					txtpnDuplicateEntry.setForeground(Color.RED);
					txtpnDuplicateEntry.setText("Duplicate Primary key ");
					txtpnDuplicateEntry.setBounds(128, 104, 136, 20);
					contentPane.add(txtpnDuplicateEntry);

				} catch (SQLException e1) {
					e1.printStackTrace();

				}

			}
		});
		btnNewButton.setBounds(161, 184, 111, 48);
		contentPane.add(btnNewButton);

		JTextPane txtpnEnterTheName = new JTextPane();
		txtpnEnterTheName.setText("Name :");
		txtpnEnterTheName.setBounds(20, 11, 100, 20);
		contentPane.add(txtpnEnterTheName);

		textField = new JTextField();
		textField.setBounds(20, 42, 100, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		JTextPane txtpnAddress = new JTextPane();
		txtpnAddress.setText("Shelter Number :");
		txtpnAddress.setBounds(20, 73, 100, 20);
		contentPane.add(txtpnAddress);

		textField_1 = new JTextField();
		textField_1.setBounds(20, 104, 100, 20);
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

		JTextPane txtpnAddress_1 = new JTextPane();
		txtpnAddress_1.setText("Address :");
		txtpnAddress_1.setBounds(20, 151, 100, 20);
		contentPane.add(txtpnAddress_1);

		textField_2 = new JTextField();
		textField_2.setBounds(20, 184, 100, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);
		
		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				MyFrame f1 = new MyFrame();
				f1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(0, 227, 89, 23);
		contentPane.add(btnNewButton_1);

	}
}
