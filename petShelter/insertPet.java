package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class insertPet extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					insertPet frame = new insertPet(0);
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
	public insertPet(int shelternumber) {
		this.shelterNumber = shelternumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 550);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		textField = new JTextField();
		textField.setBounds(105, 103, 86, 20);
		contentPane.add(textField);
		textField.setColumns(10);

		JLabel lblNewLabel = new JLabel("Pet id:");
		lblNewLabel.setBounds(69, 103, 53, 20);
		contentPane.add(lblNewLabel);

		textField.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

		JLabel lblNewLabel_1 = new JLabel("Pet name : ");
		lblNewLabel_1.setBounds(227, 106, 71, 17);
		contentPane.add(lblNewLabel_1);

		textField_1 = new JTextField();
		textField_1.setBounds(283, 103, 86, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);

		JLabel lblNewLabel_2 = new JLabel("Pet age :");
		lblNewLabel_2.setBounds(397, 106, 53, 14);
		contentPane.add(lblNewLabel_2);

		textField_2 = new JTextField();
		textField_2.setBounds(444, 103, 86, 20);
		contentPane.add(textField_2);
		textField_2.setColumns(10);

		textField_2.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				char c = e.getKeyChar();
				if (!Character.isDigit(c)) {
					e.consume(); // Ignore non-numeric input
				}
			}
		});

		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "Cat", "Dog", "Bird" }));
		comboBox.setMaximumRowCount(3);
		comboBox.setBounds(616, 102, 53, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel_3 = new JLabel("Pet type :");
		lblNewLabel_3.setBounds(546, 106, 60, 17);
		contentPane.add(lblNewLabel_3);

		JButton btnNewButton = new JButton("Select Cage");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int petId = Integer.parseInt(textField.getText());
				String petName = textField_1.getText();
				int petAge = Integer.parseInt(textField_2.getText());
				String petType = (String) comboBox.getSelectedItem();
				dispose();
				SelectCage s1 = new SelectCage(shelterNumber, petId, petName, petAge, petType);
				s1.setVisible(true);

			}
		});
		btnNewButton.setBounds(301, 258, 127, 49);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelterNumber);
				p1.setVisible(true);

			}
		});
		btnNewButton_1.setBounds(10, 477, 89, 23);
		contentPane.add(btnNewButton_1);
	}

}
