package ejercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class eje6 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelAzul;
	private JPanel panelRojo;
	private JPanel panelVerded;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					eje6 frame = new eje6();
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
	public eje6() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		 panelVerded = new JPanel();
		panelVerded.setBackground(new Color(0, 255, 0));
		panelVerded.setBounds(121, 11, 164, 148);
		contentPane.add(panelVerded);
		
		panelRojo = new JPanel();
		panelRojo.setBackground(new Color(255, 0, 0));
		panelRojo.setBounds(116, 11, 172, 155);
		contentPane.add(panelRojo);
		
		panelAzul = new JPanel();
		panelAzul.setBackground(new Color(0, 128, 255));
		panelAzul.setBounds(116, 11, 184, 155);
		contentPane.add(panelAzul);
		
		panelAzul.setVisible(false);
		panelRojo.setVisible(false);
		panelVerded.setVisible(false);
		
		JButton btn1verde = new JButton("Panel 1");
		btn1verde.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelAzul.setVisible(false);
				panelRojo.setVisible(false);
				panelVerded.setVisible(true);
			}
		});
		btn1verde.setBounds(40, 197, 89, 23);
		contentPane.add(btn1verde);
		
		
		
		JButton btnRojo = new JButton("Panel 2 ");
		btnRojo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelAzul.setVisible(false);
				panelRojo.setVisible(true);
				panelVerded.setVisible(false);
				
			}
		});
		btnRojo.setBounds(159, 197, 89, 23);
		contentPane.add(btnRojo);
		
		JButton btnAzul = new JButton("Panel 3");
		btnAzul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panelAzul.setVisible(true);
				panelRojo.setVisible(false);
				panelVerded.setVisible(false);
				
			}
		});
		btnAzul.setBounds(281, 197, 89, 23);
		contentPane.add(btnAzul);

	}

}
