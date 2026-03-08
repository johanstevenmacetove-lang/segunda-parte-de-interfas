package ejercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;


public class eje5 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField CPcantidad;
	private JPanel panelBotones;   // panel donde aparecerán los botones
	private JTextArea textArea; 
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					eje5 frame = new eje5();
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
	public eje5() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		textArea = new JTextArea();
		textArea.setBounds(64, 20, 288, 100);
		contentPane.add(textArea);
		
		panelBotones = new JPanel();
		panelBotones.setBounds(64, 130, 288, 40);
		contentPane.add(panelBotones);
		
		CPcantidad = new JTextField();
		CPcantidad.setBounds(64, 174, 86, 20);
		contentPane.add(CPcantidad);
		CPcantidad.setColumns(10);
		
		JButton BTOgenerar = new JButton("generar los botones");
		BTOgenerar.setBounds(170, 199, 167, 23);
		contentPane.add(BTOgenerar);

		
		BTOgenerar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				panelBotones.removeAll();
				
				int n = Integer.parseInt(CPcantidad.getText());
				
				for(int i = 1; i <= n; i++) {
					
					JButton boton = new JButton("" + i); 
					
					boton.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent ev) {
							

							// escribir el número del botón en el TextArea
							textArea.append(boton.getText() + "\n");
						}
					});
					
					panelBotones.add(boton);
				}
				
				panelBotones.revalidate();
				panelBotones.repaint();
				
	}
});
	}
}
