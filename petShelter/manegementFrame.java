package petShelter;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class manegementFrame extends JFrame {

	private JPanel contentPane;
	private int shelternumber;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					manegementFrame frame = new manegementFrame(90);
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
	
	public manegementFrame(int shelterNumber) {
		this.shelternumber = shelterNumber;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 383, 642);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("Cages");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				CageList c1 = new CageList(shelternumber);
				c1.setVisible(true);
				
			}
		});
		btnNewButton.setBounds(112, 41, 122, 65);
		contentPane.add(btnNewButton);
		
		JButton btnPets = new JButton("Pets");
		btnPets.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				PetList p1 = new PetList(shelternumber);
				p1.setVisible(true);
				
			}
		});
		btnPets.setBounds(112, 135, 122, 65);
		contentPane.add(btnPets);
		
		JButton btnVets = new JButton("Vets");
		btnVets.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				VetList v1 = new VetList(shelternumber);
				v1.setVisible(true);
			}
		});
		btnVets.setBounds(112, 235, 122, 65);
		contentPane.add(btnVets);
		
		JButton btnViewAll = new JButton("View all");
		btnViewAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				ViewAll v1 = new ViewAll(shelterNumber);
				v1.setVisible(true);
			}
		});
		btnViewAll.setBounds(112, 421, 122, 65);
		contentPane.add(btnViewAll);
		
		JButton btnTreat = new JButton("Treat");
		btnTreat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				TreatList t1 = new TreatList(shelterNumber);
				t1.setVisible(true);
				
			}
		});
		btnTreat.setBounds(112, 329, 122, 65);
		contentPane.add(btnTreat);
		
		JButton btnNewButton_1 = new JButton("Back");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				MyFrame m1 = new MyFrame();
				m1.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(10, 569, 89, 23);
		contentPane.add(btnNewButton_1);
	}

}
