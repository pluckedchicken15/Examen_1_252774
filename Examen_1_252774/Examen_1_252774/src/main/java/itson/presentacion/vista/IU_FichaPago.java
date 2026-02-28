package itson.presentacion.vista;

import itson.entidades.DTOs.ClaseDTO;
import itson.entidades.DTOs.InscripcionDTO;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class IU_FichaPago extends JPanel {

    private static final Color BG         = new Color(210, 215, 222);
    private static final Color TEXT_DARK  = new Color(30, 50, 100);

    private JPanel listPanel;
    private JLabel labelTotal;

    public IU_FichaPago() {
        setLayout(new BorderLayout());
        setBackground(BG);

        // Título centrado
        JLabel titulo = new JLabel("FICHA DE PAGO", SwingConstants.CENTER);
        titulo.setForeground(TEXT_DARK);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setBorder(new EmptyBorder(30, 20, 20, 20));
        add(titulo, BorderLayout.NORTH);

        // Lista de clases
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(BG);
        listPanel.setBorder(new EmptyBorder(10, 40, 10, 40));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG);
        add(scroll, BorderLayout.CENTER);

        // Total abajo a la derecha
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BG);
        footer.setBorder(new EmptyBorder(10, 40, 30, 40));

        labelTotal = new JLabel("Total: 0.00", SwingConstants.RIGHT);
        labelTotal.setForeground(TEXT_DARK);
        labelTotal.setFont(new Font("Segoe UI", Font.BOLD, 15));
        footer.add(labelTotal, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    public void mostrar(InscripcionDTO inscripcion) {
        listPanel.removeAll();

        for (ClaseDTO c : inscripcion.getClasesInscritas()) {
            JPanel fila = new JPanel(new BorderLayout());
            fila.setBackground(BG);
            fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            fila.setBorder(new EmptyBorder(8, 0, 8, 0));

            JLabel nombre = new JLabel(c.getNombre());
            nombre.setForeground(TEXT_DARK);
            nombre.setFont(new Font("Segoe UI", Font.BOLD, 14));

            JLabel costo = new JLabel(String.format("%.2f", c.getCosto()), SwingConstants.RIGHT);
            costo.setForeground(TEXT_DARK);
            costo.setFont(new Font("Segoe UI", Font.PLAIN, 14));

            fila.add(nombre, BorderLayout.WEST);
            fila.add(costo, BorderLayout.EAST);
            listPanel.add(fila);
        }

        labelTotal.setText(String.format("Total: %.2f", inscripcion.getTotal()));
        listPanel.revalidate();
        listPanel.repaint();
    }
}
