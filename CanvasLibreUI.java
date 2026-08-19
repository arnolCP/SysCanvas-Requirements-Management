import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CanvasLibreUI extends JFrame {

    private JPanel panelNotas;
    private JTextArea areaNuevaNota;
    private MainCanvasApp mainApp;

    public CanvasLibreUI(MainCanvasApp mainApp) {
        this.mainApp = mainApp;

        setTitle("Canva Libre - Mural de Ideas");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("MURAL DE IDEAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titulo, BorderLayout.NORTH);

        panelNotas = new JPanel();
        panelNotas.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JScrollPane scrollNotas = new JScrollPane(panelNotas);
        scrollNotas.setBorder(BorderFactory.createTitledBorder("Ideas Guardadas"));
        add(scrollNotas, BorderLayout.CENTER);

        areaNuevaNota = new JTextArea(5, 30);
        areaNuevaNota.setLineWrap(true);
        areaNuevaNota.setWrapStyleWord(true);
        JScrollPane scrollInput = new JScrollPane(areaNuevaNota);
        scrollInput.setBorder(BorderFactory.createTitledBorder("Nueva Idea"));

        JButton btnAgregar = new JButton("Agregar Idea");
        btnAgregar.addActionListener(e -> agregarNota());

        JButton btnLimpiar = new JButton("Limpiar Todo");
        btnLimpiar.addActionListener(e -> panelNotas.removeAll());

        JButton btnVolver = new JButton("Volver");
        btnVolver.addActionListener(e -> {
            this.dispose();
            mainApp.setVisible(true);
        });

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelInferior.add(scrollInput);
        panelInferior.add(btnAgregar);
        panelInferior.add(btnLimpiar);
        panelInferior.add(btnVolver);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void agregarNota() {
        String texto = areaNuevaNota.getText().trim();
        if (!texto.isEmpty()) {
            JTextArea nota = new JTextArea(texto, 5, 20);
            nota.setLineWrap(true);
            nota.setWrapStyleWord(true);
            nota.setEditable(false);
            nota.setBackground(new Color(255, 255, 204));
            nota.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            panelNotas.add(nota);
            areaNuevaNota.setText("");
            panelNotas.revalidate();
            panelNotas.repaint();
        }
    }
}
