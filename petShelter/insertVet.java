package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class insertVet extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTextField textField;
	private JTextPane txtpnFirstName;
	private JTextField textField_1;
	private JTextField textField_2;
	private JLabel lblNewLabel;
	private JLabel lblFirstName;
	private JLabel lblLastName;
	private JButton btnNewButton;
	private static final String URL = "jdbc:mysql://localhost:3306/mydb";
	private static final String USER = "root";
	private static final String PASSWORD = "";
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					insertVet frame = new insertVet(0);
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
	public insertVet(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		int[] vetIds = loadVetids();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 438);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		textField = new JTextField();
		textField.setBounds(101, 54, 86, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		textField_1 = new JTextField();
		textField_1.setBounds(285, 54, 86, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(469, 54, 86, 20);
		contentPane.add(textField_2);

		lblNewLabel = new JLabel("Vet id:");
		lblNewLabel.setBounds(37, 54, 54, 17);
		contentPane.add(lblNewLabel);

		lblFirstName = new JLabel("First name : ");
		lblFirstName.setBounds(197, 56, 78, 17);
		contentPane.add(lblFirstName);

		lblLastName = new JLabel("Last name : ");
		lblLastName.setBounds(381, 56, 78, 17);
		contentPane.add(lblLastName);

		btnNewButton = new JButton("Insert");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int vetID = Integer.parseInt(textField.getText());
				String FirstName = textField_1.getText();
				String LastName = textField_2.getText();
				boolean found = false;

				for (int i = 0; i < vetIds.length; i++) {
					if (vetIds[i] == vetID) {

						found = true;
					}

				}
				if (!found) {
					String updateQuery = "insert into vet values(?,?,?,?)";
					try {
						Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
						PreparedStatement shelterStmt = con.prepareStatement(updateQuery);
						shelterStmt.setInt(1, vetID);
						shelterStmt.setString(2, FirstName);
						shelterStmt.setString(3, LastName);
						shelterStmt.setInt(4, shelterNumber);

						shelterStmt.executeUpdate();
						dispose();
						VetList v1 = new VetList(shelterNumber);
						v1.setVisible(true);

					} catch (SQLException e1) {
						e1.printStackTrace();

					}
				} else {

					txtpnFirstName = new JTextPane();
					txtpnFirstName.setForeground(Color.RED);
					txtpnFirstName.setText("This id is already taken!");
					txtpnFirstName.setBounds(80, 85, 163, 20);
					contentPane.add(txtpnFirstName);

				}
			}
		});
		btnNewButton.setBounds(217, 170, 136, 48);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				VetList v1 = new VetList(shelterNumber);
				v1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 365, 89, 23);
		contentPane.add(btnNewButton_1);

		textField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

	}

	public int[] loadVetids() {
		int[] Vetids = new int[100];
		int index = 0;
		String query = "SELECT vetID FROM vet";

		try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement stmt = con.prepareStatement(query)) {


			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Vetids[index] = rs.getInt("vetID");
				index++;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		int[] result = new int[index];
		System.arraycopy(Vetids, 0, result, 0, index);

		return result;
	}

}
