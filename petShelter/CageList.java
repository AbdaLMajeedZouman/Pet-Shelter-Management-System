package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CageList extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CageList frame = new CageList(90);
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
	
	public CageList(int shelternumber) {
		this.shelterNumber = shelternumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 512);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("insert Cage");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				insertCage c1 = new insertCage(shelterNumber);
				c1.setVisible(true);
				
			}
		});
		btnNewButton.setBounds(211, 118, 130, 74);
		contentPane.add(btnNewButton);
		
		JButton btnUpdateCage = new JButton("Update Cage");
		btnUpdateCage.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				updateCage u1 = new updateCage(shelterNumber);
				u1.setVisible(true);
			}
		});
		btnUpdateCage.setBounds(412, 118, 130, 74);
		contentPane.add(btnUpdateCage);
		
		JButton btnShowCages = new JButton("Show Cages");
		btnShowCages.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				showCages s1 = new showCages(shelterNumber);
				s1.setVisible(true);
			}
		});
		btnShowCages.setBounds(302, 282, 130, 74);
		contentPane.add(btnShowCages);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame f1 = new manegementFrame(shelterNumber);
				f1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 439, 89, 23);
		contentPane.add(btnNewButton_1);
	}
}
