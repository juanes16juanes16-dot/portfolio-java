import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

// Programa básico 11: interfaz gráfica sencilla con Swing
// Una ventana con un botón que cuenta los clics
public class VentanaSwing extends JFrame {

    // Atributos
    private int clics = 0;
    private JLabel etiqueta;
    private JButton boton;

    // Constructor: crea la ventana y sus componentes
    public VentanaSwing() {
        setTitle("Contador de clics");
        setSize(300, 120);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        etiqueta = new JLabel("Clics: 0");
        boton = new JButton("Pulsa aquí");

        // Qué pasa cuando se pulsa el botón
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clics++;
                etiqueta.setText("Clics: " + clics);
            }
        });

        add(boton);
        add(etiqueta);
    }

    public static void main(String[] args) {
        VentanaSwing ventana = new VentanaSwing();
        ventana.setVisible(true);
    }
}
