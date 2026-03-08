package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PetList extends JFrame {

	private JPanel contentPane;
	private int shelterNumber;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PetList frame = new PetList(0);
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
	public PetList(int shelternumber) {
		this.shelterNumber = shelternumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 544);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnNewButton = new JButton("Insert pet");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				insertPet p1 = new insertPet(shelterNumber);
				p1.setVisible(true);

			}
		});
		btnNewButton.setBounds(101, 144, 120, 75);
		contentPane.add(btnNewButton);

		JButton btnUpdatePet = new JButton("Update pet");
		btnUpdatePet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				updatePet p1 = new updatePet(shelterNumber);
				p1.setVisible(true);

			}
		});
		btnUpdatePet.setBounds(319, 144, 120, 75);
		contentPane.add(btnUpdatePet);

		JButton btnDeletePet = new JButton("Delete pet");
		btnDeletePet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				DeletePet d1 = new DeletePet(shelternumber);
				d1.setVisible(true);
			}
		});
		btnDeletePet.setBounds(559, 144, 120, 75);
		contentPane.add(btnDeletePet);

		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				manegementFrame m1 = new manegementFrame(shelterNumber);
				m1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 471, 89, 23);
		contentPane.add(btnNewButton_1);

		JButton btnNewButton_2 = new JButton("Search pet");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				searchPet s1 = new searchPet(shelterNumber);
				s1.setVisible(true);

			}
		});
		btnNewButton_2.setBounds(204, 312, 120, 75);
		contentPane.add(btnNewButton_2);

		JButton btnNewButton_3 = new JButton("Show Treat by");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				ShowTreatBy t1 = new ShowTreatBy(shelterNumber);
				t1.setVisible(true);

			}
		});
		btnNewButton_3.setBounds(438, 312, 129, 75);
		contentPane.add(btnNewButton_3);
	}

}
