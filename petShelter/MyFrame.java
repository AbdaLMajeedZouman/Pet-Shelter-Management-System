package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class MyFrame extends JFrame {

	private JPanel contentPane;
	private MyFrame frame;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MyFrame frame = new MyFrame();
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
	public MyFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 597, 444);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("New Shelter");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				dispose();
				addPetShelter p1 = new addPetShelter();
				p1.setVisible(true);
			}
		});
		btnNewButton.setBounds(217, 125, 110, 55);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Enter Shelter");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				EnterShelter s1 = new EnterShelter();
				s1.setVisible(true);
				
			}
		});
		btnNewButton_1.setBounds(217, 204, 110, 55);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel = new JLabel("Pet shelter manegment System");
		lblNewLabel.setBounds(181, 59, 225, 43);
		contentPane.add(lblNewLabel);
	}
}
