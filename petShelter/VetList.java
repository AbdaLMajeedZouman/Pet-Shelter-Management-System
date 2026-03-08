package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VetList extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VetList frame = new VetList(0);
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
	public VetList(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 553);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("Insert vet");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				insertVet v1 = new insertVet(shelterNumber);
				v1.setVisible(true);
				
				
			}
		});
		btnNewButton.setBounds(125, 179, 127, 66);
		contentPane.add(btnNewButton);
		
		JButton btnUpdateVet = new JButton("Update vet");
		btnUpdateVet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				updateVet u1 = new updateVet(shelterNumber);
				u1.setVisible(true);
			}
		});
		btnUpdateVet.setBounds(331, 179, 127, 66);
		contentPane.add(btnUpdateVet);
		
		JButton btnNewButton_1_1 = new JButton("Delete vet");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				DeleteVet d1 = new DeleteVet(shelterNumber);
				d1.setVisible(true);
			}
		});
		btnNewButton_1_1.setBounds(541, 179, 127, 66);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame m1 = new manegementFrame(shelterNumber);
				m1.setVisible(true);
				
			}
		});
		btnNewButton_1.setBounds(10, 480, 89, 23);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Show treated pets");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				ShowTreatedPets s1 = new ShowTreatedPets(shelterNumber);
				s1.setVisible(true);
			}
		});
		btnNewButton_2.setBounds(310, 294, 164, 66);
		contentPane.add(btnNewButton_2);
	}

}
