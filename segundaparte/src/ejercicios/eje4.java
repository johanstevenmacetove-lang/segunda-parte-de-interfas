package ejercicios;

import java.awt.EventQueue;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class eje4 extends JFrame {

    // ---------- VARIABLES DE INSTANCIA ----------
    private ArrayList<ImageIcon> imagenes; // Lista de todas las imágenes
    private int indice = 0; // Índice de la imagen actual
    private JButton btnPrimera, btnAnterior, btnSiguiente, btnUltima; // Tus botones
    private JLabel CarruselFotos; // Tu JLabel para mostrar la imagen

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    // ---------- MAIN ----------
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    eje4 frame = new eje4();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // ---------- CONSTRUCTOR ----------
    public eje4() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // ---------- JLabel CarruselFotos ----------
        // Cambio: eliminé la declaración local y usé la variable de instancia
        CarruselFotos = new JLabel("");
        CarruselFotos.setHorizontalAlignment(SwingConstants.CENTER);
        CarruselFotos.setBounds(90, 11, 224, 161);
        contentPane.add(CarruselFotos);

        // ---------- BOTONES ----------
        // Cambio: eliminé la declaración local y usé variables de instancia
        btnPrimera = new JButton("Primera");
        btnPrimera.setBounds(52, 173, 89, 23);
        contentPane.add(btnPrimera);

        btnAnterior = new JButton("Anterior");
        btnAnterior.setBounds(52, 207, 89, 23);
        contentPane.add(btnAnterior);

        btnSiguiente = new JButton("Siguiente");
        btnSiguiente.setBounds(252, 173, 89, 23);
        contentPane.add(btnSiguiente);

        btnUltima = new JButton("Última");
        btnUltima.setBounds(252, 207, 89, 23);
        contentPane.add(btnUltima);

        // ---------- CARGAR IMÁGENES ----------
        imagenes = new ArrayList<>();
        imagenes.add(new ImageIcon("Image1.jpg"));
        imagenes.add(new ImageIcon("Image2.jpg"));
        imagenes.add(new ImageIcon("Image5.jpg"));
        imagenes.add(new ImageIcon("Image5.jpg"));
        imagenes.add(new ImageIcon("Image5.jpg"));
        imagenes.add(new ImageIcon("Image6.jpg"));

        // Mostrar la primera imagen
        CarruselFotos.setIcon(imagenes.get(indice));

        // ---------- ASIGNAR ACTIONLISTENER A LOS BOTONES ----------
        btnPrimera.addActionListener(e -> {
            indice = 0;
            CarruselFotos.setIcon(imagenes.get(indice));
            actualizarBotones();
        });

        btnAnterior.addActionListener(e -> {
            if (indice > 0) {
                indice--;
                CarruselFotos.setIcon(imagenes.get(indice));
                actualizarBotones();
            }
        });

        btnSiguiente.addActionListener(e -> {
            if (indice < imagenes.size() - 1) {
                indice++;
                CarruselFotos.setIcon(imagenes.get(indice));
                actualizarBotones();
            }
        });

        btnUltima.addActionListener(e -> {
            indice = imagenes.size() - 1;
            CarruselFotos.setIcon(imagenes.get(indice));
            actualizarBotones();
        });

        // ---------- ACTUALIZAR ESTADO INICIAL DE LOS BOTONES ----------
        actualizarBotones();
    }

    // ---------- MÉTODO PARA HABILITAR/DESHABILITAR BOTONES ----------
    private void actualizarBotones() {
        btnPrimera.setEnabled(indice != 0);
        btnAnterior.setEnabled(indice != 0);
        btnSiguiente.setEnabled(indice != imagenes.size() - 1);
        btnUltima.setEnabled(indice != imagenes.size() - 1);
    }
}
