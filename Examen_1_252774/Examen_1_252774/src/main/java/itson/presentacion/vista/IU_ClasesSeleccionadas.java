package itson.presentacion.vista;

import itson.entidades.DTOs.ClaseDTO;
import itson.presentacion.modelo.IModelo;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

public class IU_ClasesSeleccionadas extends JPanel {

    public interface InscribirListener {
        void onInscribirClases();
    }

    private static final Color BG          = new Color(220, 225, 230);
    private static final Color HEADER_ROW  = new Color(200, 210, 218);
    private static final Color ROW_ODD     = new Color(210, 218, 224);
    private static final Color ROW_EVEN    = new Color(225, 230, 235);
    private static final Color TEXT_DARK   = new Color(40, 60, 80);
    private static final Color TITLE_COLOR = new Color(30, 55, 90);
    private static final Color BTN_COLOR   = new Color(42, 160, 155);

    private InscribirListener listener;
    private JPanel tableBody;
    private JLabel labelTotal;
    private JButton btnFinalizar;

    public IU_ClasesSeleccionadas() {
        setLayout(new BorderLayout());
        setBackground(BG);
        setPreferredSize(new Dimension(414, 405));
        setBorder(new EmptyBorder(10, 10, 10, 20));

        // Título
        JLabel titulo = new JLabel("Cursos seleccionados", SwingConstants.CENTER);
        titulo.setForeground(TITLE_COLOR);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titulo.setBorder(new EmptyBorder(0, 0, 8, 0));
        add(titulo, BorderLayout.NORTH);

        // Tabla
        JPanel tabla = new JPanel(new BorderLayout());
        tabla.setBackground(BG);
        tabla.add(crearEncabezado(), BorderLayout.NORTH);

        tableBody = new JPanel();
        tableBody.setLayout(new BoxLayout(tableBody, BoxLayout.Y_AXIS));
        tableBody.setBackground(BG);

        JScrollPane scroll = new JScrollPane(tableBody);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG);
        tabla.add(scroll, BorderLayout.CENTER);

        add(tabla, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel();
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBackground(BG);
        footer.setBorder(new EmptyBorder(10, 0, 0, 0));

        labelTotal = new JLabel("Total a pagar:");
        labelTotal.setForeground(TEXT_DARK);
        labelTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        labelTotal.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnFinalizar = new JButton("Finalizar Inscripcion");
        btnFinalizar.setBackground(BTN_COLOR);
        btnFinalizar.setForeground(Color.WHITE);
        btnFinalizar.setFocusPainted(false);
        btnFinalizar.setBorderPainted(false);
        btnFinalizar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnFinalizar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnFinalizar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        btnFinalizar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnFinalizar.setEnabled(false);
        btnFinalizar.addActionListener(e -> {
            if (listener != null) listener.onInscribirClases();
        });

        footer.add(labelTotal);
        footer.add(Box.createVerticalStrut(6));
        footer.add(btnFinalizar);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel crearEncabezado() {
        JPanel enc = new JPanel(new GridLayout(1, 2));
        enc.setBackground(HEADER_ROW);
        enc.setPreferredSize(new Dimension(0, 36));
        enc.setBorder(new MatteBorder(1, 1, 1, 1, new Color(180, 190, 200)));
        enc.add(celda("Nombre", true));
        enc.add(celda("Costo", true));
        return enc;
    }

    private JLabel celda(String texto, boolean esHeader) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setForeground(TEXT_DARK);
        lbl.setFont(new Font("Segoe UI", esHeader ? Font.BOLD : Font.PLAIN, 13));
        lbl.setBorder(new MatteBorder(0, 0, 0, 1, new Color(180, 190, 200)));
        return lbl;
    }

    public void setListener(InscribirListener listener) {
        this.listener = listener;
    }

    public void updateModel(IModelo modelo) {
        actualizarClasesSeleccionadas(
            modelo.getInscripcion().getClasesSeleccionadas(),
            modelo.getInscripcion().getTotal()
        );
    }

    private void actualizarClasesSeleccionadas(List<ClaseDTO> clases, double total) {
        tableBody.removeAll();

        if (clases == null || clases.isEmpty()) {
            btnFinalizar.setEnabled(false);
        } else {
            for (int i = 0; i < clases.size(); i++) {
                tableBody.add(crearFila(clases.get(i), i % 2 == 0));
            }
            btnFinalizar.setEnabled(true);
        }

        labelTotal.setText(total > 0
            ? String.format("Total a pagar: $%.0f", total)
            : "Total a pagar:");

        tableBody.revalidate();
        tableBody.repaint();
    }

    private JPanel crearFila(ClaseDTO clase, boolean par) {
        Color bg = par ? ROW_ODD : ROW_EVEN;

        JPanel fila = new JPanel(new GridLayout(1, 2));
        fila.setBackground(bg);
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        fila.setPreferredSize(new Dimension(0, 44));
        fila.setBorder(new MatteBorder(0, 1, 1, 1, new Color(180, 190, 200)));

        fila.add(celda(clase.getNombre(), false));
        fila.add(celda(String.valueOf((int) clase.getCosto()), false));
        return fila;
    }
}
