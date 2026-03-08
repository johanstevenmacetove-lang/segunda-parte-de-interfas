package ejercicios;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class eje7 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textDNI;
	private JTextField textTelefono;
	  private String[][] datosTabla = new String[5][4];
	private int contador= 0;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					eje7 frame = new eje7();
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
	public eje7() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Informacion de contacto");
		lblNewLabel.setBounds(145, 11, 148, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre");
		lblNewLabel_1.setBounds(35, 67, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Apellido");
		lblNewLabel_2.setBounds(35, 105, 46, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("DNI");
		lblNewLabel_3.setBounds(35, 145, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Telefono");
		lblNewLabel_4.setBounds(35, 182, 46, 14);
		contentPane.add(lblNewLabel_4);
		
		textNombre = new JTextField();
		textNombre.setBounds(101, 64, 86, 20);
		contentPane.add(textNombre);
		textNombre.setColumns(10);
		
		textApellido = new JTextField();
		textApellido.setBounds(101, 102, 86, 20);
		contentPane.add(textApellido);
		textApellido.setColumns(10);
		
		textDNI = new JTextField();
		textDNI.setBounds(101, 142, 86, 20);
		contentPane.add(textDNI);
		textDNI.setColumns(10);
		
		textTelefono = new JTextField();
		textTelefono.setBounds(101, 173, 86, 20);
		contentPane.add(textTelefono);
		textTelefono.setColumns(10);
	

		JButton BOTagregar = new JButton("Agregar Contacto");
		BOTagregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 GuardarContacto ();
			}
		});
		
		
		BOTagregar.setActionCommand("Agregar contacto");
		BOTagregar.setBounds(145, 212, 136, 23);
		contentPane.add(BOTagregar);
		
		JPanel panelTabla = new JPanel();
		panelTabla.setBounds(207, 49, 217, 151);
		contentPane.add(panelTabla);

	}
	private void GuardarContacto () {
		
		if (contador > 5) {
			JOptionPane.showMessageDialog(this,"lista llena");
			return;
		}
			String Nombre = textNombre.getText().trim();
			String Apellido =textApellido.getText().trim();
			String dni = textDNI.getText().trim();
		    String telefono = textTelefono.getText().trim();

			
		
			
		if(!Nombre.matches("[a-zA-z]{1,20}")) {
			JOptionPane.showMessageDialog(this,"Nombre incorrecto solo debe tener letras y max 20");
			return;
		}
		if(!Apellido.matches("[a-zA-z]{1,30}")){
		JOptionPane.showMessageDialog(this, "apellidos incorrecto debe ser tener letras y max 30 caracteres");
			return;
		}
		if (!dni.matches("\\d{8}[a-zA-Z]")) {
            JOptionPane.showMessageDialog(this, "DNI inválido (8 números + letra).");
            return;
        }
		 if (!telefono.matches("\\d{9}")) {
	            JOptionPane.showMessageDialog(this, "Teléfono inválido (9 dígitos).");
	            return;
	        }
		 datosTabla[contador][0]= Nombre;
		 datosTabla[contador][0]= Apellido;
		datosTabla[contador][0]=dni;
		datosTabla[contador][0]=telefono;
		contador++;		
		
		ActualizarTabla();
		 
	}
	private void ActualizarTabla() {
		JPanel panelTabla = new JPanel();
		panelTabla.removeAll(); // limpiar contenido del panel existente
		 String[][] datos = new String[contador][4];
	        for (int i = 0; i < contador; i++) {
	            datos[i] = datosTabla[i];
	        }
	        String[][] datos1 = new String[contador][4];
	        for (int i = 0; i < contador; i++) {
	            datos1[i] = datosTabla[i];
	        }
	}

}