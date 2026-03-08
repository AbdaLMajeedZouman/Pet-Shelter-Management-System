package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TreatList extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TreatList frame = new TreatList(0);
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
	public TreatList(int shelterNumber) {
		this.shelterNumber = shelterNumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 614, 442);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("Set Treat");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				setTreat s1 = new setTreat(shelterNumber);
				s1.setVisible(true);
			}
		});
		btnNewButton.setBounds(121, 160, 130, 63);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Delete Treat");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				deleteTreat u1 = new deleteTreat(shelterNumber);
				u1.setVisible(true);
				
			}
		});
		btnNewButton_1.setBounds(309, 160, 130, 63);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Back");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame m1 = new manegementFrame(shelterNumber);
				m1.setVisible(true);
			}
		});
		btnNewButton_2.setBounds(10, 375, 89, 23);
		contentPane.add(btnNewButton_2);
	}

}
